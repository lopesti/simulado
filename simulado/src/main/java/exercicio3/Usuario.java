package exercicio3; 

public class Usuario{
    
    private String login,senha;
    
    private NivelAcesso nivel;
    private boolean ativo=true; 
    
    public Usuario(String l,String s,NivelAcesso n){
        
        
        login=l;senha=s;nivel=n;
    
    } 
    
    public boolean autenticar(String s){
        
        return senha.equals(s)&&ativo;
    } 
    
    public void desativar(){
        
        ativo=false;
    
    } 
    
    public NivelAcesso getNivel(){
        
        return nivel;
    
    } 
    public String getLogin(){
        return login;
    
    }
}