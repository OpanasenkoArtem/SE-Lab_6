package Lab_6;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite element
 */
public class Group implements Element {
    private String groupName;
    private List<Element> children = new ArrayList<>();

    public Group(String groupName) {
        this.groupName = groupName;
    }

    public void addElement(Element element) {
        children.add(element);
    }

    public List<Element> getChildren() {
        return children;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    @Override
    public Element shallowClone() {
        try {
            return (Group) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    @Override
    public Element deepClone() {
        Group copy = new Group(this.groupName);
        for (Element child : this.children) {
            copy.addElement(child.deepClone());
        }
        return copy;
    }

    @Override
    public void show(String indent) {
        System.out.println(indent + "[Group: " + groupName + "]");
        for (Element child : children) {
            child.show(indent + "  ");
        }
    }
}