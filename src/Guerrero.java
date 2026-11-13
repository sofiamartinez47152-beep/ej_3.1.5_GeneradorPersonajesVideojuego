public class Guerrero implements Personaje {
    private int vida;
    private int ataque;
    private int defensa;
    private String arma;
    public Guerrero() {
        //Asignación automática de atributos y arma inicial del Guerrero
        this.vida = 100;
        this.ataque = 80;
        this.defensa = 90;
        this.arma = "Espada de Acero";
    }
    @Override
    public void mostrarEstado(){
        System.out.println("Guerrero -> Vida: " +vida+ " | Ataque: " +ataque+ " | Defensa: " +defensa+ " | Arma: " +arma);
    }
}