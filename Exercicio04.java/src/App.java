// Nome: Mateus Augusto de Mello Orladi
// RA: 1252211623445

public class App {

    public static int contarPares(int[] numeros) {
        int contador = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) { // % 2 == 0 → é par
                contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {
        int[] valores = {1, 2, 3, 4, 5, 6};
        System.out.println("Quantidade de pares: " + contarPares(valores));
    }
}