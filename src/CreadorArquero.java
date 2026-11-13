public class CreadorArquero extends CreadorPersonaje {
    @Override
    public Personaje crearPersonaje(){
        return new Arquero(); //Fábrica especializada en crear un Arquero
    }
}