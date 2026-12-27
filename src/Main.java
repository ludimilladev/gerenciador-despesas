import java.util.Scanner;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Main{
	
	public static void main(String[] args){
		
		Scanner sc = new Scanner(System.in);
		Servico servico = new Servico();
		rodaPrograma(sc, servico);
		sc.close();
		
		}
		
		private static void rodaPrograma(Scanner sc, Servico servico){
			int opcao = -1;
				do{
					
					try{
							menu();
							System.out.print("Escolha uma opção: ");
							opcao = sc.nextInt();
							sc.nextLine();
							imprimeOpcao(opcao, sc,servico);
							System.out.printf("%n%n");
						
						}
						catch(InputMismatchException e){
							//System.out.println();
							System.out.printf("%nA opção deve ser um numero entre 1-5 ou 0 para sair%n");
							sc.nextLine();
							//System.out.println();
						}
					
				}while(opcao != 0);
			
			
			
				
		}
		
		
		
		private static void menu(){
			
			System.out.println("=== GERENCIADOR DE DESPESAS ===");
			System.out.println();
			System.out.println("1 - Registrar receita");
			System.out.println("2 - Registrar despesa");
			System.out.println("3 - Listar movimentações");
			System.out.println("4 - Consultar saldo");
			System.out.println("5 - Resumo financeiro");
			System.out.println("0 - Sair");
			System.out.println();
			
			
			
		}
		
		private static void imprimeOpcao(int opcao, Scanner sc, Servico servico){
			
			
			switch(opcao){
				
				case 1 -> {System.out.printf(" - Registrar receita%n");
							registraReceita(sc, servico);
							//imprimeReceitas(receitas);
						}
				case 2 -> {System.out.printf(" - Registrar despesa%n");
							registraDespesas(sc,servico);
						}
				case 3 -> {System.out.printf(" - Listar movimentações%n");
						
							listaMovimentacoes(servico);
					
						}
				
				case 4 -> {System.out.printf(" - Consultar saldo%n");
							servico.calculaSaldo(servico.getMovimentacoes());
						}
				case 5 -> {System.out.printf(" - Resumo financeiro%n");
							resumoFinanceiro(servico);
						}
				case 0 -> System.out.printf(" - Sair%n");
				default -> System.out.printf(" - Opção inválida%n");
				
				}
			
			}
			
			
		private static BigDecimal validaValorMovimentacao(Scanner sc){
		
			while(true){
				System.out.printf("valor: ");
				String valor = sc.nextLine();
				valor.replace(",",".");
				
				try{
					BigDecimal val = new BigDecimal(valor);
					if(val.compareTo(BigDecimal.ZERO) <= 0){
						
						System.out.println("O valor precisa ser maior que zero");
					}
					else{
						return val;
						}
					
				}
				catch(NumberFormatException e){
						System.out.println("digite um valor válido");
				}
				
			}
				
		}
		
		private static String validaDescriacao(Scanner sc, Servico servico){
				
					while(true){
						System.out.printf("descrição: ");
						String descricao = sc.nextLine();
						
						if(servico.validarDescricaoMovimentacao(descricao) == true){return descricao;}
						
						
					}
		}
							
	
		private static void registraReceita(Scanner sc, Servico servico){
			
			String descricao = validaDescriacao(sc,servico);
			BigDecimal valor = validaValorMovimentacao(sc);
			String sValor = String.valueOf(valor);
			Movimentacao entrada = new Movimentacao(descricao, new BigDecimal(sValor), Operacao.ENTRADA);
			servico.setMovimentacoes(entrada);
			
		}
			
		
		private static void registraDespesas(Scanner sc,Servico servico){
			System.out.printf("despesa: ");
			String despesa = sc.nextLine();
			BigDecimal valor = validaValorMovimentacao(sc);
			String sValor = String.valueOf(valor);
			Movimentacao saida = new Movimentacao(despesa, new BigDecimal(sValor), Operacao.SAIDA);
			servico.setMovimentacoes(saida);

		}
		
		private static void listaMovimentacoes(Servico servico){
			
			
				boolean encontrouReceita = false;
				boolean encontrouDespesa = false;
				
				for(Movimentacao m : servico.getMovimentacoes()){
						if(m.operacao == Operacao.ENTRADA){encontrouReceita = true;}
						if(m.operacao == Operacao.SAIDA){encontrouDespesa = true;}
					
				}
				
				if(encontrouReceita == false){System.out.println("Não há entradas cadastradas");}
				else{
					System.out.println();
					System.out.println("=== ENTRADAS ===");
					for(Movimentacao m : servico.getMovimentacoes()){
						System.out.printf("descrição: %s  |  valor: %.2f%n",m.getDescricao(), m.getValor());
					}
				}
				
				if(encontrouDespesa == false){System.out.println("Não há saídas cadastradas");}
				else{
					System.out.println();
					System.out.println("=== SAÍDAS ===");
					for(Movimentacao m : servico.getMovimentacoes()){
						System.out.printf("descrição: %s  |  valor: %.2f%n",m.getDescricao(), m.getValor());
					}
				}
				
				
				
			
		}
		
		private static void resumoFinanceiro(Servico servico){
			
				BigDecimal entradas = BigDecimal.ZERO;
				BigDecimal saidas = BigDecimal.ZERO;
				
				for(Movimentacao m : servico.getMovimentacoes()){
					if(m.operacao == Operacao.ENTRADA){entradas = entradas.add(m.getValor());}
					else if(m.operacao == Operacao.SAIDA){saidas = saidas.add(m.getValor());}
					
				}
				
				System.out.println();
				System.out.printf("Entradas: %.2f%n", entradas);
				System.out.printf("Saídas: %.2f%n", saidas);
			
		}
		
		
		
		
}
