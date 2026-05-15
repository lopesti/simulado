package exercicio1;


public class Computador extends Equipamento{
    
    
    private String processador; 
    
    public Computador(String n,String m,String p){
        super(n,m);processador=p;} 
    
    @Override 
    
    public void exibirDados(){
        
        super.exibirDados();
        
        System.out.println(processador);
    }
}