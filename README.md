# JSON Formatting Tool in Java

This project provides a Java implementation of a JSON formatting tool that can format compact JSON strings into a more readable format with proper indentation and line breaks.

## Features

- Formats compact JSON strings with proper indentation
- Supports nested objects and arrays
- Handles escaped characters correctly
- Provides customizable indentation (number of spaces per level)
- Includes JSON validation functionality
- Handles complex JSON structures with multiple levels of nesting

## Classes

### JsonFormatter
Main class that provides basic JSON formatting functionality with 2-space indentation by default.

### JsonFormatterUtil
Utility class that provides enhanced functionality including:
- Customizable indentation size
- JSON validation method

## Usage Examples

```java
// Basic formatting with default 2-space indentation
String compactJson = "{\"name\":\"John\",\"age\":30,\"city\":\"New York\"}";
String formattedJson = JsonFormatter.formatJson(compactJson);

// Custom indentation
String formattedJson = JsonFormatterUtil.formatJson(compactJson, 4); // 4 spaces per level

// Validation
boolean isValid = JsonFormatterUtil.isValidJson(jsonString);
```

## How It Works

The formatter processes the JSON string character by character, tracking:
- Current indentation level
- Whether inside quotes (to avoid formatting quoted content)
- Escape sequences to handle escaped quotes properly

The algorithm properly handles:
- Opening and closing braces/brackets
- Property separators
- Array/object separators
- Proper indentation based on nesting level

## Running Tests

The project includes a test class (`JsonFormatterTest`) that demonstrates various use cases:

```bash
javac -d target/classes src/main/java/*.java
javac -cp target/classes -d target/classes src/test/java/JsonFormatterTest.java
java -cp target/classes JsonFormatterTest
```

## Example Output

Input: `{"name":"John","age":30,"city":"New York"}`
Output:
```
{
  "name": "John",
  "age": 30,
  "city": "New York"
}
```
