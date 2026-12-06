package modelo; 

public enum Categoria { 
    SALARIOS(TipoTransacao.RECEITA),       
    HONORARIOS(TipoTransacao.RECEITA),      
    RENDIMENTOS(TipoTransacao.RECEITA),    
    OUTRAS_RECEITAS(TipoTransacao.RECEITA), 
    LUZ(TipoTransacao.DESPESA),            
    MORADIA(TipoTransacao.DESPESA),         
    AGUA(TipoTransacao.DESPESA),           
    COMUNICACOES(TipoTransacao.DESPESA),   
    ALIMENTACAO(TipoTransacao.DESPESA),     
    TRANSPORTE(TipoTransacao.DESPESA),     
    SAUDE(TipoTransacao.DESPESA),           
    EDUCACAO(TipoTransacao.DESPESA),       
    LAZER(TipoTransacao.DESPESA),           
    OUTRAS_DESPESAS(TipoTransacao.DESPESA); 

    private TipoTransacao tipoPermitido; 

    private Categoria(TipoTransacao tipoPermitido) { 
        this.tipoPermitido = tipoPermitido; 
    }

    public TipoTransacao getTipoPermitido() { 
        return tipoPermitido; 
    }
}
