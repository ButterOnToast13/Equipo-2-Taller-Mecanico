package model;

public class Turno {
    private int id;
    private String fecha;
    private String hora;
    private int vehiculoId;
    private String descripcion;

    public Turno() {}

    public Turno(int id, String fecha, String hora, int vehiculoId, String descripcion) {
        this.id = id;
        this.fecha = fecha;
        this.hora = hora;
        this.vehiculoId = vehiculoId;
        this.descripcion = descripcion;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }

    public int getVehiculoId() { return vehiculoId; }
    public void setVehiculoId(int vehiculoId) { this.vehiculoId = vehiculoId; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    @Override
    public String toString() {
        return fecha + " " + hora + " - " + descripcion;
    }
}