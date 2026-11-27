import java.util.Scanner;

public class SafeInput
{
    public static String getNonZeroLenString(Scanner in, String prompt)
    {
        while (true)
        {
            System.out.print(prompt + ": ");
            String input = in.nextLine().trim();

            if (!input.isEmpty())
            {
                return input;
            }

            System.out.println("Please enter some text.");
        }
    }

    public static String getRegExString(Scanner in, String prompt, String pattern)
    {
        while (true)
        {
            System.out.print(prompt + ": ");
            String input = in.nextLine().trim();

            if (input.matches(pattern))
            {
                return input;
            }

            System.out.println("Invalid choice. Try again.");
        }
    }

    public static int getRangedInt(Scanner in, String prompt, int low, int high)
    {
        while (true)
        {
            System.out.print(prompt + " [" + low + "-" + high + "]: ");
            String input = in.nextLine().trim();

            try
            {
                int number = Integer.parseInt(input);
                if (number >= low && number <= high)
                {
                    return number;
                }
            } catch (NumberFormatException e)
            {
                // The message below covers invalid numbers and out-of-range values.
            }

            System.out.println("Enter a whole number from " + low + " to " + high + ".");
        }
    }

    public static boolean getYNConfirm(Scanner in, String prompt)
    {
        String input = getRegExString(in, prompt + " (Y/N)", "[YyNn]");
        return input.equalsIgnoreCase("Y");
    }
}