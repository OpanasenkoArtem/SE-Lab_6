package Lab_6;

/**
 * Leaf element
 */
public class Unit implements Element {
    private String name;
    private String type;

    public Unit(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public Element shallowClone() {
        try {
            return (Unit) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    @Override
    public Element deepClone() {
        return new Unit(this.name, this.type);
    }

    @Override
    public void show(String indent) {
        System.out.println(indent + "Unit: " + name + " (" + type + ")");
    }

    @Override
    public String toString() {
        return name + "(" + type + ")";
    }
}