# Demo Spring Boot: 
> ## Forwards logs to DazzleDuck server using dazzleudck-sql-logback.
- This is a demonstration project showing how to integrate Spring Boot with DazzleDuck SQL Server for centralized logging. It utilizes the dazzleduck-sql-logback appender to forward application logs directly to a SQL-based DazzleDuck instance.

## Features
- Automated Log Forwarding: Automatically sends SLF4J/Logback events to DazzleDuck SQL Server.
- Structured SQL Storage: Logs are stored in a relational format within DazzleDuck for easy querying.
- Minimal Configuration: Uses standard Spring Boot properties and a simple logback-spring.xml file.

## How It Works
- The application uses the standard SLF4J API for logging.
- The Logback framework captures these events.
- The DazzleDuck Appender intercepts the logs and executes an asynchronous INSERT into the configured DazzleDuck SQL Server.