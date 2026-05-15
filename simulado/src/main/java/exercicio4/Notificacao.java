package exercicio4; 


public abstract class Notificacao{
    
    
    protected String destinatario,mensagem;protected TipoNotificacao tipo; 
    
    
    
    public Notificacao(String d,String m,TipoNotificacao t){
        
        
        
        destinatario=d;mensagem=m;tipo=t;
    } 
    
    public void preparar(){
        
        
        System.out.println("Preparando");
    } 
    
    public abstract void enviar();

}