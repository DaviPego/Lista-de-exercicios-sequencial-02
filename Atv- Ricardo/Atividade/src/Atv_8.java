import java.util.Locale;
import java.util.Scanner;

public class Atv_8 {
        public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner (System.in);
        Locale.setDefault(Locale.US);
        

        System.out.println("Digite a distância total percorrida");
        Float dist = sc.nextFloat();

        System.out.println("Digite a quantidade de combustivel gasta");
        Float quant = sc.nextFloat();
        
    

        Float med =  dist/quant ;

        System.out.printf("Consumo médio: %.3f ", med );
        sc.close();
    }
}
