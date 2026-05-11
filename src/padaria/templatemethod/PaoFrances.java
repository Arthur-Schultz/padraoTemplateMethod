package padaria.templatemethod;

public class PaoFrances extends ProdutoPadaria {

    public String verificarQualidade() {

        if (this.calcularQualidade() >= 6.0f) {
            return "Produto aprovado";
        } else {
            return "Produto reprovado";
        }
    }
}