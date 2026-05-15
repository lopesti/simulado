package exercicio2; 

public class Main{
    
    public static void main(String[]a){
        
        
        PagamentoCartao p=new PagamentoCartao(150,"1234567890123456");
        p.exibirStatus();
        p.processarPagamento();
        p.exibirStatus();}}