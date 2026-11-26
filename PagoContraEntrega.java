public class PagoContraEntrega extends MetodoPago {
    private String direccionEntrega;

    public PagoContraEntrega(String titular, double limite, String direccionEntrega) {
        super(titular, limite);
        this.direccionEntrega = direccionEntrega;
    }

    @Override
    public double calcularComision(double monto) {
        return 3.00; // Recargo fijo por cobro en destino
    }

    @Override
    public String mostrarInformacion() {
        return "Contra Entrega (" + direccionEntrega + ") - " + super.mostrarInformacion();
    }
}
