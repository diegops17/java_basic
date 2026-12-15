import java.util.ArrayList;

public class VariaveisCondicionaisLoops {
    public static void main(String[] args){
    
        System.out.println("Hello World, Java!");

        
        //DECLARAÇÃO DE VARIAVEÍS
        String nome = "João";
        
        int idade = 50; //Ocupa 32bits na memória
        byte b = -128;
        short s = 32767;
        long l = 1000000000L; //Ocupa 64bits na

        float altura = 1.77f;
        double peso = 78.9;

        char sexo = 'M';

        boolean bool = true;

        //CONDICIONAIS
        if(bool) {
            System.out.println("Verdade");
        }else {
            System.out.println("Falso");
        }


        if(idade > 18) {
            System.out.println("Maior");
        }else if (idade <= 16) {
            System.out.println("Menor e pode votar");
        }else{
            System.err.println("Guri");
        }


        //VETORES OU ARRAYS
        int[] notas = {7, 10, 4, 6, 3, 1, 0};
        System.out.println(notas[0]);
        System.out.println(notas.length);

        int[] notas2 = new int[4];
        notas2[0] = 7;


        //ARRAY LIST
        ArrayList<String> agenda = new ArrayList<>();
        agenda.add("Maria");
        agenda.add("Julio");

        System.err.println(agenda.get(0));

        //agenda.remove(1);
        //agenda.remove("Maria");


        //LOOPS
        for(int i=0; i<10; i++){
            System.out.println(i);
        }

        for(int j=0; j < agenda.size(); j++){
            System.out.println(agenda.get(j));
        }

        for(String contato: agenda){
            System.err.println(contato);
        }


        int cont = 0;
        while(cont < 10){
            System.out.println("Estou no While.");
            cont++;
        }

        int cont2 = 0;
        do{
            System.out.println("Tou no Do While");
            cont2++;
        }while(cont2 < 10);



        //CASTING - CONVERSÃO DO VALOR DE UM TIPO DE DADO PARA OUTRO
        double result = 0.0;
        int resultInt = (int) result;
        System.out.println(resultInt);


        String idade2 = "32";
        int idade2Convert = Integer.parseInt(idade2);
        System.out.println(idade2Convert);

        String idadeDeVoltaString = String.valueOf(idade2Convert);
        System.out.println(idadeDeVoltaString);
    
    }
}
