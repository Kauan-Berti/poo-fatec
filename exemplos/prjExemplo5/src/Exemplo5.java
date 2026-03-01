/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Berti
 */
public class Exemplo5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int cont = 1, num;
        
        
        num = (int) (Math.random() * 100);
        System.out.println("\t\t\tTABUADA DO " + num);
        
        
        while(cont <= 10){
        System.out.println(num + " x " + cont + " = " + cont * num);
        cont++;
        }
        
        
        
        

    }
    
}
