import java.io.File;

import java.io.File;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: JackAnalyzer <path to .jack file or directory>");
            return;
        }

        String inputPath = args[0];
        File inputFile = new File(inputPath);

        if (!inputFile.exists()) {
            System.out.println("Error: The specified path does not exist.");
            return;
        }

        try {
            if (inputFile.isFile()) {
                // Handle a single .jack file
                if (inputFile.getName().endsWith(".jack")) {
                    processFile(inputFile);
                } else {
                    System.out.println("Error: The specified file is not a .jack file.");
                }
            } else if (inputFile.isDirectory()) {
                // Handle a directory
                File[] files = inputFile.listFiles((dir, name) -> name.endsWith(".jack"));
                if (files != null && files.length > 0) {
                    for (File file : files) {
                        processFile(file);
                    }
                } else {
                    System.out.println("No .jack files found in the directory.");
                }
            } else {
                System.out.println("Error: The specified path is neither a file nor a directory.");
            }
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void processFile(File inputFile) throws IOException {
        // Get the output file path by replacing .jack with .xml in the same directory
        String outputFileName = inputFile.getName().replace(".jack", ".xml");
        File outputFile = new File(inputFile.getParent(), outputFileName);

        // Create and process the output file
        if (outputFile.createNewFile()) {
            System.out.println("Created output file: " + outputFile.getAbsolutePath());
        } else {
            System.out.println("Output file already exists, overwriting: " + outputFile.getAbsolutePath());
        }

        // Instantiate the JackAnalyzer and process the file
        JackAnalyzer jackAnalyzer = new JackAnalyzer(inputFile, outputFile);
        //jackAnalyzer.VersionZero(); // Adjust this method call as needed to match your implementation
    }
}

