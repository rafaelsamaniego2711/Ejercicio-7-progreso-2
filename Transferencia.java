public class Transferencia extends MetodoPago {
    private String banco;

    public Transferencia(String titular, double limite, String banco) {
        super(titular, limite);
        this.banco = banco;
    }

    @Override
    public double calcularComision(double monto) {
        return 1.50; // Tarifa fija por transferencia
    }

    @Override
    public String mostrarInformacion() {
        return "Transferencia (" + banco + ") - " + super.mostrarInformacion();
    }
}
