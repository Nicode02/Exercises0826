public class Main {
    public static int calcularTotalVasos(int niveles){
        int inicio = 0;
        for(int i = 1; i <= niveles; i++){
            inicio = inicio+i;
        }
        return inicio;
    }

    public static int calcularTotalGalletas(int galletas){
        int suma = 0;
        while (galletas > 0){
            suma = suma + galletas;
            galletas = galletas/2;
        }
        return suma;
    }

    public static void main(String[] args) {
        System.out.println(calcularTotalVasos(8));
        System.out.println(calcularTotalGalletas(5));
    }
}