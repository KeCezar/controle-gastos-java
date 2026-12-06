package repositorio; 

import java.util.ArrayList; 
import java.util.List;      
import modelo.Transacao;    

public class Repositorio<T extends Transacao> { 
    private List<T> itens; 

    public Repositorio() { 
        this.itens = new ArrayList<>(); 
    }

    public void adicionar(T item) { 
        itens.add(item); 
    }

    public boolean remover(int id) { 
        return itens.removeIf(item -> item.getId() == id); 
    }

    public T buscarPorId(int id) { 
        for (T item : itens) { 
            if (item.getId() == id) { 
                return item; 
            }
        }
        return null; 
    }

    public List<T> listarTodos() { 
        return new ArrayList<>(itens); 
    }
}
