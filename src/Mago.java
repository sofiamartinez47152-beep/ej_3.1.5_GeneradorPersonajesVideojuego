public class Mago implements Personaje {
    private int vida;
    private int ataque;
    private int defensa;
    private String arma;
    public Mago() {
        //Asignación automática para el Mago
        this.vida = 60;
        this.ataque = 100;
        this.defensa = 40;
        this.arma = "Bastón Mágico";
    }
    @Override
    public void mostrarEstado(){
        System.out.println("Mago -> Vida: " +vida+ " | Ataque: " +ataque+ " | Defensa: " +defensa+ " | Arma: " +arma);
    }
}