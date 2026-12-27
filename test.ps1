param()
$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
& ./build.ps1
if ($env:JAVA_HOME -and (Test-Path "$env:JAVA_HOME/bin/javac.exe")) {
    $bin = "$env:JAVA_HOME/bin"
} elseif (Test-Path 'C:/Program Files/Java/jdk-21/bin/javac.exe') {
    $bin = 'C:/Program Files/Java/jdk-21/bin'
} else {
    $bin = Split-Path (Get-Command javac -ErrorAction Stop).Source
}
New-Item -ItemType Directory -Force build/tests,build/negative | Out-Null
& "$bin/javac.exe" -encoding UTF-8 -cp build/classes -d build/tests tests/Checks.java
if ($LASTEXITCODE -ne 0) { throw 'Test compilation failed' }
& "$bin/java.exe" -cp 'build/classes;build/tests' assignment.Checks
if ($LASTEXITCODE -ne 0) { throw 'Checks failed' }
foreach ($file in Get-ChildItem tests/negative -Filter '*.java') {
    $previous = $ErrorActionPreference
    $ErrorActionPreference = 'Continue'
    $output = & "$bin/javac.exe" -cp build/classes -d build/negative $file.FullName 2>&1
    $exit = $LASTEXITCODE
    $ErrorActionPreference = $previous
    if ($exit -eq 0) { throw "Expected compilation failure: $($file.Name)" }
    Write-Host "Rejected as expected: $($file.Name)"
}
