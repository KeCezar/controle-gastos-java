package modelo; 

import excecoes.CategoriaNaoDefinidaException;
import excecoes.ControleGastosException;        
import excecoes.NomeInvalidoOuNuloException;    
import excecoes.ValorInvalidoException;         
import java.math.BigDecimal;                    
import java.time.LocalDate;                     

public abstract class Transacao implements Imprimivel { 
    private static int contadorId = 0; 

    protected int id;             
    protected String nome;        
    protected String descricao;    
    protected BigDecimal valor;    
    protected LocalDate data;      
    protected Categoria categoria;

    public Transacao(String nome, String descricao, BigDecimal valor, LocalDate data, Categoria categoria) { 
        setNome(nome);           
        setDescricao(descricao); 
        setValor(valor);         
        setData(data);           
        setCategoria(categoria); 
        this.id = ++contadorId;  
    }

    public abstract BigDecimal efeitoNoSaldo(); 

    public abstract TipoTransacao getTipo(); 

    public int getId() { 
        return id; 
    }

    public String getNome() { 
        return nome; 
    }

    public void setNome(String nome) { 
        if (nome == null || nome.isBlank()) { 
            throw new NomeInvalidoOuNuloException("O nome da transação não pode ser nulo ou vazio."); 
        }
        this.nome = nome.trim(); 
    }

    public String getDescricao() { 
        return descricao; 
    }

    public void setDescricao(String descricao) { 
        this.descricao = (descricao == null) ? "" : descricao.trim(); 
    }

    public BigDecimal getValor() { 
        return valor; 
    }

    public void setValor(BigDecimal valor) { 
        if (valor == null || valor.signum() <= 0) { 
            throw new ValorInvalidoException("O valor da transação deve ser maior que zero."); 
        }
        this.valor = valor; 
    }

    public LocalDate getData() { 
        return data; 
    }

    public void setData(LocalDate data) { 
        if (data == null) { 
            throw new ControleGastosException("A data da transação não pode ser nula."); 
        }
        this.data = data; 
    }

    public Categoria getCategoria() { 
        return categoria; 
    }

    public void setCategoria(Categoria categoria) { 
        if (categoria == null) { 
            throw new CategoriaNaoDefinidaException("A categoria da transação deve ser definida."); 
        }
        this.categoria = categoria; 
    }

    @Override 
    public String toString() { 
        return "Transacao{id=" + id + ", nome=" + nome + ", valor=" + valor + ", data=" + data + ", categoria=" + categoria + "}";  
    }
}
