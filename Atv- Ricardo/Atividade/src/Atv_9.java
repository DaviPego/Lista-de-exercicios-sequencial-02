import java.util.Locale;
import java.util.Scanner;

public class Atv_9 {
        public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner (System.in);
        Locale.setDefault(Locale.US);
        

        System.out.println("Digite a primeira medida");
        Float A = sc.nextFloat();

        System.out.println("Digite a segunda medida");
        Float B = sc.nextFloat();
        
        System.out.println("Digite a terceira medida");
        Float C = sc.nextFloat();

        Float quadrado =  A*A ;

        Float retan = (A*B)/2;
        
        Float trap = (A+B) * C /2;

        System.out.printf("A área do quadrado é:  %.3f \n",quadrado );
        System.out.printf("A área do retângulo é:  %.3f \n", retan );
        System.out.printf("A área do trapézio é: %.3f ", trap );
     
        sc.close();
    }
}
