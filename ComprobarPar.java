import java.util.Scanner;

public class ComprobarPar {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("Introduce un número entero: ");
        int numero = entrada.nextInt();
        
        // Lógica para determinar si es par
        if (numero % 2 == 0) {
            System.out.println(numero + " es un número par.");
        } else {
            System.out.println(numero + " es un número impar.");
        }
        
        entrada.close();
    }
}