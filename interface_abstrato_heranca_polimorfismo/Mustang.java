public class Mustang extends Automovel implements Carro{

    public Mustang(String modelo) {
      super(modelo);
   }

    @Override
    public void acelerar() {
      System.out.println("Acelerando a 210 Km/h");
    }

    @Override
    public void frear() {
      System.out.println("Frear no " + this.modelo +"? Não usamos isso!");
    }

    @Override
    public void parar() {
        
    }

    public void abastecer(){
      System.out.println(this.modelo + " na reserva, tava de pé em baixo! ");
    }

}
