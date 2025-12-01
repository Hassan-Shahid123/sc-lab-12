package expressivo;

import java.util.Objects;

/**
 * An immutable expression representing a nonnegative number.
 */
public class Number implements Expression {

    private final double value;

    // Abstraction Function:
    //   AF(value) = the number represented by the value.
    // Rep Invariant:
    //   value >= 0 (as per spec "nonnegative numbers")
    // Safety from Rep Exposure:
    //   value is a primitive double and final, so it is immutable.

    /**
     * Make a Number.
     * @param value the numeric value (must be >= 0)
     */
    public Number(double value) {
        this.value = value;
        checkRep();
    }

    private void checkRep() {
        assert value >= 0 : "Number must be nonnegative";
    }

    /**
     * @return the decimal string representation of this number.
     */
    @Override
    public String toString() {
        return String.valueOf(value);
    }

    /**
     * @param thatObject any object
     * @return true if thatObject is a Number with the same mathematical value.
     */
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Number)) return false;
        Number that = (Number) thatObject;
        return Double.compare(this.value, that.value) == 0;
    }

    /**
     * @return hash code based on the numeric value.
     */
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}