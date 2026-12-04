public class Robot {
    String nombre;
    Integer energia;
    Integer ataque;
    Integer reparaciones;

    public Robot(String nombre, Integer energia, Integer ataque) {
        this.nombre = nombre;
        this.energia = energia;
        this.ataque = ataque;
        this.reparaciones = 2;
    }

    public void atacar(Robot otro) {
        otro.energia = otro.energia - this.ataque;
        System.out.println(nombre + " atacó a " + otro.nombre + ", le hizo " + ataque
                + " de daño y lo dejó con " + otro.energia + " de energía");
    }

    public void reparar() {
        if (reparaciones > 0) {
            energia = energia + 20;
            reparaciones = reparaciones - 1;
            System.out.println(nombre + " se reparó: +20 de energía. Ahora tiene " + energia
                    + " (le quedan " + reparaciones + " reparaciones)");
        } else {
            System.out.println(nombre + " ya no tiene reparaciones disponibles");
        }
    }
public void mostrarEstado() {
        System.out.println(nombre + " | Energía: " + energia + " | Ataque: " + ataque
                + " | Reparaciones: " + reparaciones);
    }

    public boolean estaActivo() {
        return energia > 0;
    }
}