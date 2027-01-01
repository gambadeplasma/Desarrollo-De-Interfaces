package mansionzombiegrafica.clases;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public final class HistoricoPartidas {

    public static final Path ARCHIVO = Path.of("historico.txt");
    public static final String[] COLUMNAS = {
        "Resultado", "Dificultad", "Habitación", "PV restantes", "¿Botiquín?", "Armas", "Protecciones"
    };

    private HistoricoPartidas() {
    }

    public static boolean existe() {
        return Files.isRegularFile(ARCHIVO);
    }

    public static void crearSiNoExiste() throws IOException {
        if (!Files.exists(ARCHIVO)) {
            Files.createFile(ARCHIVO);
        }
    }

    public static void registrar(boolean victoria, Habitacion habitacion) throws IOException {
        Superviviente superviviente = habitacion.getSuperviviente();
        String linea = String.join(";",
                victoria ? "VICTORIA" : "DERROTA",
                habitacion.getDificultad().name(),
                String.valueOf(habitacion.getNumHabitacion()),
                String.valueOf(Math.max(superviviente.getPtsVida(), 0)),
                superviviente.tieneBotiquin() ? "Sí" : "No",
                String.valueOf(superviviente.getArmas()),
                String.valueOf(superviviente.getProtecciones()))
                + System.lineSeparator();
        Files.writeString(ARCHIVO, linea, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public static String[][] leer() throws IOException {
        if (!Files.isRegularFile(ARCHIVO)) {
            return new String[0][COLUMNAS.length];
        }
        List<String[]> filas = new ArrayList<>();
        for (String linea : Files.readAllLines(ARCHIVO, StandardCharsets.UTF_8)) {
            if (!linea.isBlank()) {
                filas.add(linea.split(";", -1));
            }
        }
        return filas.toArray(new String[0][]);
    }
}
