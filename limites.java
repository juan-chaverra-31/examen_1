/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package logintentoss;

/**
 *
 * @author Sala 101
 */

import java.util.Scanner;
public class Limitaintentis {
    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       
        Scanner sc = new Scanner(System.in);
        
        System.out.println ("Bienvennido profesor");
        System.out.println ("Ingresa secion porfavorr");
        
        

        String use = "profesor";
        String pass = "2025";
        Boolean acceso = false;
        
      
        
        for(int i = 1; i <= 3; i++){
           
           System.out.println("digige su usuario");
           String U = sc.nextLine();

           System.out.println("digite la Contraseña");
           String P = sc.nextLine();
           
              
                   
           
           if (UserIn.equals(Use) && PassIn.equals(pass)) {
               System.out.println ("Biennvenido usted estaa ingresando a el sisstema");
               acceso = true;
               break;
                     
           }
           else {
              System.out.println("Datos invalidos, intenta de nuevooo"); 
              
           }
        }
        if (!acceso){
            System.out.println("muchos intentoss, muchos intentos haszlo mas tarde ");
            sc.close();
        }
        
        
        
        
    }
    
}
