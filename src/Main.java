import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Estoque estoque = new Estoque();

        Produto banana = new Produto("Banana", 10, 3, 1);
        Produto maca = new Produto("Maça", 15, 4, 2);
        Produto abacaxi = new Produto("Abacaxi", 12, 8, 3);
        Produto pera = new Produto("Pera", 20, 5, 4);
        Produto melao = new Produto("Melão", 18, 15, 5);

        Produto[] produtos = new Produto[]{abacaxi, banana, maca, melao, pera};

        estoque.mergeSort(produtos, produtos.length);

        System.out.println("Produtos ordenados pelo código:");
        System.out.println(Arrays.toString(produtos));

        System.out.println();
        System.out.println("================");
        System.out.println();

        System.out.println("Pesquise pelo código do produto desejado: (1 - 5)");
        int codigoProduto = scanner.nextInt();

        int i = pesquisaBinaria(produtos, produtos.length, codigoProduto);

        System.out.println(produtos[i]);
    }

    private static int pesquisaBinaria(Produto[] produtos, int tamanho, int codigoProduto) {

        int start = 0;
        int end = tamanho - 1;
        int mid;

        while (start <= end) {
            mid = (start + end) / 2;

            if (produtos[mid].getCodProd() == codigoProduto) {
                return mid;
            } else if (produtos[mid].getCodProd() < codigoProduto) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }
}