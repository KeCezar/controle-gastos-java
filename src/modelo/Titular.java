package modelo; 

import excecoes.ControleGastosException;     
import excecoes.NomeInvalidoOuNuloException; 

public class Titular { 
    private String nome; 
    private String cpf;  

    public Titular(String nome, String cpf) { 
        if (nome == null || nome.isBlank()) { 
            throw new NomeInvalidoOuNuloException("O nome do titular não pode ser nulo ou vazio."); 
        }
        if (cpf == null || cpf.replaceAll("\\D", "").length() != 11) { 
            throw new ControleGastosException("CPF inválido: deve conter 11 dígitos.");  
        }
        this.nome = nome.trim(); 
        this.cpf = cpf; 
    }

    public String getNome() { 
        return nome; 
    }

    public String getCpf() { 
        return cpf; 
    }
}
