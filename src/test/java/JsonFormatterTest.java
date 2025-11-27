public class JsonFormatterTest {
    
    public static void main(String[] args) {
        System.out.println("=== JSON Formatter Test ===\n");
        
        // Test 1: Basic object formatting
        String basicJson = "{\"name\":\"John\",\"age\":30,\"city\":\"New York\"}";
        System.out.println("Test 1 - Basic Object:");
        System.out.println("Input: " + basicJson);
        System.out.println("Output:\n" + JsonFormatter.formatJson(basicJson));
        System.out.println();
        
        // Test 2: Nested object formatting
        String nestedJson = "{\"person\":{\"name\":\"John\",\"age\":30,\"address\":{\"street\":\"123 Main St\",\"zipcode\":\"10001\"}},\"hobbies\":[\"reading\",\"swimming\"]}";
        System.out.println("Test 2 - Nested Object:");
        System.out.println("Input: " + nestedJson);
        System.out.println("Output:\n" + JsonFormatter.formatJson(nestedJson));
        System.out.println();
        
        // Test 3: Array formatting
        String arrayJson = "[{\"id\":1,\"name\":\"John\"},{\"id\":2,\"name\":\"Jane\"}]";
        System.out.println("Test 3 - Array:");
        System.out.println("Input: " + arrayJson);
        System.out.println("Output:\n" + JsonFormatter.formatJson(arrayJson));
        System.out.println();
        
        // Test 4: Custom indentation
        String customIndentJson = "{\"name\":\"John\",\"age\":30,\"city\":\"New York\"}";
        System.out.println("Test 4 - Custom Indentation (4 spaces):");
        System.out.println("Input: " + customIndentJson);
        System.out.println("Output:\n" + JsonFormatterUtil.formatJson(customIndentJson, 4));
        System.out.println();
        
        // Test 5: Validation
        String validJson = "{\"name\":\"John\",\"age\":30}";
        String invalidJson = "{\"name\":\"John\", \"age\":30,}";
        System.out.println("Test 5 - Validation:");
        System.out.println("Valid JSON: " + validJson);
        System.out.println("Is valid: " + JsonFormatterUtil.isValidJson(validJson));
        System.out.println("Invalid JSON: " + invalidJson);
        System.out.println("Is valid: " + JsonFormatterUtil.isValidJson(invalidJson));
        System.out.println();
        
        // Test 6: JSON with escaped characters
        String escapedJson = "{\"message\":\"He said, \\\"Hello World!\\\"\",\"path\":\"C:\\\\Users\\\\John\"}";
        System.out.println("Test 6 - Escaped Characters:");
        System.out.println("Input: " + escapedJson);
        System.out.println("Output:\n" + JsonFormatter.formatJson(escapedJson));
    }
}