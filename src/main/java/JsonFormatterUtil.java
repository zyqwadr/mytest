/**
 * Utility class for JSON formatting operations
 */
public class JsonFormatterUtil {
    
    /**
     * Formats a JSON string with customizable indentation
     * @param json The JSON string to format
     * @param indentSize Number of spaces for each indentation level
     * @return Formatted JSON string
     */
    public static String formatJson(String json, int indentSize) {
        if (json == null || json.trim().isEmpty()) {
            return json;
        }
        
        json = json.trim();
        StringBuilder formatted = new StringBuilder();
        int indentLevel = 0;
        boolean inQuotes = false;
        boolean escapeNext = false;
        String indent = " ".repeat(indentSize);
        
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
                    appendIndent(formatted, indentLevel, indent);
                    break;
                case '}':
                case ']':
                    indentLevel--;
                    formatted.append('\n');
                    appendIndent(formatted, indentLevel, indent);
                    formatted.append(c);
                    break;
                case ',':
                    formatted.append(c);
                    formatted.append('\n');
                    appendIndent(formatted, indentLevel, indent);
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
     * Formats a JSON string with default 2-space indentation
     */
    public static String formatJson(String json) {
        return formatJson(json, 2);
    }
    
    /**
     * Adds indentation based on the current level and specified indent string
     */
    private static void appendIndent(StringBuilder sb, int indentLevel, String indent) {
        for (int i = 0; i < indentLevel; i++) {
            sb.append(indent);
        }
    }
    
    /**
     * Validates if a string is a valid JSON
     */
    public static boolean isValidJson(String jsonString) {
        try {
            formatJson(jsonString);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}