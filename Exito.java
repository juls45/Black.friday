import java.util.Scanner;

public class DESCUENTO_BLACK_FRIDAY {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Declaración de variables
        String C = "Tecnologia";
        String categoria;
        String NP;
        int VU;
        int CP;
        double DA = 0.17;
        int VT;
        double D;
        double TP;

        boolean aplicaDescuento;

        // Entrada de datos
        System.out.println("Ingrese la categoria del producto:");
        categoria = sc.nextLine();

        System.out.println("Ingrese el nombre del producto:");
        NP = sc.nextLine();

        System.out.println("Ingrese el valor unitario del producto:");
        VU = sc.nextInt();

        System.out.println("Ingrese la cantidad del producto:");
        CP = sc.nextInt();

        // Proceso
        VT = VU * CP;

        // Verificación de la categoría (true o false)
        aplicaDescuento = categoria.equalsIgnoreCase(C);

        if (aplicaDescuento) {
            D = VT * DA;
        } else {
            D = 0;
        }

        TP = VT - D;

        // Salida
        System.out.println("\n--- RESULTADOS BLACK FRIDAY ---");
        System.out.println("Producto: " + NP);
        System.out.println("Valor total: " + VT);
        System.out.println("¿Aplica descuento?: " + aplicaDescuento);
        System.out.println("Descuento aplicado: " + D);
        System.out.println("Descuento equivalente: 17%");
        System.out.println("Total a pagar: " + TP);

        sc.close();
    }
}
