package util; 

import java.math.BigDecimal;   
import java.math.RoundingMode; 
import java.text.NumberFormat; 
import java.util.Locale;       

public class FormatadorMoeda { 
    private static final Locale BR = Locale.forLanguageTag("pt-BR"); 

    public static String formatar(BigDecimal valor) { 
        return NumberFormat.getCurrencyInstance(BR).format(valor); 
    }

    public static String formatarComSinal(BigDecimal valor) { 
        if (valor.signum() < 0) { 
            return "- " + formatar(valor.abs()); 
        }
        return "+ " + formatar(valor);
    }

    public static BigDecimal converterDeDouble(double valor) { 
        return BigDecimal.valueOf(valor).setScale(2, RoundingMode.HALF_UP); 
    }
}
