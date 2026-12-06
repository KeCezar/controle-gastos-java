package modelo; 

import java.math.BigDecimal;               
import java.time.LocalDate;                
import java.time.format.DateTimeFormatter; 
import util.FormatadorMoeda;               

public class Receita extends Transacao { 
    public Receita(String nome, String descricao, BigDecimal valor, LocalDate data, Categoria categoria) { 
        super(nome, descricao, valor, data, categoria); 
    }

    @Override
    public BigDecimal efeitoNoSaldo() { 
        return valor; 
    }

    @Override 
    public TipoTransacao getTipo() { 
        return TipoTransacao.RECEITA; 
    }

    @Override 
    public String formatarLinha() { 
        return String.format("%d | %s | %s | %s | %s", 
                id, 
                data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), 
                nome, 
                categoria, 
                FormatadorMoeda.formatarComSinal(efeitoNoSaldo())); 
    }

    @Override 
    public String toString() { 
        return "Receita: " + formatarLinha(); 
    }
}
