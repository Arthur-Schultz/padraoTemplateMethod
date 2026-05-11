package padaria.templatemethod;

public class PaoDoce extends ProdutoPadaria {

    public String verificarQualidade() {

        if (this.calcularQualidade() >= 7.0f) {
            return "Produto aprovado";
        } else {
            return "Produto reprovado";
        }
    }

    @Override
    public String getTipo() {
        return "ProdutoPremium";
    }
}