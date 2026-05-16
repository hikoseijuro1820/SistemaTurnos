package modelo;

public class Turno {

    private int id;

    private String nombreCliente;

    private String fechaTurno;

    private String horaTurno;

    public Turno() {
    }

    public Turno(
            String nombreCliente,
            String fechaTurno,
            String horaTurno
    ) {

        this.nombreCliente = nombreCliente;
        this.fechaTurno = fechaTurno;
        this.horaTurno = horaTurno;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public String getFechaTurno() {
        return fechaTurno;
    }

    public String getHoraTurno() {
        return horaTurno;
    }
}