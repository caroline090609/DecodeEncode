public class TheCaesarCipher {
    public static void main(String [] args) {
        for(int i = 1; i < 25; i ++) {
            System.out.println(encode("Migyncgym cn cm nby jyijfy hi ihy wuh cguachy uhsnbcha iz qbi xi nby nbcham hi ihy wuh cguachy.", i));
        }
        
        System.out.println(decode("DSS! BCD!", 4));
    }
    
    public static String encode(String plainText, int key) {
        String ans = "";
        for(int i = 0; i < plainText.length(); i++) {
            char startLetter = plainText.charAt(i);
            if(Character.isUpperCase(startLetter) == true) {
                int newIndex = startLetter - 65;
                newIndex = (newIndex + key) % 26;
                newIndex += 65;
                char newLetter = (char)newIndex;
                ans += newLetter;
            } else if(Character.isLowerCase(startLetter) == true) {
                int newIndex = startLetter - 97;
                newIndex = (newIndex + key) % 26;
                newIndex += 97;
                char newLetter = (char)newIndex;
                ans += newLetter;
            } else {
                ans += plainText.charAt(i);
            }
            //int newIndex = startLetter - 65;
            //newIndex = (newIndex + key) % 26;
            //newIndex += 65;
            //char newLetter = (char)newIndex;
            //char newLetter = (char)(startLetter + key);
            //ans += newLetter;
        }
        return ans;
    }
    
    public static String decode(String cipherText, int key) {
        String ans = "";
        for(int i = 0; i < cipherText.length(); i++) {
            char startLetter = cipherText.charAt(i);
            if(Character.isUpperCase(startLetter) == true) {
                int newIndex = startLetter - 65;
                newIndex = ((newIndex - key) % 26 + 26) % 26;
                //if (newIndex < 0) {
                //    newIndex = newIndex - key + 25;
                //}
                newIndex += 65;
                char newLetter = (char)newIndex;
                ans += newLetter;
            } else if(Character.isLowerCase(startLetter) == true) {
                int newIndex = startLetter - 97;
                newIndex = ((newIndex - key) % 26 + 26) % 26;
                //if (newIndex < 0) {
                //    newIndex = newIndex - key + 26;
                //}
                newIndex += 97;
                char newLetter = (char)newIndex;
                ans += newLetter;
            } else {
                ans += cipherText.charAt(i);
            }
            //char startLetter = cipherText.charAt(i);
            //char newLetter = (char)(startLetter - key);
            //ans += newLetter;
        }
        return ans;
    }
}