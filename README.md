# Java assignment solutions

Assignments received

This project covers the 16 supplied Java worksheets. Each topic has a runnable demonstration, and [the exercise guide](docs/exercises.md) maps the worksheet questions to the code and explains the logic for interviews.

## Run in Visual Studio Code

Open this folder in VS Code. Install a JDK 11 or newer and the Java extension pack for debugging. Use **Terminal > Run Build Task** to compile. Use **Run and Debug > Run all assignments** to launch, or run the **Run Java assignments** task.

In a PowerShell terminal, run the following from this folder.

```powershell
./build.ps1
./run.ps1
./run.ps1 -Topic 4
./test.ps1
```

Topic 0 runs everything. Topics 1 through 16 run individually. The I/O example writes its sample files under `build/demo-data`, replacing those sample files on each run.

## Project layout

- `src/assignment` contains the topic demonstrations and the main launcher.
- `src/assignment/access` and `src/assignment/other` demonstrate package access.
- `tests` contains boundary checks and deliberately invalid Java examples used by the test script.
- `docs/exercises.md` explains each worksheet and the cases Java cannot compile.
- `build` contains generated files and is excluded from version control.

## Library use

Numeric, array and text exercises use loops and comparisons for their core algorithms. Basic Java string indexing, console output and allocation are used throughout. The string worksheet explicitly asks for named library methods, so these are demonstrated separately. The collections, I/O, exception and Excel exercises use the relevant Java APIs to perform the requested operations. No external libraries are required.

The Excel example writes a real XLSX workbook and reads the first worksheet from `xl/worksheets/sheet1.xml`. It supports stored text and numeric values, including shared strings. It returns stored cells in document order and does not evaluate formulas, preserve formatting, or fill omitted cells.

## Publish

This folder is a standalone project suitable for a GitHub or Bitbucket repository. Create an empty repository in your own account, add its URL as `origin`, and push the local branch. No remote repository is configured by this project.
