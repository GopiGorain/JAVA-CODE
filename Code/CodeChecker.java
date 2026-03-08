import java.io.*;
import java.util.Scanner;

public class CodeChecker {
    public static void main(String[] args) {
        // 1. Source code file path (change this path as per your file location)
        String sourceFilePath = "practice.java"; // Replace with your actual file name
        
        // 2. Expected output
        String expectedOutput = "1,2,4,5,"; // Replace with the expected output for your test case
        
        try {
            // 3. Compile the Java code
            boolean compilationSuccess = compileJavaCode(sourceFilePath);
            if (!compilationSuccess) {
                System.out.println("Compilation failed. Check your code.");
                return;
            }
            
            // 4. Execute the compiled program and capture its output
            String actualOutput = executeJavaCode(sourceFilePath.replace(".java", ""));
            
            // 5. Compare the actual output with the expected output
            if (actualOutput.trim().equals(expectedOutput.trim())) {
                System.out.println("Test passed! Your output matches the expected output.");
            } else {
                System.out.println("Test failed!");
                System.out.println("Expected Output: " + expectedOutput);
                System.out.println("Actual Output: " + actualOutput);
            }
        } catch (Exception e) {
            System.out.println("An error occurred while checking your code: " + e.getMessage());
        }
    }
    
    // Method to compile Java code
    private static boolean compileJavaCode(String filePath) throws IOException, InterruptedException {
        ProcessBuilder pb = new ProcessBuilder("javac", filePath);
        Process process = pb.start();
        process.waitFor();
        return process.exitValue() == 0;
    }
    
    // Method to execute compiled Java code and capture its output
    private static String executeJavaCode(String className) throws IOException, InterruptedException {
        ProcessBuilder pb = new ProcessBuilder("java", className);
        pb.redirectErrorStream(true);
        Process process = pb.start();
        
        // Capture output
        StringBuilder output = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }
        }
        process.waitFor();
        return output.toString();
    }
}

