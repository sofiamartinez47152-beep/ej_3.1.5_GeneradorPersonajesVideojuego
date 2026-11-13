public class CreadorGuerrero extends CreadorPersonaje {
    @Override
    public Personaje crearPersonaje(){
        return new Guerrero(); //Fábrica especializada en crear un Guerrero
    }
}