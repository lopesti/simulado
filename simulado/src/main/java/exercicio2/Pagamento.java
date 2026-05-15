package exercicio2; 


public abstract class 
        
        Pagamento{protected double valor; 
        
        protected StatusPagamento status; 
        
        public Pagamento(double v){
            valor=v;status=StatusPagamento.PENDENTE;
        } 
        
        public abstract void processarPagamento(); 
        
        public void exibirStatus(){
            
            
            System.out.println(status);
        }
}