import java.util.ArrayList;

class Main {
    public static void main(String[] args) {
        ArrayList<String> animals= new ArrayList<>();
        animals.add("Lion");
        animals.add("Tiger");
        animals.add("Cheetah");
        System.out.println("=============Printing currenT Array=============");
        System.out.println("animals");
        animals.clear();
        System.out.println("=============Printing Cleared Array=============");
        System.out.println("Empty ArrayList: " + animals);
        if (animals.isEmpty()) {
            System.out.println("The ArrayList is empty.");
        } else {
            System.out.println("The ArrayList is not empty.");
        }

    animals.add("Lion");
    animals.add("Tiger");
    animals.add("Cheetah");
    System.out.println("The size of Array: " + animals.size());
    System.out.println("Adding more elements" +animals.add("Dog"));
    System.out.println("animals");
    animals.remove(2);
    System.out.println(animals);
}
}