public abstract class Automovel {
    protected String modelo;
    
    public Automovel(String modelo){
        this.modelo = modelo;
    }
    
    public void abastecer(){
        System.out.println("Na reserva, abasteça");
    }
}
