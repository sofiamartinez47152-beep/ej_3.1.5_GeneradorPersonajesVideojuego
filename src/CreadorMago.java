public class CreadorMago extends CreadorPersonaje {
    @Override
    public Personaje crearPersonaje(){
        return new Mago(); //Fábrica especializada en crear un Mago
    }
}