import java.util.*;
public class Main {
    public static int calcularTotalVasos(int niveles){
        if(niveles<=0 || niveles>100){
            return 0;
        }
        return niveles + calcularTotalVasos(niveles - 1);
    }

    public static int calcularTotalGalletas(int galletas){
        if(galletas<=1 || galletas>100){
            return 1;
        }
        return galletas + calcularTotalGalletas(galletas/2);
    }

    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.println("Ingrese la opción que desea realizar\n1.Calcular Total Vasos\n2.Calcular Total Galletas\n");
        int opcion = sc.nextInt();
        switch (opcion){
            case 1:
                Scanner numNiveles = new Scanner(System.in);
                System.out.print("Ingrese el número de niveles entre 1 y 100: ");
                String entrada = numNiveles.nextLine();
                try {
                    int niveles = Integer.parseInt(entrada); // intenta convertir
                    System.out.println("Total vasos: " + calcularTotalVasos(niveles));
                } catch (NumberFormatException e) {
                    System.out.println("Error: Debe ingresar un número entero.");
                }
                break;
            case 2:
                Scanner numGalletas = new Scanner(System.in);
                System.out.print("Ingrese el número de galletas entre 1 y 100: ");
                String entradaG = numGalletas.nextLine();
                try {
                    int galletas = Integer.parseInt(entradaG); // intenta convertir
                    System.out.println("Total galletas: " + calcularTotalGalletas(galletas));
                } catch (NumberFormatException e) {
                    System.out.println("Error: Debe ingresar un número entero.");
                }
                break;
        }
    }
}