# Database Schema Crawler & Java Model Generator

## Overview
This Spring Boot project connects to a MySQL database, reads its schema
using JDBC `DatabaseMetaData`, and auto-generates Java model classes
for each table.


## Key Features
- Reads tables, columns, primary & foreign keys
- JSON‐based configuration
- REST APIs for metadata and model generation
- Java class generation using JavaPoet



## Tech Stack
- Java 24
- Spring Boot
- MySQL
- JDBC
- JavaPoet
- Maven



## APIs
- `GET /api/metadata`
- `POST /api/models/generate`

Generated models are stored in:
generated-src/com/vistora/generated





## Run Steps
1. Update `config/dbconfig.json`
2. Run Spring Boot application
3. Call `/api/models/generate`



## Outcome
Eliminates manual entity creation by generating Java classes directly
from database schema.
