package expressivo;

import java.util.Objects;

/**
 * An immutable expression representing a variable.
 */
public class Variable implements Expression {

    private final String name;

    // Abstraction Function:
    //   AF(name) = the variable with the given case-sensitive name.
    // Rep Invariant:
    //   name is not null, not empty, and consists only of letters.
    // Safety from Rep Exposure:
    //   name is String (immutable) and final.

    /**
     * Make a Variable.
     * @param name nonempty sequence of letters
     */
    public Variable(String name) {
        this.name = name;
        checkRep();
    }

    private void checkRep() {
        assert name != null;
        assert name.matches("[a-zA-Z]+") : "Variable must consist of letters";
    }

    /**
     * @return the name of this variable.
     */
    @Override
    public String toString() {
        return name;
    }

    /**
     * @param thatObject any object
     * @return true if thatObject is a Variable with the same case-sensitive name.
     */
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Variable)) return false;
        Variable that = (Variable) thatObject;
        return this.name.equals(that.name);
    }

    /**
     * @return hash code based on the variable name.
     */
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}