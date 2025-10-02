import java.util.Locale;
import java.util.Scanner;

public class Atv_5 {
    
      public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner (System.in);
        Locale.setDefault(Locale.US);
        

        System.out.println("Digite o preço do produto");
        Float preco = sc.nextFloat();

        System.out.println("Digite a quantidade comprada");
        Float quant = sc.nextFloat();
        
        System.out.println("Digite a quantidade de dinheiro entregue para compra ");
        Float dinheiro = sc.nextFloat();

        Float troco =  dinheiro - (preco * quant) ;

        System.out.printf("O troco a ser entregue para o cliente será  " + troco );
     
        sc.close();
    }
}
