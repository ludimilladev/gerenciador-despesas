import java.util.ArrayList;
import java.math.BigDecimal;
public class Servico{
		
		//atributo
		
		private ArrayList<Movimentacao> movimentacoes;
		
		// construtor
		
		public Servico(){
			this.movimentacoes = new ArrayList<>();
		}
		
		// metodos
		
		public ArrayList<Movimentacao> getMovimentacoes(){
				return movimentacoes;
			
		}
		
		public void setMovimentacoes(Movimentacao movimentacao){
				movimentacoes.add(movimentacao);
		}
		
		public void calculaSaldo(ArrayList<Movimentacao> movimentacoes){
			
			
			BigDecimal entradas = BigDecimal.ZERO;
			BigDecimal saidas = BigDecimal.ZERO;
			BigDecimal saldo;
			
			for(Movimentacao op : movimentacoes){
				
				if(op.operacao == Operacao.ENTRADA){
						entradas = entradas.add(op.getValor());
				}
				
				else if(op.operacao == Operacao.SAIDA){
						saidas = saidas.add(op.getValor());
				}
					
			}
			
			saldo = entradas.subtract(saidas);
			System.out.printf("SALDO: %.2f",saldo);
			
			
		}
		
		public boolean validarDescricaoMovimentacao(String descricao){
			
						if(!descricao.isBlank()){
								
								return true;
						}
						else{System.out.println("A descrição não pode ser vazia"); return false;}
			
		}
	
}
