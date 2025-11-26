import java.util.Scanner;

public class Facturacion {

    public static void main(String[] args) {

        String nombreProducto;
        double precioProducto;
        int cantidad;
        final double IMPUESTO = 0.21;
        double dineroCliente;

        Scanner entrada = new Scanner(System.in);

        System.out.print("¡Hola! Por favor, ingrese el nombre del producto: ");
        nombreProducto = entrada.nextLine();

        System.out.print("¡Hola! Por favor, ingrese el precio del producto: ");
        precioProducto = entrada.nextDouble();

        System.out.print("¡Hola! Por favor, ingrese la cantidad a comprar: ");
        cantidad = entrada.nextInt();

        System.out.print("¡Hola! Por favor, ingrese el dinero del cliente: ");
        dineroCliente = entrada.nextDouble();

        double subtotal = precioProducto * cantidad;
        double totalAPagar = subtotal + (subtotal * IMPUESTO);

        int totalRedondeado = (int) totalAPagar;

        boolean puedeComprar = dineroCliente >= totalAPagar;

        System.out.println("\n========== TICKET ==========");
        System.out.println("Este es tu producto: " + nombreProducto);
        System.out.println("Así queda tu ´precio unitario: $" + precioProducto);
        System.out.println("Esta es la cantidad: " + cantidad);
        System.out.println("Este es tu subtotal: $" + subtotal);
        System.out.println("Este es el mpuesto (21%): $" + (subtotal * IMPUESTO));
        System.out.println("Este es tu total a pagar: $" + totalAPagar);
        System.out.println("Tu total redondeado $" + totalRedondeado);
        System.out.println("Dinero del cliente: $" + dineroCliente);
        System.out.println("¿Compra aprobada?: " + puedeComprar);
        System.out.println("============================");

        entrada.close();
    }
}
