# Environment Setup & Execution Guide

## 1. Install Maven (Windows)
Since you are on Windows and don't have `mvn` (Maven) installed, follow these steps:

1.  **Download**:
    *   Go to [https://maven.apache.org/download.cgi](https://maven.apache.org/download.cgi).
    *   Download the **Binary zip archive** (e.g., `apache-maven-3.9.6-bin.zip`).

2.  **Install**:
    *   Extract the zip file to a folder, e.g., `C:\Program Files\Maven\apache-maven-3.9.6`.

3.  **Configure Environment Variables**:
    *   Press `Win + S`, search for **"Edit the system environment variables"**, and open it.
    *   Click **Environment Variables**.
    *   Under **System variables**, find `Path` and click **Edit**.
    *   Click **New** and add the path to the `bin` folder:
        *   `C:\Program Files\Maven\apache-maven-3.9.6\bin`
    *   Click **OK** on all dialogs.

4.  **Verify**:
    *   Close and reopen your terminal (PowerShell or Command Prompt).
    *   Run: `mvn -version`.
    *   You should see the Apache Maven version info.

---

## 2. What To Do Next

Once Maven is installed:

### Step A: Configure the Database
1.  Open `d:\vistora-AI\crawler-config.json` (or `src/main/resources/application.properties`).
2.  Update the `url`, `username`, and `password` to match your local MySQL server.
    *   Example URL: `jdbc:mysql://localhost:3306/your_database_name`

### Step B: Build the Project
Open your terminal in `d:\vistora-AI` and run:
```powershell
mvn clean install
```
This downloads dependencies and compiles the code.

### Step C: Run the Crawler
Run the application:
```powershell
mvn spring-boot:run
```

### Step D: Generate Models
Once the app is running (you'll see Spring Boot logs):
1.  Open a second terminal.
2.  Trigger the generation using `curl` (or use Postman/Browser):
    ```powershell
    curl -X POST "http://localhost:8080/api/generate"
    ```
3.  Check the `generated-sources` folder in your project directory for the new Java files.
