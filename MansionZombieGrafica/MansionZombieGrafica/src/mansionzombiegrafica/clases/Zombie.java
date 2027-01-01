package mansionzombiegrafica.clases;

import java.util.Random;

public class Zombie extends Personaje{

    public Zombie() {
        this(1);
    }

    public Zombie(int numHabitacion) {
        Random rand = new Random();
        int incremento = 2 + numHabitacion - 1;
        this.vidaMax = rand.nextInt(2) + incremento;
        this.ptsVida = vidaMax;
        this.ptsAtaque = rand.nextInt(2) + incremento;
    }

    @Override
    public int atacar() {
        Random rand = new Random();
        return rand.nextInt(ptsAtaque) + 1;
    }
}
