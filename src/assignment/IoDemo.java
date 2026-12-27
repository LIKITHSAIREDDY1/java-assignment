package assignment;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public class IoDemo {
    static void writeBytes(File file, String text, boolean buffered) throws IOException {
        try (OutputStream out = buffered
                ? new BufferedOutputStream(new FileOutputStream(file)) : new FileOutputStream(file)) {
            out.write(text.getBytes(StandardCharsets.UTF_8));
        }
    }
    static String readBytes(File file, boolean buffered) throws IOException {
        try (InputStream in = buffered
                ? new BufferedInputStream(new FileInputStream(file)) : new FileInputStream(file)) {
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            int b;
            while ((b = in.read()) != -1) bytes.write(b);
            return new String(bytes.toByteArray(), StandardCharsets.UTF_8);
        }
    }
    static void writeChars(File file, String text, boolean buffered) throws IOException {
        try (Writer out = buffered ? new BufferedWriter(new FileWriter(file, StandardCharsets.UTF_8))
                : new FileWriter(file, StandardCharsets.UTF_8)) { out.write(text); }
    }
    static String readChars(File file, boolean buffered) throws IOException {
        try (Reader in = buffered ? new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))
                : new FileReader(file, StandardCharsets.UTF_8)) {
            String result = "";
            int c;
            while ((c = in.read()) != -1) result += (char)c;
            return result;
        }
    }
    static void run() throws IOException {
        Path dir = Path.of("build", "demo-data");
        Files.createDirectories(dir);
        File file = dir.resolve("sample.txt").toFile();
        writeBytes(file,"InputStream example",false);
        System.out.println(readBytes(file,false));
        writeBytes(file,"BufferedInputStream example",true);
        System.out.println(readBytes(file,true));
        writeChars(file,"FileReader example",false);
        System.out.println(readChars(file,false));
        writeChars(file,"BufferedReader example",true);
        System.out.println(readChars(file,true));
        File propFile = dir.resolve("settings.properties").toFile();
        writeChars(propFile,"course=Java\nlevel=Beginner\n",true);
        Properties properties = new Properties();
        try (Reader reader = new FileReader(propFile,StandardCharsets.UTF_8)) { properties.load(reader); }
        System.out.println(properties.getProperty("course") + " " + properties.getProperty("level"));
        File excel = dir.resolve("students.xlsx").toFile();
        Xlsx.write(excel,new String[][] {{"ID","Name"},{"1","Alex"},{"2","Sam"}});
        String[][] rows = Xlsx.read(excel);
        for (String[] row : rows) {
            for (String cell : row) System.out.print(cell + " ");
            System.out.println();
        }
    }
    public static void main(String[] args) throws IOException { run(); }
}
