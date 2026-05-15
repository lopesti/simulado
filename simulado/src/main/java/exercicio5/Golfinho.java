package exercicio5; 

public class Golfinho extends Animal{
    
    
    public Golfinho(String n,int i){
        
        super(n,i,Habitat.AQUATICO);
    
    } 
    
    public void emitirSom(){
        
        
        System.out.println("Som de golfinho");
    
    }

}