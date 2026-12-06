package modelo; 

import java.math.BigDecimal;               
import java.time.LocalDate;                
import java.time.format.DateTimeFormatter; 
import util.FormatadorMoeda;               

public class Despesa extends Transacao { 
    public Despesa(String nome, String descricao, BigDecimal valor, LocalDate data, Categoria categoria) { 
        super(nome, descricao, valor, data, categoria); 
    }

    @Override 
    public BigDecimal efeitoNoSaldo() { 
        return valor.negate(); 
    }

    @Override 
    public TipoTransacao getTipo() { 
        return TipoTransacao.DESPESA; 
    }

    @Override 
    public String formatarLinha() { 
        return String.format("%d | %s | %s | %s | %s", 
                id, // número
                data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), 
                nome, 
                categoria, 
                FormatadorMoeda.formatarComSinal(efeitoNoSaldo())); // valor com sinal "-"
    }

    @Override
    public String toString() { 
        return "Despesa: " + formatarLinha(); 
    }
}
