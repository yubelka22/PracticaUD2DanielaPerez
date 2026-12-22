package base.enums;

public enum Puesto {
    GERENTE("Gerente"),
    VENDEDOR("Vendedor"),
    CAJERO("Cajero"),
    ALMACENISTA("Almacenista");

    private String valor;

    Puesto(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}