package Lab_6;

/**
 * Prototype Interface for Game Elements
 */
public interface Element extends Cloneable {
    Element shallowClone();

    Element deepClone();

    void show(String indent);
}