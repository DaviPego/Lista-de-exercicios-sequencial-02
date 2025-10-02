import java.util.Locale;
import java.util.Scanner;

public class Atv_7 {
        public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner (System.in);
        Locale.setDefault(Locale.US);
        



        System.out.println("Digite o nome do funcionário ");
        String func = sc.nextLine();

        System.out.println("Digite o valor que ele recebe por hora");
        Float hora = sc.nextFloat();

        System.out.println("Digite a quantidade de horas trabalhadas");
        Float quant = sc.nextFloat();

        Float pag = hora * quant;

        System.out.printf(" O valor a pagar para  " + func + " será %.2f", pag );
        sc.close();
    }
}
