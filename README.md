# LoadingInformation_jdk23

A demo showing two common ways to load application configuration:
- From operating system Environment Variables
- From a properties file on the classpath (db.properties), both directly and via a tiny helper (PropsConfig)

The examples focus on typical database settings: DB_URL, DB_USER, DB_PASSWORD.

## Project structure
```
LoadingInformation_jdk23/
├─ pom.xml
├─ src/
│  └─ main/
│     ├─ java/se/lexicon/
│     │  ├─ Main.java           # runnable demo with 3 examples
│     │  └─ PropsConfig.java    # small utility for properties
│     └─ resources/
│        └─ db.properties       # sample properties file (on classpath)
```

## Requirements
- Java 23
- Maven
- An IDE like IntelliJ IDEA
- 
> JDK 23 because of the Java documentation with Markdown Syntax

## Quick start
1) Clone the project and open a terminal in the project root.

2) Run `idea .` to open the project in IntelliJ IDEA.`
 - Alternatively, open the project in your IDE of choice.

## Configuration options
You can supply the same values in two ways. The examples print whatever is available.

### A) Environment variables
Set these variables in your OS or in your IDE run configuration:
- DB_URL
- DB_USER
- DB_PASSWORD

In IntelliJ IDEA (Run/Debug Configurations):
- Environment variables: DB_URL=jdbc:mysql://localhost:3306/mydb;DB_USER=root;DB_PASSWORD=1234

The Main.environmentVariable() example reads them with System.getenv("<NAME>").

### B) Properties file (classpath)
The file src/main/resources/db.properties is included on the classpath at runtime. Example content:
- DB_URL=jdbc:mysql://localhost:3306/mydb
- DB_USER=root
- DB_PASSWORD=1234

There are two ways demonstrated to read it:
1) Basic approach — Main.propertiesFile_Basic()
2) Utility class (PropsConfig) — Main.propertiesFile_WithUtilClass()
   - Provides PropsConfig.get(key) and PropsConfig.get(key, defaultValue)

## What the program does
Main.main runs three demos in this order:
1) environmentVariable() — prints DB_URL, DB_USER, DB_PASSWORD from environment variables
2) propertiesFile_Basic() — directly loads db.properties and prints values
3) propertiesFile_WithUtilClass() — reads the same values via PropsConfig

## Troubleshooting
- I see "db.properties not found on the classpath":
  - Ensure db.properties exists under src/main/resources, and you rebuilt the project.
- Null values printed for env vars:
  - Confirm you actually set DB_URL, DB_USER, DB_PASSWORD in your terminal/session or IDE Run Configuration.
- Running with older JDK:
  - The pom uses maven.compiler.source/target 23. Either use JDK 23 or change these properties to match your JDK version.

## Notes
- This project does not perform any real database connection; it only demonstrates configuration loading patterns.
