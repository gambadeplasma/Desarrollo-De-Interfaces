package mansionzombiegrafica.clases;

import java.util.Random;

public class Habitacion {

    private int maxHabitaciones = 0;
    private int numHabitacion;
    private int intentosBusqueda;
    private int numZombies;
    private Zombie zombie;
    private final Superviviente superviviente;


    public Habitacion(Dificultad dificultad) {
                 
        switch (dificultad) {
            case FACIL -> maxHabitaciones = 5;
            case MEDIO -> maxHabitaciones = 7;
            case DIFICIL -> maxHabitaciones = 10;
            default -> throw new IllegalArgumentException("Dificultad desconocida: " + dificultad);
        }
        
        this.numHabitacion = 1;
        this.intentosBusqueda = 3;
        this.numZombies = 1;
        this.zombie = new Zombie();
        this.superviviente = new Superviviente();        
        
    }

    private Zombie nuevoZombie() {
        numZombies++;
        return new Zombie();
    }

    public void resultadoBusqueda(int result) {

        if (result <= 75) {
            int ruido = hacerRuido();

            if(ruido <= 40) {
                System.out.println("No ha pasado nada...");
            } else if(ruido <= 80) {
                System.out.println("Aparece un zombie.");
                nuevoZombie();
            } else {
                System.out.println("Aparecen dos zombies.");
                nuevoZombie();
                nuevoZombie();
            }

        } else if (result <= 90) {

            if (superviviente.tieneBotiquin()) {
                System.out.println("Ya tienes un botiquín.");
            } else {
                System.out.println("Has encontrado un botiquín.");
                superviviente.setBotiquin(true);
            }

        } else if (result <= 95) {

            System.out.println("Has encontrado una protección.");
            superviviente.sumaProteccion();

        } else {

            System.out.println("Has encontrado un arma.");
            superviviente.sumaArma();
        }

    }

    public int hacerRuido() {

        Random rand = new Random();

        return rand.nextInt(100) + 1;
    }

    public String turnoCombate(int numTurno) {

        StringBuilder texto = new StringBuilder();
        texto.append(">> TURNO ").append(numTurno).append(" <<\n");

        int ataqueSuperviviente = superviviente.atacar();
        zombie.setPtsVida(zombie.getPtsVida() - ataqueSuperviviente);
        texto.append("> El superviviente ataca con valor ").append(ataqueSuperviviente).append(".\n");

        if (zombie.getPtsVida() > 0) {

            int ataqueZombie = zombie.atacar();
            superviviente.setPtsVida(superviviente.getPtsVida() - ataqueZombie);
            texto.append("> El zombie ataca con valor ").append(ataqueZombie).append(".\n");

        } else {
            if (numZombies > 0) {
                numZombies--;
            }
            texto.append("El zombie ha sido derrotado.\n");
        }

        if (superviviente.getPtsVida() <= 0) {
            texto.append("GAME OVER.\n");
        }

        return texto.toString();
    }

    public void siguienteZombie() {
        if (numZombies > 0) {
            this.zombie = new Zombie();
        }
    }

    public void avanzarHabitacion() {

        numHabitacion++;
        intentosBusqueda = 3;
        nuevoZombie();
    }

    public void curarse() {
        superviviente.curar();
    }

    public int getNumZombies() {
        return numZombies;
    }

    public Superviviente getSuperviviente() {
        return superviviente;
    }

    public Zombie getZombie() {
        return zombie;
    }

    public int getIntentosBusqueda() {
        return intentosBusqueda;
    }

    public int getNumHabitacion() {
        return numHabitacion;
    }

    public int getMaxHabitaciones() {
        return maxHabitaciones;
    }
}
