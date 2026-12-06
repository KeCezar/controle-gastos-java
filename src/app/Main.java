package app;

import excecoes.ControleGastosException;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import modelo.Categoria;
import modelo.Despesa;
import modelo.Receita;
import modelo.TipoTransacao;
import modelo.Transacao;
import modelo.Titular;
import servico.Conta;

public class Main {
    private static final NumberFormat FORMATO = NumberFormat.getNumberInstance(new Locale("pt", "BR"));

    public static void main(String[] args) {
        FORMATO.setMinimumFractionDigits(2);
        FORMATO.setMaximumFractionDigits(2);

        Titular titular = new Titular("Maria Souza", "123.456.789-09");
        Conta conta = new Conta(titular);
        LocalDate data = LocalDate.of(2026, 11, 20);
        List<Transacao> transacoes = new ArrayList<>();

        inserir(conta, transacoes, new Receita("Empresa Alfa Ltda.", "Salário", new BigDecimal("3500.00"), data, Categoria.SALARIOS));
        inserir(conta, transacoes, new Despesa("Companhia de Energia", "Conta de luz", new BigDecimal("180.50"), data, Categoria.LUZ));
        inserir(conta, transacoes, new Despesa("Supermercado Bom Preço", "Compras", new BigDecimal("650.00"), data, Categoria.ALIMENTACAO));
        inserir(conta, transacoes, new Receita("João Silva (cliente)", "Honorários", new BigDecimal("800.00"), data, Categoria.HONORARIOS));
        inserir(conta, transacoes, new Despesa("Operadora Conecta", "Plano de telefone", new BigDecimal("119.90"), data, Categoria.COMUNICACOES));

        imprimirExtrato(titular.getNome(), transacoes, conta.consultarSaldo());

        conta.atualizarTransacao(3, new Despesa("Supermercado Bom Preço", "Compras", new BigDecimal("700.00"), data, Categoria.ALIMENTACAO));
        conta.removerTransacao(4);
        transacoes.removeIf(t -> t.getId() == 4);

        executarExcecao("E1", () -> conta.inserirTransacao(new Despesa("Concessionária Veloz", "Transporte", new BigDecimal("5000.00"), data, Categoria.TRANSPORTE)));
        executarExcecao("E2", () -> conta.inserirTransacao(new Despesa("Padaria Pão Quente", "Compra", new BigDecimal("-50.00"), data, Categoria.ALIMENTACAO)));
        executarExcecao("E3", () -> conta.inserirTransacao(new Despesa("", "Compra", new BigDecimal("20.00"), data, Categoria.ALIMENTACAO)));
        executarExcecao("E4", () -> conta.inserirTransacao(new Despesa("Farmácia Vida", "Medicamentos", new BigDecimal("40.00"), data, null)));
        executarExcecao("E5", () -> conta.inserirTransacao(new Receita("Receita inválida", "Teste", new BigDecimal("100.00"), data, Categoria.LUZ)));
        executarExcecao("E6", () -> conta.removerTransacao(1));
        executarExcecao("E7", () -> conta.atualizarTransacao(2, new Despesa("Companhia de Energia", "Conta de luz", new BigDecimal("9000.00"), data, Categoria.LUZ)));

        imprimirExtrato(titular.getNome(), transacoes, conta.consultarSaldo());
    }

    private static void inserir(Conta conta, List<Transacao> transacoes, Transacao transacao) {
        conta.inserirTransacao(transacao);
        transacoes.add(transacao);
    }

    private static void executarExcecao(String identificador, Operacao operacao) {
        try {
            operacao.executar();
        } catch (ControleGastosException e) {
            System.out.println(identificador + " - " + e.getClass().getSimpleName());
        }
    }

    private static void imprimirExtrato(String nome, List<Transacao> transacoes, BigDecimal saldoFinal) {
        BigDecimal saldo = BigDecimal.ZERO;

        System.out.println("==================== EXTRATO — " + nome + " ====================");
        System.out.printf("%-3s %-9s %-26s %-15s %12s %12s%n", "ID", "Tipo", "Nome", "Categoria", "Valor (R$)", "Saldo (R$)");

        for (Transacao transacao : transacoes) {
            saldo = saldo.add(transacao.efeitoNoSaldo());
            String tipo = transacao.getTipo() == TipoTransacao.RECEITA ? "RECEITA" : "DESPESA";
            String valor = (transacao.getTipo() == TipoTransacao.RECEITA ? "+" : "-") + FORMATO.format(transacao.getValor());
            System.out.printf("%2d  %-8s %-26s %-15s %12s %12s%n",
                    transacao.getId(), tipo, transacao.getNome(), nomeCategoria(transacao.getCategoria()), valor, FORMATO.format(saldo));
        }

        System.out.println("---------------------------------------------------------------");
        System.out.println("SALDO FINAL: R$ " + FORMATO.format(saldoFinal));
        System.out.println();
    }

    private static String nomeCategoria(Categoria categoria) {
        switch (categoria) {
            case SALARIOS: return "Salários";
            case HONORARIOS: return "Honorários";
            case LUZ: return "Luz";
            case ALIMENTACAO: return "Alimentação";
            case COMUNICACOES: return "Comunicações";
            case TRANSPORTE: return "Transporte";
            default: return categoria.toString();
        }
    }

    @FunctionalInterface
    private interface Operacao {
        void executar();
    }
}
