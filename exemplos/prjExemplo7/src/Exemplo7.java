
/**
 *
 * @author Berti
 */
public class Exemplo7 {

    public static void main(String[] args) {
        
        int[] Tabnum; //Declaração
        int Cont;
        
        Tabnum = new int[3]; //Criação
        
        Tabnum[0] = 34;
        Tabnum[1] = 18;
        Tabnum[2] = 27;
        
        for (Cont = 0;  Cont < 3; Cont++) {
            System.out.println("Conteudo de TabNum[" + Cont + "]= ");
            System.out.print(Tabnum[Cont]);
                
        }
                                    
    }
    
}
