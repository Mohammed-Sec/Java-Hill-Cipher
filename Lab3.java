/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab3;

import java.util.Scanner;

/**
 *
 * @author A
 */
public class Lab3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
        hillcipher hc = new hillcipher();

        
        int[][] key2x2=new int[2][2] ;
        int[][] key3x3 = new int[3][3];
           
//the chanlgeing if bad matrix like word if and is will be the same or word aa and an or bb or bo the cioher text will be the same that why we add devi in hill cipher  class
        System.out.println("=== Hill Cipher Program ===");
        System.out.println("1. Encrypt 2x2");
        System.out.println("2. Decrypt 2x2");
        System.out.println("3. Encrypt 3x3");
        System.out.println("4. Decrypt 3x3");
        System.out.print("Choose an option (1-4): ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // 

        System.out.print("Enter the text: ");
        // Remove spaces there another like ^[a-z],"" it's the same ro remove space
        String input = scanner.nextLine().replaceAll("\\s+", ""); 

        String result = "";

        switch (choice) {
            case 1:
                for(int i=0;i<2;i++){
                    for(int j=0;j<2;j++){
                        System.out.print("Enter row-----"+i+"  column-----"+j+"======");
                        key2x2[i][j]=scanner.nextInt();
                    }
                    System.out.println(" row----  "+i);
                }
                result = hc.encrypt_2x2(input, key2x2);
                System.out.println("Encrypted Text: " + result);
                break;
                
            case 2:
                  for(int i=0;i<2;i++){
                    for(int j=0;j<2;j++){
                        System.out.print("Enter row-----"+i+"  column-----"+j+"======");
                        key2x2[i][j]=scanner.nextInt();
                    }
                    System.out.println(" row----"+i);
                }
                result = hc.decrypt_2x2(input, key2x2);
                System.out.println("Decrypted Text: " + result);
                break;
            case 3:
                for(int i=0;i<3;i++){
                    for(int j=0;j<3;j++){
                        System.out.print("Enter row-----"+i+"  column-----"+j+"======");
                        key3x3[i][j]=scanner.nextInt();
                    }
                    System.out.println(" row----"+i);
                }
                result = hc.encrypt_3x3(input, key3x3);
                System.out.println("Encrypted Text: " + result);
                break;
            case 4:
                   for(int i=0;i<3;i++){
                    for(int j=0;j<3;j++){
                        System.out.print("Enter row-----"+i+"  column-----"+j+"======");
                        key3x3[i][j]=scanner.nextInt();
                    }
                    System.out.println(" row----"+i);
                }
                result = hc.decrypt_3x3(input, key3x3);
                System.out.println("Decrypted Text: " + result);
                break;
            default:
                System.out.println("Invalid choice. Please restart and choose 1, 2, 3, or 4.");
                break;
        }
    }
    
}
