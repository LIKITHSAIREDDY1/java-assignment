param()
$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
if ($env:JAVA_HOME -and (Test-Path "$env:JAVA_HOME/bin/javac.exe")) {
    $compiler = "$env:JAVA_HOME/bin/javac.exe"
} elseif (Test-Path 'C:/Program Files/Java/jdk-21/bin/javac.exe') {
    $compiler = 'C:/Program Files/Java/jdk-21/bin/javac.exe'
} else {
    $compiler = (Get-Command javac -ErrorAction Stop).Source
}
New-Item -ItemType Directory -Force build/classes | Out-Null
$sources = Get-ChildItem src -Recurse -Filter '*.java' | ForEach-Object FullName
& $compiler -encoding UTF-8 -d build/classes $sources
if ($LASTEXITCODE -ne 0) { throw 'Compilation failed' }
Write-Host 'Build successful.'
