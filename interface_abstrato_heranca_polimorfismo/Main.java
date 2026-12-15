public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Golf("GOLF", "Prata");
        Mustang carro2 = new Mustang("Mustang");

        carro1.acelerar();
        carro1.parar();

        carro2.acelerar();
        carro2.frear();
        carro2.abastecer();
    }
}
