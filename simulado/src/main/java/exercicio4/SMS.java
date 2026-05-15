package exercicio4; 



public class SMS extends Notificacao{
    
    public SMS(String d,String m){
        super(d,m,TipoNotificacao.SMS);
    } 
    public void enviar(){
        
        System.out.println(mensagem.substring(0,Math.min(160,mensagem.length())));
    
    }

}