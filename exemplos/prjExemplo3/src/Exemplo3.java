/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Berti
 */
public class Exemplo3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int num;
        num = (int) (Math.random() * 100);

        if (num <= 50){
            System.out.println("O número " + num + " é menor ou igual a 50");
        } else {
            System.out.println("O número " + num + " é maior que 50");
        }
    }
    
}
