# Vistora AI Java Assignment

This project is a MySQL Database Crawler and Model Generator built with Spring Boot. It connects to a MySQL database, crawls the schema, and generates Java models.

## Prerequisites

- **Java 17** or higher
- **Maven** (3.6+)
- **MySQL Database**

## Configuration

Before running the application, you must create a configuration file named `crawler-config.json` in the root directory.

### Configuration Format (`crawler-config.json`)

```json
{
  "database": {
    "url": "jdbc:mysql://localhost:3306/your_database_name",
    "username": "your_username",
    "password": "your_password",
    "driverClassName": "com.mysql.cj.jdbc.Driver"
  },
  "output": {
    "packageName": "com.vistora.generated",
    "directory": "./generated-sources"
  }
}
```

- **database**: Credentials for the MySQL database you want to crawl.
- **output**: 
    - `packageName`: The Java package for the generated model classes.
    - `directory`: The root directory where source code will be generated.

## Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/surya2k05/-Vistora-AI-Java-Assignment-.git
   ```
2. Navigate to the project directory:
   ```bash
   cd -Vistora-AI-Java-Assignment-
   ```
3. Build the project using Maven:
   ```bash
   mvn clean install
   ```

## Running the Application

You can run the application using the Spring Boot Maven plugin:

```bash
mvn spring-boot:run
```

Or run the built JAR file directly (after building):

```bash
java -jar target/crawler-0.0.1-SNAPSHOT.jar
```

## Usage

Once running, the application exposes API endpoints to trigger the crawler and generator.

- **Crawl Database**: `POST /api/crawl`
- **Generate Models**: `POST /api/generate`

You can use `curl` or Postman to trigger these endpoints.
