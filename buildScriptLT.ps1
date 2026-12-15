$env:Path = "C:\Program Files\Java\jdk-21\bin;" + $env:Path
Write-Host "Long build on LT, 21"
$global:repo = Join-Path $env:USERPROFILE ".m2\repository"
$global:h2 = Join-Path $repo "com\h2database\h2\2.4.240\h2-2.4.240.jar"
$global:cpCompile = "$h2"
$global:cpRun = "target\classes;$h2"
if (Test-Path target\classes) { Remove-Item -Recurse -Force target\classes }
New-Item -ItemType Directory -Force target\classes | Out-Null
if (Test-Path src\main\resources) {
    Copy-Item -Recurse -Force src\main\resources\* target\classes\
}
[xml]$pom = Get-Content "pom.xml"
$version = $pom.project.version
"build.version=$version" | Set-Content -Encoding ascii "target\classes\version.properties"
Write-Host "Version: $version"
javac --release 21 -cp "$cpCompile" -d target\classes -encoding UTF-8 -sourcepath src\main\java src\main\java\com\whatchamacallitwharf\WW.java