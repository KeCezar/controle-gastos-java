package servico; 

import excecoes.CategoriaNaoDefinidaException; 
import excecoes.SaldoInsuficienteException;    
import excecoes.ValorInvalidoException;        
import java.math.BigDecimal;                   
import modelo.Transacao;                      

public class ValidadorTransacao { 
    public static void validar(Transacao transacao, BigDecimal saldoAtual) { 
        validarCategoria(transacao); 
        BigDecimal novoSaldo = saldoAtual.add(transacao.efeitoNoSaldo()); 
        verificarSaldo(novoSaldo); 
    }

    public static void validarAtualizacao(Transacao antiga, Transacao nova, BigDecimal saldoAtual) { 
        if (antiga.getTipo() != nova.getTipo()) { 
            throw new ValorInvalidoException("Não é possível alterar o tipo da transação (receita/despesa)."); 
        }
        validarCategoria(nova); 
        BigDecimal novoSaldo = saldoAtual.subtract(antiga.efeitoNoSaldo()).add(nova.efeitoNoSaldo()); 
        verificarSaldo(novoSaldo); 
    }

    public static void validarRemocao(Transacao transacao, BigDecimal saldoAtual) { 
        BigDecimal novoSaldo = saldoAtual.subtract(transacao.efeitoNoSaldo()); 
        verificarSaldo(novoSaldo); 
    }

    private static void validarCategoria(Transacao transacao) { 
        if (transacao.getCategoria().getTipoPermitido() != transacao.getTipo()) { 
            throw new CategoriaNaoDefinidaException("A categoria " + transacao.getCategoria() 
                    + " não é permitida para " + transacao.getTipo() + "."); 
        }
    }

    private static void verificarSaldo(BigDecimal novoSaldo) { 
        if (novoSaldo.signum() < 0) { 
            throw new SaldoInsuficienteException("Saldo insuficiente: a operação deixaria o saldo negativo."); 
        }
    }
}
