package padaria.templatemethod;

public abstract class ProdutoPadaria {

    private int codigo;
    protected String nome;
    private float ingrediente1;
    private float ingrediente2;

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getIngrediente1() {
        return ingrediente1;
    }

    public void setIngrediente1(float ingrediente1) {
        this.ingrediente1 = ingrediente1;
    }

    public float getIngrediente2() {
        return ingrediente2;
    }

    public void setIngrediente2(float ingrediente2) {
        this.ingrediente2 = ingrediente2;
    }

    public float calcularQualidade() {
        return (this.ingrediente1 + this.ingrediente2) / 2;
    }

    public abstract String verificarQualidade();

    public String getTipo() {
        return "Produto";
    }

    public String getInfo() {
        return getTipo() + "{" +
                "codigo=" + this.codigo +
                ", nome='" + this.nome + '\'' +
                ", resultado=" + this.verificarQualidade() +
                '}';
    }
}