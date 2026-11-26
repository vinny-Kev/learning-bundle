package FileHandling.TextFiles;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

import static java.nio.file.Files.delete;


public class UpdateAndDeleteFile {
    public static void main(String[] args) {
        // Utilities
        Scanner sc = new Scanner(System.in);

        checkDirectoryForFiles(sc);
    }

    private static void checkDirectoryForFiles(Scanner sc) {
        // Check if files exist
        File directory = new File("src/FileHandling/TextFiles");

        // Make sure directory exists
        if(!directory.exists()){
            System.out.println("Directory does not exist, creating a new one.");
            directory.mkdir();
        }
        File[] files = directory.listFiles();

        if(files==null){
            System.out.println("Failed to list contents of the directory.");
        }
        boolean hasTxtFile = false;

        // Check the contents of the directory if any of the files end with a .txt file extension
        for(File file : files) {
            if(file.isFile() && file.getName().endsWith(".txt")) {
                System.out.println(file.getName() + " exists and is a text file.");
                hasTxtFile = true;
                System.out.println("What do you want to do with the text file?");
                System.out.println("1. Update");
                System.out.println("2. Delete");
                char input = sc.next().charAt(0);
                sc.nextLine();
                if(input=='1'){
                    update(file, sc);
                }
                if(input=='2'){
                    delete(file);
                }

            }

        }
        if (!hasTxtFile) {
            System.out.println("File does not exist, creating a new one.");
            CreateAndWriteFile createAndWriteFile = new CreateAndWriteFile();
            String filePath = createAndWriteFile.createFile();
            System.out.println("File Created at: " + filePath);
        }
    }

    private static void delete(File file) {
        if (file.delete()) {
            System.out.println("File successfully deleted.");
        } else {
            System.out.println("Failed to delete file.");
        }
    }


    /**
     * TODO:
     * 1. Store the current contents of the file into a list and allow the user to also edit the previous text not just write over them.
     *
     * @param file
     * @param sc
     */
    private static void update(File file, Scanner sc) {
        // Load files into memory
        List<String> lines = new ArrayList<>();

        // Write the contents of the file
        try(Scanner fileScanner = new Scanner(file);){
            while(fileScanner.hasNextLine()){
                lines.add(fileScanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        System.out.println("--File--");
        System.out.println("--Type END and hit enter to finish editing.--");
        for(String line : lines){
            System.out.println(line);
        }

        // Read edits from user input.
        StringBuilder newContent = new StringBuilder();

        while(true){
            String line = sc.nextLine();
            if(line.equals("END")) break;
            newContent.append(line).append(System.lineSeparator());
        }

        try (PrintWriter writer = new PrintWriter(file)){
            writer.println(newContent.toString());

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
