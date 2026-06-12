import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite seu texto: ");
        String texto = leitura.nextLine();

        String textoMaiúsculo = texto.toUpperCase();
        String textoMinúsculo = texto.toLowerCase();

        System.out.println("Texto em maiúsculo: " + textoMaiúsculo);
        System.out.println("Texto em minúsculo: " + textoMinúsculo);

        leitura.close();

    }
}