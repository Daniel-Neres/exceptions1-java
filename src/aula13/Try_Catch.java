/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula13;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Daniel Neres
 */
public class Try_Catch {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        try {
            String[] vect = sc.nextLine().split(" ");
            int position = sc.nextInt();
            System.out.println(vect[position]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid position. ");
        }catch(InputMismatchException e){
            System.out.println("Input Error.");
        }
        
        System.out.println("End of program");
        sc.close();
    }

}
