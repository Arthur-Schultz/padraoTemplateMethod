package padaria.templatemethod;

public class Main {

    public static void main(String[] args) {

        PaoFrances paoFrances = new PaoFrances();

        paoFrances.setCodigo(1);
        paoFrances.setNome("Pão Francês");
        paoFrances.setIngrediente1(7.0f);
        paoFrances.setIngrediente2(6.0f);

        System.out.println(paoFrances.getInfo());

        System.out.println();

        PaoDoce paoDoce = new PaoDoce();

        paoDoce.setCodigo(2);
        paoDoce.setNome("Pão Doce");
        paoDoce.setIngrediente1(8.0f);
        paoDoce.setIngrediente2(7.0f);

        System.out.println(paoDoce.getInfo());
    }
}