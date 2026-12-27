import java.util.ArrayList;
import java.math.BigDecimal;
public class Servico {

    //atributo

    private ArrayList<Movimentacao> movimentacoes;

    // construtor

    public Servico() {
        this.movimentacoes = new ArrayList<>();
    }

    // metodos

    public ArrayList<Movimentacao> getMovimentacoes() {
        return movimentacoes;

    }

    private void adicionarMovimentacoes(Movimentacao movimentacao) {
        movimentacoes.add(movimentacao);
    }

    public void registrarEntrada(String descricao, BigDecimal valor) {
        validarDescricaoMovimentacao(descricao);
        validarValorMovimentacao(valor);
        Movimentacao entrada = new Movimentacao(descricao, valor, Operacao.ENTRADA);
        adicionarMovimentacoes(entrada);
    }
    public void registrarSaida(String descricao, BigDecimal valor) {
        validarDescricaoMovimentacao(descricao);
        validarValorMovimentacao(valor);
        Movimentacao saida = new Movimentacao(descricao,valor, Operacao.SAIDA);
        adicionarMovimentacoes(saida);
    }

    public BigDecimal calcularEntradas() {
        BigDecimal entradas = BigDecimal.ZERO;
        for(Movimentacao m : movimentacoes) {

            if(m.operacao == Operacao.ENTRADA) {
                entradas = entradas.add(m.getValor());
            }

        }
        return entradas;
    }

    public BigDecimal calcularSaidas() {
        BigDecimal saidas = BigDecimal.ZERO;
        for(Movimentacao m : movimentacoes) {

            if(m.operacao == Operacao.SAIDA) {
                saidas = saidas.add(m.getValor());
            }

        }
        return saidas;
    }


    public BigDecimal calcularSaldo() {

        BigDecimal entradas = calcularEntradas();
        BigDecimal saidas = calcularSaidas();
        BigDecimal saldo;

        saldo = entradas.subtract(saidas);
        return saldo;


    }

    public static void validarDescricaoMovimentacao(String descricao) {

        if(descricao.isBlank()) {

            throw new IllegalArgumentException("A descrição não pode ser vazia");
        }


    }

    public static void validarValorMovimentacao(BigDecimal valor) {

        if(valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero");
        }
    }

}
