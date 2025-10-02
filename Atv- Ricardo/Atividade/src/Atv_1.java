import java.util.Locale;
import java.util.Scanner;

public class Atv_1 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner (System.in);
         Locale.setDefault(Locale.US);

        System.out.println("Digite a largura do terreno");
        float largura = sc.nextFloat();

        System.out.println("Digite o comprimento do terreno");
        float comprimento = sc.nextFloat();

        System.out.println("Digite o valor do metro quadrado");
        float metro = sc.nextFloat();

        float area = largura * comprimento;
        float preco =   area * metro;

        System.out.printf("A área do terreno é " + area + "\n");

        System.out.printf ("O preço a pagar na área será de " + preco);
     
        sc.close();
    }

}
