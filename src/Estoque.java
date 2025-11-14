public class Estoque {

    public void mergeSort(Produto[] produtos, int n) {

        if (n < 2) {
            return;
        }

        int mid = n / 2;
        Produto[] l = new Produto[mid];
        Produto[] r = new Produto[n - mid];

        for (int i = 0; i < mid; i++) {
            l[i] = produtos[i];
        }

        for (int i = mid; i < n; i++) {
            r[i - mid] = produtos[i];
        }

        mergeSort(l, mid);
        mergeSort(r, n - mid);

        merge(produtos, l, r, mid, n - mid);
    }

    private void merge(Produto[] produtos, Produto[] l, Produto[] r,
                       int leftSize, int rightSize) {

        int i = 0;
        int j = 0;
        int k = 0;

        while(i < leftSize && j < rightSize) {
            if (l[i].getCodProd() <= r[j].getCodProd()) {
                produtos[k++] = l[i++];
            } else {
                produtos[k++] = r[j++];
            }
        }

        while(i < leftSize) {
            produtos[k++] = l[i++];
        }

        while(j < rightSize) {
            produtos[k++] = r[j++];
        }
    }
}