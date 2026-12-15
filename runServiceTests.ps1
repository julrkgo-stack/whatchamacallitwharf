$env:Path = "C:\Program Files\Java\jdk-21\bin;" + $env:Path
Write-Host "Compile and run VesselService self-tests"

$repo = Join-Path $env:USERPROFILE ".m2\repository"
$h2 = Join-Path $repo "com\h2database\h2\2.4.240\h2-2.4.240.jar"
$jack = Join-Path $repo "com\healthmarketscience\jackcess\jackcess\4.0.5\jackcess-4.0.5.jar"
$cpCompile = "target\classes;$h2;$jack"
$cpRun = "target\classes;$h2;$jack"

if (-not (Test-Path target\classes)) {
    New-Item -ItemType Directory -Force target\classes | Out-Null
}

if (Test-Path src\main\resources) {
    Copy-Item -Recurse -Force src\main\resources\* target\classes\
}

javac --release 21 -cp "$cpCompile" -d target\classes -encoding UTF-8 -sourcepath src\main\java src\main\java\com\whatchamacallitwharf\service\VesselServiceSelfTestRunner.java
if ($LASTEXITCODE -ne 0) {
    exit $LASTEXITCODE
}

java -cp "$cpRun" com.whatchamacallitwharf.service.VesselServiceSelfTestRunner
