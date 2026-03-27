package model;

public class OrdenServicio {
    private int id;
    private int turnoId;
    private int servicioId;
    private int cantidad;
    private double precioTotal;

    public OrdenServicio() {}

    public OrdenServicio(int id, int turnoId, int servicioId, int cantidad, double precioTotal) {
        this.id = id;
        this.turnoId = turnoId;
        this.servicioId = servicioId;
        this.cantidad = cantidad;
        this.precioTotal = precioTotal;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getTurnoId() { return turnoId; }
    public void setTurnoId(int turnoId) { this.turnoId = turnoId; }

    public int getServicioId() { return servicioId; }
    public void setServicioId(int servicioId) { this.servicioId = servicioId; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public double getPrecioTotal() { return precioTotal; }
    public void setPrecioTotal(double precioTotal) { this.precioTotal = precioTotal; }

    @Override
    public String toString() {
        return "Orden " + id + " - Total: $" + precioTotal;
    }
}