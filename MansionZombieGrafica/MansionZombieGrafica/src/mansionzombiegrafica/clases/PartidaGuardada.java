package mansionzombiegrafica.clases;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class PartidaGuardada {

    private static final Path ARCHIVO = Path.of("partida.bin");
    private static final int CABECERA = 0x4D5A4731; // "MZG1"
    private static final int VERSION = 1;

    private PartidaGuardada() {
    }

    public static boolean existeArchivo() {
        return Files.isRegularFile(ARCHIVO);
    }

    public static void guardar(Habitacion habitacion) throws IOException {
        if (!habitacion.estaEnCurso()) {
            throw new IOException("Solo se puede guardar una partida en curso.");
        }
        Superviviente superviviente = habitacion.getSuperviviente();
        try (DataOutputStream out = new DataOutputStream(Files.newOutputStream(ARCHIVO))) {
            out.writeInt(CABECERA);
            out.writeInt(VERSION);
            out.writeUTF(habitacion.getDificultad().name());
            out.writeInt(habitacion.getNumHabitacion());
            out.writeInt(habitacion.getIntentosBusqueda());
            out.writeInt(habitacion.getNumZombies());
            out.writeInt(superviviente.getPtsVida());
            out.writeInt(superviviente.getArmas());
            out.writeBoolean(superviviente.tieneBotiquin());
            out.writeInt(superviviente.getProtecciones());
        }
    }

    public static Habitacion cargar() throws IOException {
        try (DataInputStream in = new DataInputStream(Files.newInputStream(ARCHIVO))) {
            int cabecera = in.readInt();
            int version = in.readInt();
            if (cabecera != CABECERA || version != VERSION) {
                throw new IOException("Formato de partida guardada no válido.");
            }
            Dificultad dificultad;
            try {
                dificultad = Dificultad.valueOf(in.readUTF());
            } catch (IllegalArgumentException ex) {
                throw new IOException("Dificultad guardada no válida.", ex);
            }
            int numHabitacion = in.readInt();
            int intentosBusqueda = in.readInt();
            int numZombies = in.readInt();
            int ptsVida = in.readInt();
            int armas = in.readInt();
            boolean botiquin = in.readBoolean();
            int protecciones = in.readInt();
            Habitacion habitacion = new Habitacion(dificultad, numHabitacion, intentosBusqueda,
                    numZombies, ptsVida, armas, botiquin, protecciones);
            if (!habitacion.estaEnCurso()) {
                throw new IOException("La partida guardada no está en curso.");
            }
            return habitacion;
        }
    }

    public static void eliminar() throws IOException {
        Files.deleteIfExists(ARCHIVO);
    }
}
