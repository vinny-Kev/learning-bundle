package FileHandling.TextFiles;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CreateAndWriteFile {
    static void main() {
        //Utility
        Scanner sc = new Scanner(System.in);

        // Create the file and store the path for later use
        String filePath = createFile();

        writeFile(sc, filePath);
    }

    private static void writeFile(Scanner sc, String filePath) {
        // Prompt user what to put into the file
        System.out.println("What do you want to put in the text file?");
        String fileInput = sc.nextLine();
        sc.nextLine();
        // Write on the file
        try{
            FileWriter myWriter = new FileWriter(filePath);
            myWriter.write(fileInput);
            myWriter.close();
            System.out.println("Print Successful");
        }
        catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public static String createFile() {
        try {
            File myFile = new File("src/FileHandling/TextFiles/textFile.txt");
            if (myFile.createNewFile())
                System.out.println("File created" + myFile.getName());
            else{
                System.out.println("File already exists" + myFile.getName());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "src/FileHandling/TextFiles/textFile.txt";
    }

}
