import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
public class FileInspector
{ public static void main(String[] args)
    {
        JFileChooser chooser = new JFileChooser(new File("src"));

        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION)
        {
            File selectedFile = chooser.getSelectedFile();

            int lineCount = 0;
            int wordCount = 0;
            int characterCount = 0;

            try
            {
                BufferedReader reader = Files.newBufferedReader(selectedFile.toPath());

                String line;

                while ((line = reader.readLine()) != null)
                {
                    System.out.println(line);

                    lineCount++;

                    characterCount += line.length();

                    String trimmedLine = line.trim();

                    if (!trimmedLine.isEmpty())
                    {
                        String[] words = trimmedLine.split("\\s+");
                        wordCount += words.length;
                    }
                }

                reader.close();

                System.out.println("\n----- FILE SUMMARY -----");
                System.out.println("File Name: " + selectedFile.getName());
                System.out.println("Number of Lines: " + lineCount);
                System.out.println("Number of Words: " + wordCount);
                System.out.println("Number of Characters: " + characterCount);
            }
            catch (IOException e)
            {
                System.out.println("Error reading file: " + e.getMessage());
            }
        }
        else
        {
            System.out.println("No file selected.");
        }
    }
}