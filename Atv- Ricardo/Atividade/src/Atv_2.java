import java.util.Locale;
import java.util.Scanner;

public class Atv_2 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner (System.in);
        Locale.setDefault(Locale.US);
        
        System.out.println("Digite a largura do retângulo");
        float largura = sc.nextFloat();

        System.out.println("Digite a altura do retângulo");
        float altura = sc.nextFloat();

        float area = largura * altura;
        float perimetro =   altura + altura + largura + largura;
        float pitagoras =   (altura * altura) + (largura * largura);
        double h = Math.sqrt(pitagoras);

        System.out.printf("A área do retângulo é " + area + "\n");

        System.out.printf("O perimetro do retângulo é " + perimetro + "\n");

        System.out.printf("A diagonal do retângulo é %.4f", h );
        sc.close();
    }

}
