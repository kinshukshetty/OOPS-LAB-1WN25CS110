import java.util.LinkedList;
import java.util.Scanner;

public class SimpleBusRoute {
    public static void main(String[] args) {
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("============MENU===========\n");
            System.out.println("\n1.Add Start  \n2.Add End  \n3.Add at Pos  \n4.Remove Name  \n5.Remove Pos  \n6.Search  \n7.Display  \n0.Exit");
            System.out.print("===========================\n");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 0) break;

            switch (choice) {
                case 1 -> {
                    System.out.print("Stop name: ");
                    route.addFirst(sc.nextLine());
                    System.out.println("Added at beginning.");
                }
                case 2 -> {
                    System.out.print("Stop name: ");
                    route.addLast(sc.nextLine());
                    System.out.println("Added at end.");
                }
                case 3 -> {
                    System.out.print("Stop name: ");
                    String name = sc.nextLine();
                    System.out.print("Position (1 to " + (route.size() + 1) + "): ");
                    int pos = sc.nextInt();
                    sc.nextLine();
                    if (pos >= 1 && pos <= route.size() + 1) {
                        route.add(pos - 1, name);
                        System.out.println("Added at position " + pos + ".");
                    } else {
                        System.out.println("Invalid position.");
                    }
                }
                case 4 -> {
                    System.out.print("Stop name to remove: ");
                    String name = sc.nextLine();
                    if (route.remove(name)) {
                        System.out.println("Removed " + name + ".");
                    } else {
                        System.out.println("Stop not found.");
                    }
                }
                case 5 -> {
                    System.out.print("Position to remove (1 to " + route.size() + "): ");
                    int pos = sc.nextInt();
                    sc.nextLine();
                    if (pos >= 1 && pos <= route.size()) {
                        String removed = route.remove(pos - 1);
                        System.out.println("Removed " + removed + ".");
                    } else {
                        System.out.println("Invalid position.");
                    }
                }
                case 6 -> {
                    System.out.print("Stop name to search: ");
                    String name = sc.nextLine();
                    int idx = route.indexOf(name);
                    if (idx != -1) {
                        System.out.println("Found " + name + " at position " + (idx + 1) + ".");
                    } else {
                        System.out.println("Stop not found.");
                    }
                }
                case 7 -> {
                    if (route.isEmpty()) {
                        System.out.println("Route is empty.");
                    } else {
                        for (int i = 0; i < route.size(); i++) {
                            System.out.println((i + 1) + ". " + route.get(i));
                        }
                    }
                }
                default -> System.out.println("Invalid choice.");
            }
        }
        sc.close();
        System.out.println("\n\nName: Kinshuk Shetty\nUSN: 1WN25CS110");

    }
}