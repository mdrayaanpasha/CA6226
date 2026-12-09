import java.util.Scanner;

public class vignerCipher {


    static char[][] AlphaMap = new char[26][26];

    static void createAlphaMap(){
        for(int i=0;i<26;i++){
            for(int j=0;j<26;j++){
                AlphaMap[i][j] = (char) ('A' + (i + j) % 26);
            }
        }
    }




    static String getPreCipher(String Plain, String Key){
        int size = Plain.length();
        int key_size = Key.length();
        char[] res_arr = new char[size];
        int running_ptr_key = 0;

        for (int i = 0; i < size; i++) {
            res_arr[i] = Key.charAt(i % key_size);
        }

        return new String(res_arr);
    }


    static String Encrypt(String Plain, String preCipher){
        int len = preCipher.length();
        char[] enc_arr = new char[len];

        for(int i=0;i < len ; i++){
            int row = Plain.charAt(i) - 'A';
            int col = preCipher.charAt(i) - 'A';

            enc_arr[i] = AlphaMap[row][col];
        }

        return new String(enc_arr);
    }

    static String Decrypt(String Cipher, String preCipher) {
        int len = Cipher.length();
        char[] dec_arr = new char[len];

        for (int i = 0; i < len; i++) {
            int row = Cipher.charAt(i) - 'A';
            int col = preCipher.charAt(i) - 'A';

            dec_arr[i] = (char) ('A' + (row - col + 26) % 26);
        }

        return new String(dec_arr);
    }

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.println("Plain Text: ");
        String plainText = s.nextLine();

        System.out.println("Key: ");
        String key = s.nextLine();

        String preCipher = getPreCipher(plainText, key);

        System.out.println("PRE CIPHER: " + preCipher);

        createAlphaMap();
    
        String encText = Encrypt(plainText, preCipher);

        System.out.println("Encrypted: " + encText);
        String Decrypt = Decrypt(encText, preCipher);
        System.out.println("Decrypted: " + Decrypt);
        
        



    }
}

