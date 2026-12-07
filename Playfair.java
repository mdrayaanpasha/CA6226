
import java.security.Key;
import java.util.Scanner;


public class Main{

    static String allAlpha = "ABCDEFGHIKLMNOPQRSTUVWXYZ".toLowerCase();
    static char mat[][] = new char[5][5];
    static StringBuilder enc = new StringBuilder();
    static StringBuilder dec = new StringBuilder();

    public static void main(String[] args){


        Scanner in = new Scanner(System.in);
        System.out.print("Enter keyword: ");
        String key = in.next();

        System.out.print("Enter Message: ");
        String mess = in.next();
        mess = mess.replace("j","i");
        placeMe(key);
        PrintMatrix();
        encrypt(mess);
        System.out.println("Encrypted: " + enc);
        decrypt();
        System.out.println("Decrypted: " + dec);


    }

    // placment of string
    static void placeMe(String key){

        int keyPointer = 0;
        int alphabetPointer = 0;
        key = key.replace("j","i");
        
        for(int i=0; i < 5; i++){
            for(int j=0; j < 5; j++){

                boolean found = false;

                while (keyPointer < key.length()){
                    char toIns = key.charAt(keyPointer++);
                    int[] res = IsThereInMatrix(toIns);
                    
                    if(res[0] == -1){
                        mat[i][j] = toIns;
                        found = true;
                        break;
                    }

                }

                if(!found){
                    while(alphabetPointer < allAlpha.length()){
                        char ch = allAlpha.charAt(alphabetPointer++);

                        int[] res = IsThereInMatrix(ch);

                        if(res[0] == -1){
                            mat[i][j] = ch;
                            break;
                        }

                    }
                }
            }
        }


    }

    // given key... returns arr = [i,j]. pos of it in the matrix.. else return [-1,-1]
    static int[] IsThereInMatrix(char key){
        
        int[] res = {-1,-1};

        for(int i = 0; i < 5; i++){
            for(int j = 0; j < 5; j++){
                if(mat[i][j] == key){
                    res[0] = i;
                    res[1] = j;
                }
            }
        }

        return res;
    }

    static void PrintMatrix(){
         for(int i = 0; i < 5; i++){
            for(int j = 0; j < 5; j++){
                System.out.print(mat[i][j] + " ");
            }
        }

    }

   
    static void encrypt(String key){
        int n = key.length();
       
        char createPairs[][] = new char[(n / 2) + 1][2];
        int createPairIdx = 0;
       
        int seq = 0;

        //creating pairs...
        while (seq < n){
            char k1 = key.charAt(seq);
            char k2 = seq+1 < n  ? key.charAt(seq+1) == key.charAt(seq) ? 'x' : key.charAt(seq+1) : 'x';
            createPairs[createPairIdx][0] = k1;
            createPairs[createPairIdx][1] = k2;
            
            if(createPairs[createPairIdx][1] == 'x'){
                seq++;
            }else{
                seq += 2;
            }
            createPairIdx += 1;
           
           
        }

        // shifting pairs...
        for(int i = 0; i < createPairIdx; i++){
            char[] pair = createPairs[i];

            int[] idx_1 = IsThereInMatrix(pair[0]);
            int[] idx_2 = IsThereInMatrix(pair[1]);

            // same row..
            if(idx_1[0] == idx_2[0]){
                idx_1[1] = (idx_1[1] + 1) % 5;
                idx_2[1] = (idx_2[1] + 1) % 5;
            }

            // same col...
            else if(idx_1[1] == idx_2[1]){
                idx_1[0] = (idx_1[0] + 1) % 5;
                idx_2[0] = (idx_2[0] + 1) % 5;
            }

            // diff row n col...
            else{
                int temp = idx_1[1];
                idx_1[1] = idx_2[1];
                idx_2[1] = temp;
            }


            pair[0] = mat[idx_1[0]][idx_1[1]];
            pair[1] = mat[idx_2[0]][idx_2[1]];


            enc.append(pair[0]);
            enc.append(pair[1]);

        }
       
    }


    static void decrypt(){
        int pair_exp = enc.length() / 2;
        int pair_ptr = 0;
        char[][] pairs = new char[pair_exp][2];

        for(int i=0;i < enc.length(); i+=2){
            
            pairs[pair_ptr][0] = enc.charAt(i);
            pairs[pair_ptr][1] = enc.charAt(i+1);

            //find out the index of each item in pair.
            int[] idx_1 = IsThereInMatrix(pairs[pair_ptr][0]);
            int[] idx_2 = IsThereInMatrix(pairs[pair_ptr][1]);


            // if same row idx..
            if(idx_1[0] == idx_2[0]){
                idx_1[1] = (idx_1[1] + 4) % 5;
                idx_2[1] = (idx_2[1] + 4) % 5;
            }

            else if(idx_1[1] == idx_2[1]){
                idx_1[0] = (idx_1[0] + 4) % 5;
                idx_2[0] = (idx_2[0] + 4) % 5;
            }

            else{
                int temp = idx_2[1];
                idx_2[1] = idx_1[1];
                idx_1[1] = temp; 

            }
             

            dec.append(mat[idx_1[0]][idx_1[1]]);
            dec.append(mat[idx_2[0]][idx_2[1]]);

            pair_ptr++;

        }

    }
}