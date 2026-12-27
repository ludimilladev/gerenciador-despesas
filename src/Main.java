import java.util.Scanner;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Servico servico = new Servico();
        rodarPrograma(sc, servico);
        sc.close();

    }

    private static void rodarPrograma(Scanner sc, Servico servico) {
        int opcao = -1;
        do {

            try {
                menu();
                System.out.print("Escolha uma opção: ");
                opcao = sc.nextInt();
                sc.nextLine();
                imprimirOpcao(opcao, sc,servico);
                System.out.printf("%n%n");

            } catch(InputMismatchException e) {
                //System.out.println();
                System.out.printf("%nA opção deve ser um numero entre 1-5 ou 0 para sair%n");
                sc.nextLine();
                //System.out.println();
            }

        } while(opcao != 0);




    }



    private static void menu() {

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

    private static void imprimirOpcao(int opcao, Scanner sc, Servico servico) {


        switch(opcao) {

        case 1 -> {System.out.printf(" - Registrar receita%n");
                           registrarReceita(sc, servico);

                          }
            case 2 -> {System.out.printf(" - Registrar despesa%n");
                               registrarDespesa(sc, servico);
                              }
                case 3 -> {System.out.printf(" - Listar movimentações%n");

                                   listarMovimentacoes(servico);

                                  }

                    case 4 -> {System.out.printf(" - Consultar saldo%n");
                                       consultarSaldo(servico);
                                      }
                        case 5 -> {System.out.printf(" - Resumo financeiro%n");
                                           resumirFinancas(servico);
                                          }
                            case 0 -> System.out.printf(" - Sair%n");
            default -> System.out.printf(" - Opção inválida%n");

        }

    }


    private static BigDecimal validarValor(Scanner sc, Servico servico) {

        while(true) {
            System.out.printf("valor: ");
            String valor = sc.nextLine();
            valor = valor.replace(",",".");

            try {
                BigDecimal val = new BigDecimal(valor);
                servico.validarValorMovimentacao(val);

                return val;


            } catch(NumberFormatException e) {
                System.out.println("digite um valor válido");
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        }

    }

    private static String validarDescricao(Scanner sc, Servico servico) {

        while(true) {
            System.out.printf("descrição: ");
            String descricao = sc.nextLine();

            try {
                servico.validarDescricaoMovimentacao(descricao);
                return descricao;
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }


        }
    }


    private static void registrarReceita(Scanner sc, Servico servico) {

        String descricao = validarDescricao(sc,servico);
        BigDecimal valor = validarValor(sc, servico);
        servico.registrarEntrada(descricao,valor);


    }

    private static void registrarDespesa(Scanner sc,Servico servico) {

        String despesa = validarDescricao(sc, servico);
        BigDecimal valor = validarValor(sc, servico);
        servico.registrarSaida(despesa,valor);

    }

    private static void consultarSaldo(Servico servico) {
        BigDecimal saldo = servico.calcularSaldo();
        System.out.printf("SALDO: %.2f%n",saldo);
    }
    
    private static void listarEntradas(Servico servico){
			BigDecimal entradas = servico.calcularEntradas();
			System.out.printf("ENTRADAS: %.2f%n", entradas);
	}
	private static void listarSaidas(Servico servico){
			BigDecimal saidas = servico.calcularSaidas();
			System.out.printf("ENTRADAS: %.2f%n", saidas);
	}

    private static void listarMovimentacoes(Servico servico) {


        boolean encontrouReceita = false;
        boolean encontrouDespesa = false;

        for(Movimentacao m : servico.getMovimentacoes()) {
            if(m.operacao == Operacao.ENTRADA) {
                encontrouReceita = true;
            } else if(m.operacao == Operacao.SAIDA) {
                encontrouDespesa = true;
            }

        }

        if(encontrouReceita == false) {
            System.out.println("Não há entradas cadastradas");
        } else {
            System.out.println();
            System.out.println("=== ENTRADAS ===");
            for(Movimentacao m : servico.getMovimentacoes()) {
                if(m.operacao == Operacao.ENTRADA) {
                    System.out.printf("descrição: %s  |  valor: %.2f%n",m.getDescricao(), m.getValor());
                }

            }
        }

        if(encontrouDespesa == false) {
            System.out.println("Não há saídas cadastradas");
        } else {
            System.out.println();
            System.out.println("=== SAÍDAS ===");
            for(Movimentacao m : servico.getMovimentacoes()) {
                if(m.operacao == Operacao.SAIDA) {
                    System.out.printf("descrição: %s  |  valor: %.2f%n",m.getDescricao(), m.getValor());
                }

            }
        }




    }

    private static void resumirFinancas(Servico servico) {

        BigDecimal entradas = servico.calcularEntradas();
        BigDecimal saidas = servico.calcularSaidas();
        System.out.println();
        System.out.printf("Entradas: %.2f%n", entradas);
        System.out.printf("Saídas: %.2f%n", saidas);

    }




}
