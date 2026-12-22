package base.enums;

public enum TipoZapato {
    DEPORTIVO("Deportivo"),
    CASUAL("Casual"),
    FORMAL("Formal"),
    BOTA("Bota"),
    SANDALIA("Sandalia");

    private String valor;

    TipoZapato(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}