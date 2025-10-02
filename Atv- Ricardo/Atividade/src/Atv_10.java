import java.util.Scanner;

public class Atv_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a duração em segundos: ");
        int duracaoTotal = sc.nextInt();

        int horas = duracaoTotal / 3600;
        int minutos = (duracaoTotal % 3600) / 60;
        int segundos = duracaoTotal % 60;

        System.out.printf("Tempo formatado: %02d:%02d:%02d%n", horas, minutos, segundos);

        sc.close();
    }
}
