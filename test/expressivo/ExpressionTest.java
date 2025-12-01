package expressivo;

import static org.junit.Assert.*;
import org.junit.Test;

public class ExpressionTest {

    // Testing Strategy
    //
    // Partition for toString():
    //   - Number, Variable, Plus, Times
    //   - Nested expressions
    //
    // Partition for equals() and hashCode():
    //   - Identity (x.equals(x))
    //   - Structural equality (same structure, different objects)
    //   - Structural inequality (different structure or order)
    //   - Number equality (1.0 vs 1)
    //   - Variable case sensitivity

    @Test
    public void testAssertionsEnabled() {
        // verification check that assertions are enabled
        assertThrows(AssertionError.class, () -> { assert false; });
    }

    // Tests for Number
    @Test
    public void testNumberToString() {
        Expression n = new Number(5.5);
        assertEquals("5.5", n.toString());
    }

    @Test
    public void testNumberEquality() {
        Expression n1 = new Number(1);
        Expression n2 = new Number(1.0);
        Expression n3 = new Number(2);

        assertTrue(n1.equals(n2));
        assertEquals(n1.hashCode(), n2.hashCode());
        assertFalse(n1.equals(n3));
    }

    // Tests for Variable
    @Test
    public void testVariableToString() {
        Expression v = new Variable("foo");
        assertEquals("foo", v.toString());
    }

    @Test
    public void testVariableEquality() {
        Expression v1 = new Variable("x");
        Expression v2 = new Variable("x");
        Expression v3 = new Variable("X"); // Case sensitivity check

        assertTrue(v1.equals(v2));
        assertEquals(v1.hashCode(), v2.hashCode());
        assertFalse(v1.equals(v3));
    }

    // Tests for Plus
    @Test
    public void testPlusToString() {
        Expression e = new Plus(new Variable("x"), new Number(1));
        // Expecting strict formatting based on implementation
        assertEquals("(x + 1.0)", e.toString());
    }

    @Test
    public void testPlusEquality() {
        Expression e1 = new Plus(new Variable("x"), new Number(1));
        Expression e2 = new Plus(new Variable("x"), new Number(1.0));
        Expression e3 = new Plus(new Number(1), new Variable("x")); // Different order

        assertTrue(e1.equals(e2));
        assertEquals(e1.hashCode(), e2.hashCode());

        // Structural equality implies order matters for the AST
        assertFalse(e1.equals(e3));
    }

    // Tests for Times
    @Test
    public void testTimesToString() {
        Expression e = new Times(new Number(2), new Variable("y"));
        assertEquals("(2.0 * y)", e.toString());
    }

    // Tests for Complex/Nested Expressions
    @Test
    public void testComplexExpression() {
        // (x + (3 * y))
        Expression three = new Number(3);
        Expression x = new Variable("x");
        Expression y = new Variable("y");

        Expression times = new Times(three, y);
        Expression plus = new Plus(x, times);

        assertEquals("(x + (3.0 * y))", plus.toString());

        // Test structural equality of deep copy
        Expression plusCopy = new Plus(new Variable("x"), new Times(new Number(3.0), new Variable("y")));
        assertTrue(plus.equals(plusCopy));
        assertEquals(plus.hashCode(), plusCopy.hashCode());
    }
}