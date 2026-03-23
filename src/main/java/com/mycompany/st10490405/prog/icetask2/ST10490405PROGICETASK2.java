/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.st10490405.prog.icetask2;
import java.util.Scanner;
/**
 *
 * @author nkoka
 */
public class ST10490405PROGICETASK2 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        String name, surname;
        int age;
        Boolean TF;
        TF = false;
        System.out.print("\nEnter your name: ");
        name = scan.nextLine();

        System.out.print("\nEnter your surname: ");
        surname = scan.nextLine();
        
        System.out.print("\nEnter your age: ");
        age = scan.nextInt();
        
        
        CheckIdentity(TF,name, surname, age);
        
        
        TF = CheckIdentity(TF, name, surname, age);
        if (TF == true){
            System.out.print("It is Jack");
        } else System.out.print("This is NOT Jack");
    }
    
    static Boolean CheckIdentity(Boolean TF, String name, String surname, int age){
       
        if (name.equals("Jack")){
             
            if (surname.equals("Khoza")){
                
                if (age == 25){
                    TF = true;
                    return TF;
                }return TF;
                
            }return TF;
            
        } return TF;
         
           
    }

}
