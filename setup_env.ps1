# Setup local JDK 17 and Maven for current workspace without admin privileges
$toolsDir = "c:\Users\bhumi\OneDrive\Desktop\Bajaj-Project\temp_tools"

if (!(Test-Path $toolsDir)) {
    New-Item -ItemType Directory -Force -Path $toolsDir | Out-Null
}

# 1. Download and Extract JDK 17
$jdkDir = Join-Path $toolsDir "jdk"
if (!(Test-Path $jdkDir)) {
    $jdkZip = Join-Path $toolsDir "jdk.zip"
    Write-Host "Downloading Eclipse Temurin JDK 17..." -ForegroundColor Cyan
    Invoke-WebRequest -Uri "https://api.adoptium.net/v3/binary/latest/17/ga/windows/x64/jdk/hotspot/normal/adoptium" -OutFile $jdkZip
    
    Write-Host "Extracting JDK 17..." -ForegroundColor Cyan
    Expand-Archive -Path $jdkZip -DestinationPath $toolsDir
    
    # Rename extracted folder to "jdk" for simplicity
    $extractedFolder = Get-ChildItem $toolsDir -Directory | Where-Object { $_.Name -like "*jdk*" -and $_.Name -ne "jdk" }
    if ($extractedFolder) {
        Rename-Item -Path $extractedFolder.FullName -NewName "jdk"
    }
    Remove-Item $jdkZip
    Write-Host "JDK 17 setup complete." -ForegroundColor Green
} else {
    Write-Host "JDK 17 already exists in $jdkDir" -ForegroundColor Yellow
}

# 2. Download and Extract Apache Maven 3.9.16
$mavenDir = Join-Path $toolsDir "maven"
if (!(Test-Path $mavenDir)) {
    $mavenZip = Join-Path $toolsDir "maven.zip"
    Write-Host "Downloading Apache Maven 3.9.16..." -ForegroundColor Cyan
    Invoke-WebRequest -Uri "https://dlcdn.apache.org/maven/maven-3/3.9.16/binaries/apache-maven-3.9.16-bin.zip" -OutFile $mavenZip
    
    Write-Host "Extracting Maven 3.9.16..." -ForegroundColor Cyan
    Expand-Archive -Path $mavenZip -DestinationPath $toolsDir
    
    # Rename extracted folder to "maven" for simplicity
    $extractedFolder = Get-ChildItem $toolsDir -Directory | Where-Object { $_.Name -like "*maven*" -and $_.Name -ne "maven" }
    if ($extractedFolder) {
        Rename-Item -Path $extractedFolder.FullName -NewName "maven"
    }
    Remove-Item $mavenZip
    Write-Host "Maven 3.9.16 setup complete." -ForegroundColor Green
} else {
    Write-Host "Maven already exists in $mavenDir" -ForegroundColor Yellow
}

# Test local paths
$localJava = Join-Path $jdkDir "bin\java.exe"
$localMvn = Join-Path $mavenDir "bin\mvn.cmd"

if ((Test-Path $localJava) -and (Test-Path $localMvn)) {
    Write-Host "Setup successful!" -ForegroundColor Green
    & $localJava -version
    & $localMvn -version
} else {
    Write-Error "Setup validation failed. Please check paths."
}
