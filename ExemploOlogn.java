public class ExemploOlogn {
    public static boolean buscaBinaria(int[] vetor, int valor) {
        int inicio = 0;
        int fim = vetor.length - 1;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;
            if (vetor[meio] == valor)
                return true;
            else if (vetor[meio] < valor)
                inicio = meio + 1;
            else
                fim = meio - 1;
        }
        return false;
    }

    public static void main(String[] args) {
        int[] v = {1, 4, 7, 9, 12, 15, 20};
        System.out.println(buscaBinaria(v, 12));
    }
}
