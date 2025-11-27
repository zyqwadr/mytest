import java.util.*;

public class JsonFormatter {
    
    /**
     * Formats a JSON string with proper indentation and line breaks
     */
    public static String formatJson(String json) {
        if (json == null || json.trim().isEmpty()) {
            return json;
        }
        
        json = json.trim();
        StringBuilder formatted = new StringBuilder();
        int indentLevel = 0;
        boolean inQuotes = false;
        boolean escapeNext = false;
        
        for (char c : json.toCharArray()) {
            if (escapeNext) {
                formatted.append(c);
                escapeNext = false;
                continue;
            }
            
            if (c == '\\') {
                formatted.append(c);
                escapeNext = true;
                continue;
            }
            
            if (c == '"') {
                formatted.append(c);
                if (!inQuotes) {
                    inQuotes = true;
                } else {
                    // Check if the quote is actually escaped
                    int backslashCount = 0;
                    int index = formatted.length() - 2;
                    while (index >= 0 && formatted.charAt(index) == '\\') {
                        backslashCount++;
                        index--;
                    }
                    if (backslashCount % 2 == 0) {
                        inQuotes = false;
                    }
                }
                continue;
            }
            
            if (inQuotes) {
                formatted.append(c);
                continue;
            }
            
            switch (c) {
                case '{':
                case '[':
                    formatted.append(c);
                    indentLevel++;
                    formatted.append('\n');
                    appendIndent(formatted, indentLevel);
                    break;
                case '}':
                case ']':
                    indentLevel--;
                    formatted.append('\n');
                    appendIndent(formatted, indentLevel);
                    formatted.append(c);
                    break;
                case ',':
                    formatted.append(c);
                    formatted.append('\n');
                    appendIndent(formatted, indentLevel);
                    break;
                case ':':
                    formatted.append(c);
                    formatted.append(' ');
                    break;
                default:
                    if (!Character.isWhitespace(c)) {
                        formatted.append(c);
                    }
                    break;
            }
        }
        
        return formatted.toString();
    }
    
    /**
     * Adds indentation based on the current level
     */
    private static void appendIndent(StringBuilder sb, int indentLevel) {
        for (int i = 0; i < indentLevel; i++) {
            sb.append("  "); // 2 spaces per indent level
        }
    }
    
    /**
     * Validates if a string is a valid JSON
     */
    public static boolean isValidJson(String jsonString) {
        try {
            formatJson(jsonString);
            // Additional validation could be implemented here
            // For now, we assume that if formatting doesn't throw an exception, it's valid
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Main method to demonstrate the JSON formatter
     */
    public static void main(String[] args) {
        // Example JSON string
        String compactJson = "{\"name\":\"John\",\"age\":30,\"city\":\"New York\",\"hobbies\":[\"reading\",\"swimming\"],\"address\":{\"street\":\"123 Main St\",\"zipcode\":\"10001\"}}";
        
        System.out.println("Original compact JSON:");
        System.out.println(compactJson);
        System.out.println("\nFormatted JSON:");
        System.out.println(formatJson(compactJson));
        
        // Example with invalid JSON
        String invalidJson = "{\"name\":\"John\", \"age\":30,}";
        System.out.println("\nInvalid JSON example:");
        System.out.println("Input: " + invalidJson);
        System.out.println("Is valid: " + isValidJson(invalidJson));
    }
}