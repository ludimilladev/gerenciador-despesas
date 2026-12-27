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
		
		private void adicionaMovimentacoes(Movimentacao movimentacao){
				movimentacoes.add(movimentacao);
		}
		
		public void registrarEntrada(String descricao, BigDecimal valor){
				validarDescricaoMovimentacao(descricao);
				validaValorMovimentacao(valor);
				String val = String.valueOf(valor);
				Movimentacao entrada = new Movimentacao(descricao, new BigDecimal(val), Operacao.ENTRADA);
				adicionaMovimentacoes(entrada);
		}
		public void registrarSaida(String descricao, BigDecimal valor){
				validarDescricaoMovimentacao(descricao);
				validaValorMovimentacao(valor);
				String val = String.valueOf(valor);
				Movimentacao saida = new Movimentacao(descricao, new BigDecimal(val), Operacao.SAIDA);
				adicionaMovimentacoes(saida);
		}
		
		public void calcularSaldo(){
			
			
			BigDecimal entradas = BigDecimal.ZERO;
			BigDecimal saidas = BigDecimal.ZERO;
			BigDecimal saldo;
			
			for(Movimentacao m : movimentacoes){
				
				if(m.operacao == Operacao.ENTRADA){
						entradas = entradas.add(m.getValor());
				}
				
				else if(m.operacao == Operacao.SAIDA){
						saidas = saidas.add(m.getValor());
				}
					
			}
			
			saldo = entradas.subtract(saidas);
			System.out.printf("SALDO: %.2f",saldo);
			
			
		}
		
		public static void validarDescricaoMovimentacao(String descricao){
			
						if(descricao.isBlank()){
								
								throw new IllegalArgumentException("A descrição não pode ser vazia");
						}
						
			
		}
		
		public static void validaValorMovimentacao(BigDecimal valor){
				
				if(valor.compareTo(BigDecimal.ZERO) <= 0){
						throw new IllegalArgumentException("O valor deve ser maior que zero");
					}
		}
	
}
