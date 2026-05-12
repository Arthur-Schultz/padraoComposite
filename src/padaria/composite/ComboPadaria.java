package padaria.composite;

public class ComboPadaria {

    private Conteudo combo;

    public void setCombo(Conteudo combo) {
        this.combo = combo;
    }

    public String getCombo() {

        if (this.combo == null) {
            throw new NullPointerException("Combo sem conteúdo");
        }

        return this.combo.getConteudo();
    }
}