import java.util.Locale;
import java.util.Scanner;

public class Atv_3 {
    
      public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner (System.in);
        Locale.setDefault(Locale.US);
        
        System.out.println("Dados da primeira pessoa");
        System.out.println("Digite o nome da primeira pessoa");
        String nome1 = sc.nextLine();

        System.out.println("Digite a idade da " + nome1);
        Float idade1 = sc.nextFloat();

        sc.nextLine();
        
        System.out.println("Dados da segunda pessoa");
        System.out.println("Digite o nome da segunda pessoa");
        String nome2 = sc.nextLine();

        System.out.println("Digite a idade da " + nome2);
        Float idade2 = sc.nextFloat();

        Float media = (idade1 + idade2)/2;
        System.out.printf("A média de idade entre  " + nome1 +" e " + nome2 + "é igual a " + media +"anos " + "\n");

        sc.close();
    }
}
