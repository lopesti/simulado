package exercicio4; 

public class Main{
    
    public static void main(String[]a){
        
        Notificacao[] n={new Email("a@a.com","Email enviado"),new SMS("1199","SMS enviado")}; 
        for(Notificacao x:n){
            
            x.preparar();x.enviar();
        }
    }
}