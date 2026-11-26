public class Tarjeta extends MetodoPago {
    private String numero;

    public Tarjeta(String titular, double limite, String numero) {
        super(titular, limite);
        this.numero = numero;
    }

    @Override
    public double calcularComision(double monto) {
        return monto * 0.035; // 3.5% de comisión
    }

    @Override
    public String mostrarInformacion() {
        return "Tarjeta (" + numero + ") - " + super.mostrarInformacion();
    }
}
