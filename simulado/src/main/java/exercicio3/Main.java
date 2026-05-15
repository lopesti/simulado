package exercicio3; 

public class Main{
    
    public static void main(String[]a){
        
        
        Usuario u=new Usuario("admin","123",NivelAcesso.ADMIN);
        System.out.println(u.autenticar("123"));
        System.out.println(u.getNivel());
    }
}