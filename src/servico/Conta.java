package servico; 

import excecoes.ControleGastosException; 
import java.math.BigDecimal;             
import java.time.LocalDate;             
import java.util.List;                   
import modelo.Categoria;                 
import modelo.Titular;                   
import modelo.Transacao;                 
import repositorio.Repositorio;          
import util.FormatadorMoeda;             

public class Conta { 
    private Titular titular;                    
    private BigDecimal saldo;                   
    private Repositorio<Transacao> repositorio; 

    public Conta(Titular titular) { 
        this.titular = titular; 
        this.saldo = BigDecimal.ZERO; 
        this.repositorio = new Repositorio<>(); 
    }

    public void inserirTransacao(Transacao transacao) { 
        ValidadorTransacao.validar(transacao, saldo); 
        repositorio.adicionar(transacao); 
        saldo = saldo.add(transacao.efeitoNoSaldo()); 
    }

    public void atualizarTransacao(int id, Transacao novaTransacao) { 
        Transacao antiga = buscarOuFalhar(id); 
        ValidadorTransacao.validarAtualizacao(antiga, novaTransacao, saldo); 
        saldo = saldo.subtract(antiga.efeitoNoSaldo()).add(novaTransacao.efeitoNoSaldo()); 
        antiga.setNome(novaTransacao.getNome()); 
        antiga.setDescricao(novaTransacao.getDescricao()); 
        antiga.setValor(novaTransacao.getValor()); 
        antiga.setData(novaTransacao.getData()); 
        antiga.setCategoria(novaTransacao.getCategoria()); 
    }

    public void removerTransacao(int id) { 
        Transacao transacao = buscarOuFalhar(id); 
        ValidadorTransacao.validarRemocao(transacao, saldo); 
        repositorio.remover(id); 
        saldo = saldo.subtract(transacao.efeitoNoSaldo()); 
    }

    public BigDecimal consultarSaldo() { 
        return saldo; 
    }

    public void extrato() { 
        imprimir("EXTRATO COMPLETO", repositorio.listarTodos()); 
    }

    public void extrato(Categoria categoria) { 
        List<Transacao> filtradas = repositorio.listarTodos().stream() 
                .filter(t -> t.getCategoria() == categoria) 
                .toList(); 
        imprimir("EXTRATO - " + categoria, filtradas); 
    }

    public void extrato(LocalDate inicio, LocalDate fim) { 
        if (inicio == null || fim == null || inicio.isAfter(fim)) { 
            throw new ControleGastosException("Período inválido."); 
        }
        List<Transacao> filtradas = repositorio.listarTodos().stream() 
                .filter(t -> !t.getData().isBefore(inicio) && !t.getData().isAfter(fim)) 
                .toList(); 
        imprimir("EXTRATO - " + inicio + " a " + fim, filtradas); 
    }

    private Transacao buscarOuFalhar(int id) { 
        Transacao transacao = repositorio.buscarPorId(id); 
        if (transacao == null) { 
            throw new ControleGastosException("Transação " + id + " não encontrada."); 
        }
        return transacao; 
    }

    private void imprimir(String titulo, List<Transacao> lista) { 
        System.out.println("=== " + titulo + " (" + titular.getNome() + ") ==="); 
        if (lista.isEmpty()) { 
            System.out.println("Nenhuma transação encontrada."); 
        }
        for (Transacao t : lista) {
            System.out.println(t.formatarLinha()); 
        }
        System.out.println("Saldo atual: " + FormatadorMoeda.formatar(saldo)); 
        System.out.println(); 
    }
}
