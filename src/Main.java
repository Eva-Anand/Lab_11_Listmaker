import java.util.ArrayList;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        ArrayList<String> items = new ArrayList<>();
        boolean done = false;

        do
        {
            System.out.println();
            printList(items);
            System.out.println("A - Add | D - Delete | I - Insert | P - Print | Q - Quit");

            String choice = SafeInput.getRegExString(
                    in, "Choose an option", "[AaDdIiPpQq]"
            );

            switch (choice.toUpperCase()) {
                case "A":
                    addItem(in, items);
                    break;
                case "D":
                    deleteItem(in, items);
                    break;
                case "I":
                    insertItem(in, items);
                    break;
                case "P":
                    printList(items);
                    break;
                case "Q":
                    done = quit(in);
                    break;
            }
        } while (!done);
    }

    private static void addItem(Scanner in, ArrayList<String> items)
    {
        String text = SafeInput.getNonZeroLenString(in, "Enter the item to add");
        items.add(text);
    }

    private static void deleteItem(Scanner in, ArrayList<String> items)
    {
        if (items.isEmpty()) {
            System.out.println("The list is empty.");
            return;
        }

        int position = SafeInput.getRangedInt(
                in, "Enter the item number to delete", 1, items.size()
        );
        items.remove(position - 1);
    }

    private static void insertItem(Scanner in, ArrayList<String> items)
    {
        int position = SafeInput.getRangedInt(
                in, "Enter the position to insert at", 1, items.size() + 1
        );
        String text = SafeInput.getNonZeroLenString(in, "Enter the item to insert");
        items.add(position - 1, text);
    }

    private static void printList(ArrayList<String> items)
    {
        if (items.isEmpty()) {
            System.out.println("The list is empty.");
            return;
        }

        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }
    }

    private static boolean quit(Scanner in)
    {
        return SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
    }
}