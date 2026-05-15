package exercicio5; 


public class Main{
    
    public static void main(String[]a){
        
        Animal[] x={new Leao("Simba",5),new Golfinho("Flip",2),new Arara("Azul",1) };
        
        
        for(Animal i:x){i.exibirInfo();
        
        i.emitirSom();
        }
    }
}