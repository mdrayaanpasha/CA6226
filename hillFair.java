
import java.util.HashMap;
import java.util.Scanner;

public class hillFair{
    static HashMap<Character, Integer> AlphabetToNum = new HashMap<Character, Integer>();
    static HashMap<Integer,Character> NumToAlphabet =  new HashMap< Integer, Character>();
    
    static void createAlphaMap(){
        for(int i=0;i<26;i++){
            AlphabetToNum.put((char) ('a' + i ), i);
            NumToAlphabet.put(i,(char) ('a' + i ));
        }
    }   

    static int[] AlphaToNumPlain(String plain){
        int size = plain.length();
        int[] plain_num = new int[size];

        for(int i = 0; i < size; i++){
            plain_num[i] = AlphabetToNum.get(plain.charAt(i));
        }

        return plain_num;
    }

    static int[][] AlphaToNumKey(String key){
        int size = key.length();
        int colsize = size / 3;
        int[][] res = new int[colsize][3];
        int running_ptr_key = 0;

        for (int i = 0; i < colsize; i++) {
            for (int j = 0; j < 3; j++) {
                res[i][j] = AlphabetToNum.get(key.charAt(running_ptr_key));
                running_ptr_key++;
            }
        }

        return res;

    }
    

    static String encrypt(int[] plainText, int[][] key){
        int[] res = new int[3];
        int col_val;

        for (int i = 0; i < 3; i++) {
            col_val = 0;
            for (int j = 0; j < 3; j++) {
                col_val += key[i][j] * plainText[j];
            }
            res[i] = col_val;
        }

        for (int i = 0; i < 3; i++) {
            res[i] = res[i] % 26; 
        }

        char[] enc_mess = new char[3];

        for (int i = 0; i < 3; i++) {
            enc_mess[i] = NumToAlphabet.get(res[i]);
        }

        return new String(enc_mess);


    }
    
    static String decrypt(String message, int[][] key){

        char[] decrypt_arr = new char[3];
        int[] mess_int = new int[3];


        for (int i = 0; i < 3; i++) {
            mess_int[i] = AlphabetToNum.get(message.charAt(i));
        }

        int key_det =
            key[0][0] * (key[1][1] * key[2][2] - key[1][2] * key[2][1])
            - key[0][1] * (key[1][0] * key[2][2] - key[1][2] * key[2][0])
            + key[0][2] * (key[1][0] * key[2][1] - key[1][1] * key[2][0]);
        int scale = modInverse(key_det);
        if(scale == -1){
            return "Invalid Key";
        }

        int[][] adj = new int[3][3];

        adj[0][0] = key[1][1]*key[2][2] - key[1][2]*key[2][1];
        adj[0][1] = key[0][2]*key[2][1] - key[0][1]*key[2][2];
        adj[0][2] = key[0][1]*key[1][2] - key[0][2]*key[1][1];

        adj[1][0] = key[1][2]*key[2][0] - key[1][0]*key[2][2];
        adj[1][1] = key[0][0]*key[2][2] - key[0][2]*key[2][0];
        adj[1][2] = key[0][2]*key[1][0] - key[0][0]*key[1][2];

        adj[2][0] = key[1][0]*key[2][1] - key[1][1]*key[2][0];
        adj[2][1] = key[0][1]*key[2][0] - key[0][0]*key[2][1];
        adj[2][2] = key[0][0]*key[1][1] - key[0][1]*key[1][0];


        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                adj[i][j] = ((adj[i][j]) * scale % 26 + 26) % 26;
            }
        }

        int[] plain = new int[3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                plain[i] += adj[i][j] * mess_int[j];
            }
            plain[i] %= 26;
        }

        for (int i = 0; i < 3; i++) {
            decrypt_arr[i] = NumToAlphabet.get(plain[i]);
        }

        return new String(decrypt_arr);
        
    }

    static int modInverse(int det){
        det = ((det % 26) + 26) % 26;
        for (int i = 1; i < 26; i++) {
            if((det * i) % 26 == 1)
                return i;
        }
        return -1;
    }
    /* 
        c = p * k % 26;
        p = c * k^-1 % 26;
        k^-1 = 1 / |K| * Adj(K)

    */

        public static void main(String[] args) {
            createAlphaMap();
            Scanner s = new Scanner(System.in);
            System.out.println("Enter plain text: ");
            String plainText = s.nextLine();

            System.out.println("Enter Key: ");
            String Key = s.nextLine();

            int[] plainTextVec = AlphaToNumPlain(plainText);
            int[][] keyMat = AlphaToNumKey(Key);

            String enc_message = encrypt(plainTextVec, keyMat);

            System.err.println("Encrypted Message: " + enc_message);

            String dec_message = decrypt(enc_message, keyMat);
            System.out.println("Decrypted Message: " + dec_message);

            // for (int i = 0; i < keyMat.length; i++) {
            //     for (int j = 0; j < 3; j++) {
            //         System.err.println(keyMat[i][j]);
            //     }
            // }    

             


        }



}