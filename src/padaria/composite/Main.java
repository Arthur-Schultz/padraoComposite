package padaria.composite;

public class Main {

    public static void main(String[] args) {

        Produto cafe = new Produto("Café", 5.0f);
        Produto pao = new Produto("Pão Francês", 2.5f);
        Produto sonho = new Produto("Sonho", 7.0f);

        Categoria cafeDaManha = new Categoria("Café da Manhã");

        cafeDaManha.addConteudo(cafe);
        cafeDaManha.addConteudo(pao);
        cafeDaManha.addConteudo(sonho);

        ComboPadaria combo = new ComboPadaria();

        combo.setCombo(cafeDaManha);

        System.out.println(combo.getCombo());
    }
}