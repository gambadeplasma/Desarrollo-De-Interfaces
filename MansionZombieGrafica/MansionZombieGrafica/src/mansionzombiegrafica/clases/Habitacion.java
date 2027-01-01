package mansionzombiegrafica.clases;

import java.util.Random;

public class Habitacion {

    public enum ResultadoBusqueda {
        RUIDO_NADA,
        RUIDO_UN_ZOMBIE,
        RUIDO_DOS_ZOMBIES,
        BOTIQUIN,
        BOTIQUIN_DUPLICADO,
        PROTECCION,
        ARMA,
        SIN_INTENTOS
    }

    private final Random random = new Random();
    private final Dificultad dificultad;
    private int maxHabitaciones = 0;
    private int numHabitacion;
    private int intentosBusqueda;
    private int numZombies;
    private Zombie zombie;
    private final Superviviente superviviente;
    private boolean cargada;


    public Habitacion(Dificultad dificultad) {
        this.dificultad = dificultad;

        switch (dificultad) {
            case FACIL -> maxHabitaciones = 5;
            case MEDIO -> maxHabitaciones = 7;
            case DIFICIL -> maxHabitaciones = 10;
            default -> throw new IllegalArgumentException("Dificultad desconocida: " + dificultad);
        }
        
        this.numHabitacion = 1;
        this.intentosBusqueda = 3;
        this.numZombies = 1;
        this.zombie = new Zombie(numHabitacion);
        this.superviviente = new Superviviente();        
        
    }

    public Habitacion(Dificultad dificultad, int numHabitacion, int intentosBusqueda,
                      int numZombies, int ptsVida, int armas, boolean botiquin, int protecciones) {
        this(dificultad);
        this.cargada = true;
        this.numHabitacion = numHabitacion;
        this.intentosBusqueda = intentosBusqueda;
        this.numZombies = numZombies;
        this.zombie = new Zombie(numHabitacion);
        this.superviviente.setPtsVida(ptsVida);
        this.superviviente.setArmas(armas);
        this.superviviente.setBotiquin(botiquin);
        this.superviviente.setProtecciones(protecciones);
    }

    private Zombie nuevoZombie() {
        numZombies++;
        if (zombie == null || zombie.getPtsVida() <= 0) {
            zombie = new Zombie(numHabitacion);
        }
        return zombie;
    }

    public ResultadoBusqueda buscar() {
        if (intentosBusqueda <= 0) {
            return ResultadoBusqueda.SIN_INTENTOS;
        }
        intentosBusqueda--;
        return resultadoBusqueda(random.nextInt(100) + 1);
    }

    public ResultadoBusqueda resultadoBusqueda(int result) {

        if (result <= 75) {
            int ruido = hacerRuido();

            if(ruido <= 40) {
                return ResultadoBusqueda.RUIDO_NADA;
            } else if(ruido <= 80) {
                nuevoZombie();
                return ResultadoBusqueda.RUIDO_UN_ZOMBIE;
            } else {
                nuevoZombie();
                nuevoZombie();
                return ResultadoBusqueda.RUIDO_DOS_ZOMBIES;
            }

        } else if (result <= 90) {

            if (superviviente.tieneBotiquin()) {
                return ResultadoBusqueda.BOTIQUIN_DUPLICADO;
            } else {
                superviviente.setBotiquin(true);
                return ResultadoBusqueda.BOTIQUIN;
            }

        } else if (result <= 95) {

            superviviente.sumaProteccion();
            return ResultadoBusqueda.PROTECCION;

        } else {

            superviviente.sumaArma();
            return ResultadoBusqueda.ARMA;
        }

    }

    public int hacerRuido() {
        return random.nextInt(100) + 1;
    }

    public String turnoCombate(int numTurno) {

        StringBuilder texto = new StringBuilder();
        texto.append(">> TURNO ").append(numTurno).append(" <<\n");

        int ataqueSuperviviente = superviviente.atacar();
        zombie.setPtsVida(Math.max(zombie.getPtsVida() - ataqueSuperviviente, 0));
        texto.append("> El superviviente ataca con valor ").append(ataqueSuperviviente).append(".\n");

        if (zombie.getPtsVida() > 0) {

            int ataqueZombie = Math.max(zombie.atacar() - superviviente.getProtecciones(), 0);
            superviviente.setPtsVida(Math.max(superviviente.getPtsVida() - ataqueZombie, 0));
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
            this.zombie = new Zombie(numHabitacion);
        }
    }

    public void avanzarHabitacion() {

        numHabitacion++;
        intentosBusqueda = 3;
        numZombies++;
        zombie = new Zombie(numHabitacion);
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

    public Dificultad getDificultad() {
        return dificultad;
    }

    public boolean isCargada() {
        return cargada;
    }

    public boolean estaEnCurso() {
        boolean noTerminada = numHabitacion < maxHabitaciones || numZombies > 0;
        boolean combateValido = numZombies == 0 || (zombie != null && zombie.getPtsVida() > 0);
        return superviviente.getPtsVida() > 0 && noTerminada && combateValido;
    }
}
