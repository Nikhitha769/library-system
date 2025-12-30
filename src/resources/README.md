# Resources Directory

This directory contains configuration and resource files for the Library Management System.

## Files Description

### application.properties
Main configuration file containing:
- Application metadata (name, version, author)
- File paths and directory settings
- Library business rules (borrowing limits, loan periods, fine rates)
- Display settings and UI preferences
- Logging configuration

### messages.properties
Internationalization file containing all user-facing messages:
- Menu labels and titles
- Success/error messages
- Input validation messages
- Statistical report headers
- Export and file operation messages

### log4j2.properties
Logging configuration file:
- Console and file appenders
- Log level settings
- Output format patterns
- Package-specific logging rules

## Usage

These resource files are loaded automatically by the application at runtime. They can be modified without recompiling the code to change:
- Application behavior and settings
- User interface text and messages
- Logging configuration

## Customization

### Application Settings
Edit `application.properties` to modify:
- Maximum books per member
- Loan period duration
- Fine calculation rates
- File locations

### Messages
Edit `messages.properties` to:
- Change language/terminology
- Customize user messages
- Add new message keys

### Logging
Edit `log4j2.properties` to:
- Change log levels (DEBUG, INFO, WARN, ERROR)
- Modify output formats
- Add new log appenders
