public class Golf extends Automovel implements Carro{
    public String cor;
    
    public Golf(String modelo, String cor) {
        super(modelo);
        this.cor = cor;
    }

    @Override
    public void acelerar() {
        System.out.println("Acelerando a 120Km/h");
    }

    @Override
    public void frear() {
        
    }

    @Override
    public void parar() {
      System.out.println(this.modelo + " tá com o vidro fumê 100% me quebrei");
    }
}
