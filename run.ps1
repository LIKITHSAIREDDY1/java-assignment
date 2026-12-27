param([int]$Topic = 0)
$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
if ($env:JAVA_HOME -and (Test-Path "$env:JAVA_HOME/bin/java.exe")) {
    $runtime = "$env:JAVA_HOME/bin/java.exe"
} elseif (Test-Path 'C:/Program Files/Java/jdk-21/bin/java.exe') {
    $runtime = 'C:/Program Files/Java/jdk-21/bin/java.exe'
} else {
    $runtime = (Get-Command java -ErrorAction Stop).Source
}
if (!(Test-Path build/classes/assignment/Main.class)) { & ./build.ps1 }
& $runtime -cp build/classes assignment.Main $Topic
if ($LASTEXITCODE -ne 0) { throw 'Program failed' }
