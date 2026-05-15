import java.util.Scanner;

public class CalculadoraDescuento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese el precio original del juego: ");
        double precioOriginal = sc.nextDouble();
        
        double descuento = precioOriginal * 0.15;
        double precioFinal = precioOriginal - descuento; // hola
        
        System.out.println("Monto del descuento: $" + descuento);
        System.out.println("Precio final a pagar: $" + precioFinal);
    }
}
