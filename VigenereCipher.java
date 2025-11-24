import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class VigenereCipher {
    public static void main(String [] args) {
        // Step 2: Use a try-catch block
        try {
            
            // Step 3: Create File and Scanner objects
            File nameFile = new File("words.txt");
            Scanner reader = new Scanner(nameFile);
            System.out.println("Reading names from file...");
            
            // Step 4: Loop through the file and close
            while (reader.hasNextLine()) { // Checks if there is more to read
                String keyword = reader.nextLine(); // Reads the entire next line
                
                System.out.println(decode("Wv chu dusp waf txoisi eidl zboelrve?", keyword));
            }
            reader.close(); // Important: close the scanner

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
            e.printStackTrace(); // Prints detailed error info
        }
    }

        //System.out.println(encode("ATTACK AT DAWN", "LEMON"));
        
        //System.out.println(decode("LXFOPV EF RNHR", "LEMON"));
    
    
    public static String encode(String plainText, String keyword) {
        String ans = "";
        int index=0;
        for (int i = 0; i < plainText.length(); i++) {
            if(plainText.charAt(i) != ' ') {
                int addNum = keyword.charAt(index % keyword.length()) - 'A';
                int newIndex = (plainText.charAt(i) - 65 + addNum) % 26;
                ans += (char)(newIndex + 65);
                index++;
            } else {
                ans += " ";
            }
        } 
        return ans;
    }
    
    public static String decode(String cipherText, String keyword) {
        String ans = "";
        int index=0;
        for (int i = 0; i < cipherText.length(); i++) {
            if(cipherText.charAt(i) != ' ') {
                int addNum = keyword.charAt(index % keyword.length()) - 'A';
                int newIndex = (cipherText.charAt(i) - 65 - addNum + 26) % 26;
                ans += (char)(newIndex + 65);
                index++;
            } else {
                ans += cipherText.charAt(i);
            }
        } 
        return ans;
    }
}