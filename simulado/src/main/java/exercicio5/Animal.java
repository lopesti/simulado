package exercicio5; 

public abstract class Animal{
    
    
    private String nome;
    private int idade;
    private Habitat habitat; 
    
    
    public Animal(String n,int i,Habitat h){
        
        nome=n;idade=i;habitat=h;
    } 
    
    public abstract void emitirSom();
    
    public void exibirInfo(){
        
        System.out.println(nome+" "+idade+" "+habitat);
    
    }
}