package principal;

import dao.TurnoDAO;
import modelo.Turno;

public class Main {

    public static void main(String[] args) {

        TurnoDAO dao = new TurnoDAO();

        Turno turno =
                new Turno(
                        "Carlos",
                        "2026-05-20",
                        "10:00:00"
                );

        dao.insertarTurno(turno);

        dao.consultarTurnos();
    }
}