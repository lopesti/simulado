package exercicio2; 


public class PagamentoCartao extends Pagamento{
    
    String numero; 
    public PagamentoCartao(double v,String n){
        
        super(v);numero=n;
    } 
    
    public void processarPagamento(){
        
        status=StatusPagamento.CONCLUIDO;
    }
}