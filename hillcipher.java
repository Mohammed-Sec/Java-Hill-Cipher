/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab3;

import java.util.ArrayList;

/**
 *
 * @author A
 */
public class hillcipher {
    ArrayList <Character> text =new <Character> ArrayList();
    
  public String encrypt_3x3(String text, int[][] key) {
        ArrayList<Character> text_temp = new ArrayList<>();
        String cipher = "";
        text = text.toLowerCase();
        for (int i = 0; i < text.length(); i++) {
            text_temp.add(text.charAt(i));
        }
        while (text_temp.size() % 3 != 0) { // pad with 'x' until divisible by 3
            text_temp.add('x');
        }
        for (int i = 0; i < text_temp.size(); i += 3) {
            for (int row = 0; row < 3; row++) {
                int sum = 0;
                for (int col = 0; col < 3; col++) {
                    int charValue = text_temp.get(i + col) - 'a';
                    sum += key[row][col] * charValue;
                }
                char cipherChar = (char) (((sum % 26) + 26) % 26 + 'a');
                cipher += cipherChar;
            }
        }
        return cipher.toUpperCase();
    }
  public String decrypt_3x3(String cipher,int key[][]){
        String text="";
        cipher=cipher.toLowerCase();
         ArrayList <Character> text_temp =new <Character> ArrayList();
         int [][]findinverse=new int[3][3];
            for(int i=0;i<cipher.length();i++){
            text_temp.add(cipher.charAt(i));
            
        }
         int det = key[0][0] * (key[1][1] * key[2][2] - key[1][2] * key[2][1])
                - key[0][1] * (key[1][0] * key[2][2] - key[1][2] * key[2][0])
                + key[0][2] * (key[1][0] * key[2][1] - key[1][1] * key[2][0]);
         
       det = ((det % 26) + 26) % 26;//if neg convert it to positive there another if det <0 det*-1
       //multiplictive Inverse of the determinant or if neg add 26 there are more way to find      
        int detInv = -1;
        for (int i = 1; i < 26; i++) {
            if ((det * i) % 26 == 1) {
                detInv = i;
                break;
            }
        }
        
        //  detInv is still -1 the matrix cannot be inverted  (invalid key)
        if (detInv == -1) {
            return "Error: Invalid key. Matrix is not invertible modulo 26.";
        }
       if(det==0){
           System.out.println("cannot find inverse");
           return "cannot find inverse";
       }
       findinverse[0][0] =  (key[1][1] * key[2][2] - key[1][2] * key[2][1]);
        findinverse[0][1] = -(key[0][1] * key[2][2] - key[0][2] * key[2][1]);
        findinverse[0][2] =  (key[0][1] * key[1][2] - key[0][2] * key[1][1]);

        findinverse[1][0] = -(key[1][0] * key[2][2] - key[1][2] * key[2][0]);
        findinverse[1][1] =  (key[0][0] * key[2][2] - key[0][2] * key[2][0]);
        findinverse[1][2] = -(key[0][0] * key[1][2] - key[0][2] * key[1][0]);

        findinverse[2][0] =  (key[1][0] * key[2][1] - key[1][1] * key[2][0]);
        findinverse[2][1] = -(key[0][0] * key[2][1] - key[0][1] * key[2][0]);
        findinverse[2][2] =  (key[0][0] * key[1][1] - key[0][1] * key[1][0]);//cofactor
        // Apply modulo 26 to the new inverse key
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                findinverse[i][j] = findinverse[i][j] * detInv;
                // Again, ensure positive modulo
                findinverse[i][j] = ((findinverse[i][j] % 26) + 26) % 26; 
            }
        }

       
        for (int i = 0; i < cipher.length(); i += 3) {
            for (int row = 0; row < 3; row++) {
                int sum = 0;
                for (int col = 0; col < 3; col++) {
                    int charValue = cipher.charAt(i + col) - 'a';
                    sum += findinverse[row][col] * charValue;
                }
                text += (char) ((sum % 26) + 'a');
            }
        }
        
        return text.toUpperCase();
        
  }
  public String encrypt_2x2(String text,int[][]key){
        ArrayList <Character> text_temp =new <Character> ArrayList();
         String cipher="";
       text=text.toLowerCase();
        for(int i=0;i<text.length();i++){
          text_temp.add(text.charAt(i));
            
        }
        if(text_temp.size()%2!=0){
            text_temp.add('x');
        }
        for(int i=0;i<text_temp.size();i+=2){
     
      for(int r=0;r<2;r++){
           int sum=0;
          for(int c=0;c<2;c++){
              int charValue = text_temp.get(i + c)-'a'; 
              sum+=key[r][c]*charValue;
          }
          char charcipher = (char)((sum % 26) + 'a');
      cipher+=charcipher;
  }
  }
        return cipher.toUpperCase();
       
  }
  public String decrypt_2x2(String cipher,int[][]key){
      String plain = "";
        int[][] inverseKey = new int[2][2];
        cipher=cipher.toLowerCase();
       //det =axd-bxc
        int det = (key[0][0] * key[1][1]) - (key[0][1] * key[1][0]);
        
      //to find moudluar postive
        det = ((det % 26) + 26) % 26;
        
        //Inverse of the determinant
        int detInv = -1;
        for (int i = 1; i < 26; i++) {
            if ((det * i) % 26 == 1) {
                detInv = i;
                break;
            }
        }
        
        
        if (detInv == -1) {
            return "Error: Invalid key. Matrix is not invertible modulo 26.";
        }
        
        
        inverseKey[0][0] =  key[1][1];   // d
        inverseKey[0][1] = -key[0][1];   // -b
        inverseKey[1][0] = -key[1][0];   // -c
        inverseKey[1][1] =  key[0][0];   // a
        
        // ultiply by the modular inverse
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                inverseKey[i][j] = inverseKey[i][j] * detInv;
                
                inverseKey[i][j] = ((inverseKey[i][j] % 26) + 26) % 26; 
            }
        }
        
     
        for (int i = 0; i < cipher.length(); i += 2) {
            for (int row = 0; row < 2; row++) {
                int sum = 0;
                for (int col = 0; col < 2; col++) {
                    int charValue = cipher.charAt(i + col) - 'a';
                    sum += inverseKey[row][col] * charValue;
                }
                plain += (char)((sum % 26) + 'a');
            }
        }
        
        return plain;
  }
  
    
}
