import java.util.Locale;
import java.util.Scanner;

public class Atv_6 {
    
        public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner (System.in);
        Locale.setDefault(Locale.US);
        

        System.out.println("Digite o raio do ciruclo");
        Float raio = sc.nextFloat();

        Double area = (raio * raio) * 3.14159;

        System.out.printf("A área do circulo %.3f ", area );
     
        sc.close();
    }

}
