package expressivo;

import java.util.Objects;

/**
 * An immutable expression representing the product of two expressions.
 */
public class Times implements Expression {

    private final Expression left;
    private final Expression right;

    // Abstraction Function:
    //   AF(left, right) = the expression (left * right)
    // Rep Invariant:
    //   left != null, right != null
    // Safety from Rep Exposure:
    //   left and right are immutable Expressions and final.

    /**
     * Make a Times expression.
     * @param left the left operand
     * @param right the right operand
     */
    public Times(Expression left, Expression right) {
        this.left = left;
        this.right = right;
        checkRep();
    }

    private void checkRep() {
        assert left != null;
        assert right != null;
    }

    /**
     * @return a parenthesized string of the product, e.g., "(left * right)".
     */
    @Override
    public String toString() {
        return "(" + left.toString() + " * " + right.toString() + ")";
    }

    /**
     * @param thatObject any object
     * @return true if thatObject is a Times with structurally equal left and right operands.
     */
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Times)) return false;
        Times that = (Times) thatObject;
        return this.left.equals(that.left) && this.right.equals(that.right);
    }

    /**
     * @return hash code based on the operands and the multiplication operator.
     */
    @Override
    public int hashCode() {
        return Objects.hash(left, right, "*");
    }
}