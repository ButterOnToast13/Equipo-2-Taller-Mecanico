package model;

public class Pago {
    private int id;
    private int ordenServicioId;
    private String fecha;
    private double monto;
    private String metodo;

    public Pago() {}

    public Pago(int id, int ordenServicioId, String fecha, double monto, String metodo) {
        this.id = id;
        this.ordenServicioId = ordenServicioId;
        this.fecha = fecha;
        this.monto = monto;
        this.metodo = metodo;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getOrdenServicioId() { return ordenServicioId; }
    public void setOrdenServicioId(int ordenServicioId) { this.ordenServicioId = ordenServicioId; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }

    public String getMetodo() { return metodo; }
    public void setMetodo(String metodo) { this.metodo = metodo; }

    @Override
    public String toString() {
        return "Pago " + id + " - $" + monto + " (" + metodo + ")";
    }
}