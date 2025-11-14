public class Produto {

    private String nome;
    private int qntd;
    private double precoUnit;
    private int codProd;

    public Produto(String nome, int qntd, double precoUnit, int codProd) {
        this.nome = nome;
        this.qntd = qntd;
        this.precoUnit = precoUnit;
        this.codProd = codProd;
    }

    public int getCodProd() {
        return codProd;
    }

    @Override
    public String toString() {
        return "Produto: " + nome + ", quantidadde: " + qntd + ", precoUnit: R$" + precoUnit;
    }
}