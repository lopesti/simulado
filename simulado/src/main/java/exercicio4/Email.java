package exercicio4; 


public class Email 
        
        extends Notificacao{public Email(String d,String m){
            
            
            super(d,m,TipoNotificacao.EMAIL);
        
        
        } 
        
        
        public void enviar(){
            
            System.out.println(mensagem);
        }

}