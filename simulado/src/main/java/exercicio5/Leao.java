package exercicio5; 


public class Leao extends Animal{
    
    
    public Leao(String n,int i){
        
        super(n,i,Habitat.TERRESTRE);
    
    } 
    
    public void emitirSom(){
        
        System.out.println("ROAR");
    
    }
}