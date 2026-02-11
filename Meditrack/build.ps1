# Check if Java is available
if (-not (Get-Command 'java' -ErrorAction SilentlyContinue)) {
    Write-Host "Java is not installed or not in PATH" -ForegroundColor Red
    exit 1
}

# Check if Maven is available
if (-not (Get-Command 'mvn' -ErrorAction SilentlyContinue)) {
    Write-Host "Maven is not installed or not in PATH" -ForegroundColor Red
    exit 1
}

# Build the project
Write-Host "Compiling MediTrack..." -ForegroundColor Green
mvn compile

if ($LASTEXITCODE -ne 0) {
    Write-Host "Compilation failed" -ForegroundColor Red
    exit $LASTEXITCODE
}

Write-Host "Compilation successful!" -ForegroundColor Green

# Run the test application
Write-Host "Running TestRunner..." -ForegroundColor Green
mvn exec:java -Dexec.mainClass="com.airtribe.meditrack.api.TestRunner"
