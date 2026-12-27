package assignment;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.zip.*;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.*;

/** Minimal XLSX support for a single sheet of text and numeric values. */
public class Xlsx {
    private static String escape(String s) {
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            switch (s.charAt(i)) {
                case '&': result += "&amp;"; break;
                case '<': result += "&lt;"; break;
                case '>': result += "&gt;"; break;
                case '"': result += "&quot;"; break;
                default: result += s.charAt(i);
            }
        }
        return result;
    }
    private static String column(int n) {
        String result = "";
        do { result = (char)('A' + n % 26) + result; n = n / 26 - 1; } while (n >= 0);
        return result;
    }
    private static void entry(ZipOutputStream zip, String name, String text) throws IOException {
        zip.putNextEntry(new ZipEntry(name));
        zip.write(text.getBytes(StandardCharsets.UTF_8));
        zip.closeEntry();
    }
    public static void write(File file, String[][] rows) throws IOException {
        try (ZipOutputStream zip = new ZipOutputStream(new FileOutputStream(file))) {
            entry(zip,"[Content_Types].xml",
                "<Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\">"
                + "<Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/>"
                + "<Default Extension=\"xml\" ContentType=\"application/xml\"/>"
                + "<Override PartName=\"/xl/workbook.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml\"/>"
                + "<Override PartName=\"/xl/worksheets/sheet1.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml\"/></Types>");
            entry(zip,"_rels/.rels",
                "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">"
                + "<Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"xl/workbook.xml\"/></Relationships>");
            entry(zip,"xl/workbook.xml",
                "<workbook xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\">"
                + "<sheets><sheet name=\"Students\" sheetId=\"1\" r:id=\"rId1\"/></sheets></workbook>");
            entry(zip,"xl/_rels/workbook.xml.rels",
                "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">"
                + "<Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet\" Target=\"worksheets/sheet1.xml\"/></Relationships>");
            String sheet = "<worksheet xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\"><sheetData>";
            for (int r = 0; r < rows.length; r++) {
                sheet += "<row r=\"" + (r+1) + "\">";
                for (int c = 0; c < rows[r].length; c++)
                    sheet += "<c r=\"" + column(c) + (r+1) + "\" t=\"inlineStr\"><is><t xml:space=\"preserve\">"
                        + escape(rows[r][c]) + "</t></is></c>";
                sheet += "</row>";
            }
            entry(zip,"xl/worksheets/sheet1.xml",sheet + "</sheetData></worksheet>");
        }
    }
    private static Document document(ZipFile zip, String path) throws Exception {
        ZipEntry entry = zip.getEntry(path);
        if (entry == null) throw new IOException("Missing " + path);
        DocumentBuilderFactory f = DocumentBuilderFactory.newInstance();
        f.setNamespaceAware(true);
        f.setFeature("http://apache.org/xml/features/disallow-doctype-decl",true);
        try (InputStream in = zip.getInputStream(entry)) {
            return f.newDocumentBuilder().parse(in);
        }
    }
    private static String textOf(Element e, String tag) {
        NodeList nodes = e.getElementsByTagNameNS("*",tag);
        String result = "";
        for (int i = 0; i < nodes.getLength(); i++) result += nodes.item(i).getTextContent();
        return result;
    }
    public static String[][] read(File file) throws IOException {
        try (ZipFile zip = new ZipFile(file)) {
            String[] shared = new String[0];
            if (zip.getEntry("xl/sharedStrings.xml") != null) {
                NodeList items = document(zip,"xl/sharedStrings.xml").getElementsByTagNameNS("*","si");
                shared = new String[items.getLength()];
                for (int i = 0; i < shared.length; i++) shared[i] = textOf((Element)items.item(i),"t");
            }
            NodeList rows = document(zip,"xl/worksheets/sheet1.xml").getElementsByTagNameNS("*","row");
            String[][] result = new String[rows.getLength()][];
            for (int r = 0; r < rows.getLength(); r++) {
                NodeList cells = ((Element)rows.item(r)).getElementsByTagNameNS("*","c");
                // Return the stored cells in document order.
                result[r] = new String[cells.getLength()];
                for (int c = 0; c < cells.getLength(); c++) {
                    Element cell = (Element)cells.item(c);
                    String type = cell.getAttribute("t");
                    String value = textOf(cell,"v");
                    if (type.equals("inlineStr")) value = textOf(cell,"t");
                    else if (type.equals("s")) value = shared[Integer.parseInt(value)];
                    result[r][c] = value;
                }
            }
            return result;
        } catch (IOException e) { throw e; }
        catch (Exception e) { throw new IOException("Invalid XLSX file",e); }
    }
}
