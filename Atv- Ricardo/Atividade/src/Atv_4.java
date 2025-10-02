import java.util.Locale;
import java.util.Scanner;

public class Atv_4 {
    
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner (System.in);
        Locale.setDefault(Locale.US);
        

        System.out.println("Digite o primeiro número");
        int x = sc.nextInt();

        System.out.println("Digite o segundo número");
        int y = sc.nextInt();
        
        int soma = x+y;

        System.out.printf("A soma dos dois número é igual a " + soma );
     
        sc.close();
    }
}
