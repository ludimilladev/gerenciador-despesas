import java.math.BigDecimal;

enum Operacao {
    ENTRADA,
    SAIDA

}

public class Movimentacao {

    // atributos

    private String descricao;
    private BigDecimal valor;
    Operacao operacao;

    // construtor
    Movimentacao(String descricao, BigDecimal valor, Operacao operacao) {
        this.descricao = descricao;
        this.valor = valor;
        this.operacao = operacao;
    }

    //metodos
    public BigDecimal getValor() {
        return this.valor;
    }

    public String getDescricao() {
        return this.descricao;

    }

}
