package Main;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class InterestCalculatorTest {
    
    private InterestCalculator calculator;
    
    @BeforeEach
    public void setUp() {
        calculator = new InterestCalculator();
    }
    
    @Test
    public void testCalculateCompound_ValoresSimples() {
        // Prueba: 1000 con 10% de interés durante 1 año = 1100
        double result = calculator.calculateCompound(1000, 0.1, 1);
        assertEquals(1100.0, result, 0.01, 
            "El interés compuesto de 1000 al 10% en 1 año debe ser 1100");
    }
    
    @Test
    public void testCalculateCompound_VariosAnios() {
        // Prueba: 1000 con 5% durante 3 años
        // 1000 * (1.05)^3 = 1157.625
        double result = calculator.calculateCompound(1000, 0.05, 3);
        assertEquals(1157.625, result, 0.01,
            "El interés compuesto debe calcularse correctamente para múltiples años");
    }
    
    @Test
    public void testCalculateCompound_ValoresGrandes() {
        // Prueba con valores grandes
        double result = calculator.calculateCompound(1000000, 0.08, 10);
        double expected = 1000000 * Math.pow(1.08, 10); // ≈ 2,158,924.997
        assertEquals(expected, result, 0.01,
            "Debe manejar correctamente valores grandes de principal y años");
    }
    
    @Test
    public void testCalculateCompound_TasaCero() {
        // Con tasa 0%, el monto debe permanecer igual
        double result = calculator.calculateCompound(5000, 0, 5);
        assertEquals(5000.0, result, 0.01,
            "Con tasa 0%, el capital debe permanecer sin cambios");
    }
    
    @Test
    public void testCalculateCompound_CeroAnios() {
        // Con 0 años, el resultado debe ser el principal
        double result = calculator.calculateCompound(1000, 0.1, 0);
        assertEquals(1000.0, result, 0.01,
            "Con 0 años, debe retornar el capital inicial");
    }
    
    @Test
    public void testCalculateCompound_PrincipalNegativo() {
        // Debe lanzar excepción cuando el principal es negativo
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateCompound(-1000, 0.05, 5);
        });
        assertEquals("Principal must be positive", exception.getMessage());
    }
    
    @Test
    public void testCalculateCompound_TasaNegativa() {
        // Debe lanzar excepción cuando la tasa es negativa
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateCompound(1000, -0.05, 5);
        });
        assertEquals("Rate must be positive", exception.getMessage());
    }
    
    @Test
    public void testCalculateCompound_AniosNegativos() {
        // Debe lanzar excepción cuando los años son negativos
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateCompound(1000, 0.05, -5);
        });
        assertEquals("Years must be positive", exception.getMessage());
    }
    
    @Test
    public void testMonthlyPayment_CalculoBasico() {
        // Préstamo de 10,000 al 12% anual (1% mensual) por 12 meses
        double result = calculator.monthlyPayment(10000, 0.12, 12);
        // Fórmula: (10000 * 0.01) / (1 - (1.01)^-12) ≈ 888.49
        assertEquals(888.49, result, 0.5,
            "El pago mensual debe calcularse correctamente");
    }
    
    @Test
    public void testMonthlyPayment_ValorAproximado() {
        // Préstamo de 20,000 al 6% anual por 24 meses
        double result = calculator.monthlyPayment(20000, 0.06, 24);
        // Valor esperado aproximado: 886.41
        assertEquals(886.41, result, 1.0,
            "El pago mensual debe estar dentro de la tolerancia esperada");
    }
    
    @Test
    public void testMonthlyPayment_MasMesesMenorCuota() {
        // Verificar que más meses = cuota menor
        double payment12Months = calculator.monthlyPayment(15000, 0.10, 12);
        double payment24Months = calculator.monthlyPayment(15000, 0.10, 24);
        
        assertTrue(payment24Months < payment12Months,
            "Un préstamo a más meses debe producir una cuota mensual menor");
    }
    
    @Test
    public void testMonthlyPayment_ComparacionPlazos() {
        // Comparación más específica de plazos
        double payment6 = calculator.monthlyPayment(10000, 0.08, 6);
        double payment12 = calculator.monthlyPayment(10000, 0.08, 12);
        double payment24 = calculator.monthlyPayment(10000, 0.08, 24);
        
        assertTrue(payment6 > payment12 && payment12 > payment24,
            "Cuotas deben disminuir al aumentar el plazo");
    }
    
    @Test
    public void testMonthlyPayment_PrincipalCero() {
        // Debe lanzar excepción con principal = 0
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.monthlyPayment(0, 0.05, 12);
        }, "Debe lanzar excepción cuando el principal es 0");
    }
    
    @Test
    public void testMonthlyPayment_PrincipalNegativo() {
        // Debe lanzar excepción con principal negativo
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.monthlyPayment(-5000, 0.05, 12);
        }, "Debe lanzar excepción cuando el principal es negativo");
    }
    
    @Test
    public void testMonthlyPayment_TasaNegativa() {
        // Debe lanzar excepción con tasa negativa
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.monthlyPayment(10000, -0.05, 12);
        }, "Debe lanzar excepción cuando la tasa es negativa");
    }
    
    @Test
    public void testMonthlyPayment_MesesCero() {
        // Debe lanzar excepción con meses = 0
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.monthlyPayment(10000, 0.05, 0);
        }, "Debe lanzar excepción cuando los meses son 0");
    }
    
    @Test
    public void testMonthlyPayment_MesesNegativos() {
        // Debe lanzar excepción con meses negativos
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.monthlyPayment(10000, 0.05, -12);
        }, "Debe lanzar excepción cuando los meses son negativos");
    }
}