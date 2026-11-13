public abstract class CreadorPersonaje {
    public abstract Personaje crearPersonaje(); //Metodo fábrica: Las subclases deciden el tipo de personaje
    public void inicializarJuego(){
        Personaje p = crearPersonaje(); //Pide el objeto a la fábrica
        System.out.println("Instanciando personaje y equipando inventario...");
        p.mostrarEstado(); //Muestra el resultado con atributos reales
    }
}