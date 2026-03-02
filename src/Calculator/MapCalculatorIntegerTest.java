package Calculator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static Calculator.MapCalculatorInteger.*;

class MapCalculatorIntegerTest {

    @Test
    void testPositive() {
        String expr1 = "34-2*5/4";
        String expr2 = "3-2*5";
        String expr3 = "-3-2*5";
        String expr4 = "34-";
        String expr5 = "-34";
        String expr6 = "";

        Assertions.assertEquals(40, computeExpression(expr1));
        Assertions.assertEquals(5, computeExpression(expr2));
        Assertions.assertEquals(-25, computeExpression(expr3));
        Assertions.assertEquals(34, computeExpression(expr4));
        Assertions.assertEquals(-34, computeExpression(expr5));
        Assertions.assertEquals(0, computeExpression(expr6));
    }
}