package Lab_6;

/**
 * Main class to demonstrate Prototype Pattern
 */
public class Main {
    public static void main(String[] args) {

         Group level1 = new Group("Level 1");
         Group roomA = new Group("Room A");
         Unit hero = new  Unit("Hero", "Kratos");
         Unit enemy = new  Unit("Theseus", "Enemy");

        roomA.addElement(enemy);
        level1.addElement(hero);
        level1.addElement(roomA);

        System.out.println("Original Structure");
        level1.show("");

        Group shallowCopy = (Group) level1.shallowClone();
        Group deepCopy = (Group) level1.deepClone();

        System.out.println("\nClones Created");

        level1.setGroupName("Level 1 (Modified)");

        level1.addElement(new  Unit("Zeus", "Boss"));

        (( Unit)level1.getChildren().get(0)).setName("Super Hero");


        System.out.println("\n2. Checking SHALLOW Copy");
        shallowCopy.show("");

        System.out.println("\n3. Checking DEEP Copy");
        deepCopy.show("");
    }
}