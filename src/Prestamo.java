public class Prestamo {
    private String solicitante;
    private String fecha;

    public Prestamo(String solicitante) {
        this.solicitante = solicitante;
        this.fecha = "Hoy";
    }

    public String getSolicitante() { return solicitante; }
    public String getFecha() { return fecha; }

    @Override
    public String toString() {
        return "Prestamo a: " + solicitante + " (" + fecha + ")";
    }
}