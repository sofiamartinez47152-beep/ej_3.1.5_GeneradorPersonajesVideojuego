public class Main {
    public static void main(String[] args){
        System.out.println("Creando Guerrero...");
        CreadorPersonaje fabricaG = new CreadorGuerrero();
        fabricaG.inicializarJuego();

        System.out.println("\nCreando Mago...");
        CreadorPersonaje fabricaM = new CreadorMago();
        fabricaM.inicializarJuego();

        System.out.println("\nCreando Arquero...");
        CreadorPersonaje fabricaA = new CreadorArquero();
        fabricaA.inicializarJuego();
    }
}