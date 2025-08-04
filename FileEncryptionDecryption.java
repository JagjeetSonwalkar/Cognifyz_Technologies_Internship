import java.io.*;
import java.nio.file.*;
import java.util.Scanner;

public class FileEncryptionDecryption 
{
    private static final int BUFFER_SIZE = 8192;   // 8 KiB chunks
    private static final int iKey = 249; // key

    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        /////////////////////////////////////////
        String sMode = null, sInputPath = null, sOutputPath = null;
        // final int iKey = 249;

        // Choose mode
        System.out.print("Encrypt or Decrypt? (E/D): ");
        sMode = scanner.nextLine().toUpperCase();
        while(!sMode.equals("E") && !sMode.equals("D")) 
        {
            System.out.print("Please enter E or D: ");
            sMode = scanner.nextLine().toUpperCase();
        }

        // file paths
        System.out.print("Input file path : ");
        sInputPath = scanner.nextLine().trim();
        System.out.print("Output file path: ");
        sOutputPath = scanner.nextLine().trim();

        // Process file
        try 
        {
            processFile(Paths.get(sInputPath), Paths.get(sOutputPath), (byte)iKey);
            System.out.printf("%s complete! ➜ %s%n", sMode.equals("E") ? "Encryption" : "Decryption", sOutputPath);
        } 
        catch(IOException e1) 
        {
            System.err.println("I/O error: " + e1.getMessage());
        }
    }

    private static void processFile(Path pIn, Path pOut, byte iKey) throws IOException 
    {
        if(pOut.getParent() != null) 
        {
            Files.createDirectories(pOut.getParent());
        }

        try(InputStream  inputStreamObj = new BufferedInputStream(Files.newInputStream(pIn));
        OutputStream outputStreamObj = new BufferedOutputStream(Files.newOutputStream(pOut))) 
        {
            byte[] buffer = new byte[BUFFER_SIZE];
            int bytesRead;
            while ((bytesRead = inputStreamObj.read(buffer)) != -1) 
            {
                for (int i = 0; i < bytesRead; i++) 
                {
                    buffer[i] ^= iKey;     
                }
                outputStreamObj.write(buffer, 0, bytesRead);
            }
        }
    }
}
