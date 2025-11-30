public class ExemploOn {
    public static boolean buscaLinear(int[] vetor, int valor) {
        for (int x : vetor) {
            if (x == valor) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] v = {3, 9, 12, 7, 5};
        System.out.println(buscaLinear(v, 7));
    }
}
