public class Arquero implements Personaje {
    private int vida;
    private int ataque;
    private int defensa;
    private String arma;
    public Arquero() {
        //Asignación automática para el Arquero
        this.vida = 75;
        this.ataque = 85;
        this.defensa = 60;
        this.arma = "Arco Largo";
    }
    @Override
    public void mostrarEstado() {
        System.out.println("Arquero -> Vida: " +vida+ " | Ataque: " +ataque+ " | Defensa: " +defensa+ " | Arma: " +arma);
    }
}