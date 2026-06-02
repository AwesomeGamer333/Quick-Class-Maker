//makes constructors, getter methods, and setter methods
import java.util.*;
public class QuickClassMaker
{
    public static void printTabs(int numTabs)
    {
        for(int i = 0; i < numTabs; i++)
        {
            System.out.print("\t");
        }
    }

    /*param 1(ind 0): # of tabs
    param 2(ind 1): name of the constructor
    param 3(ind 2): variable type
    param 4(ind 3): variable name
    param 5+(ind 4+) repeat param 3 and 4*/
    public static void constructor(String args)
    {
        String params[] = args.split(" ");
        switch(params.length % 2)
        {
            case 1:
                System.out.println("Invalid number of parameters for the constructor. You have " + params.length + " parameters and you need an even number of parameters.");
                System.out.println("Example usage: c 1 Node String value");
                break;
            case 0:
                int numTabs;
                try {
                    numTabs = Integer.parseInt(params[0]);
                } catch (NumberFormatException e) {
                    System.out.println("The first parameter must be an integer. You entered \"" + params[0] + "\".");
                    System.out.println("Example usage: c 1 Node String value");
                    return;
                }
                //print the first line of the constructor
                printTabs(numTabs);
                System.out.print("public " + params[1] + "(");
                for(int i = 2; i < params.length; i += 2)
                {
                    System.out.print(params[i] + " " + params[i+1]);
                    if(i != params.length - 2)
                    {
                        System.out.print(", ");
                    }
                }
                //print the 2nd+ line of the constructor
                System.out.println(")");
                printTabs(numTabs);
                System.out.println("{");
                for(int i = 3; i < params.length; i += 2)
                {
                    printTabs(numTabs + 1);
                    System.out.println("this." + params[i] + " = " + params[i] + ";");
                }
                printTabs(numTabs);
                System.out.println("}");
                break;
        }
    }
    /*param 1(ind 0): number of tabs
    param 2(ind 1): variable type
    param 3(ind 2): variable name
     */
    public static void getter(String args)
    {
        String params[] = args.split(" ");
        if(params.length != 3)
        {
            System.out.println("Invalid number of parameters for the getter. You have " + params.length + " parameters and you need 3.");
            System.out.println("Example usage: g 1 String value");
            return;
        }
        int numTabs;
        try {
            numTabs = Integer.parseInt(params[0]);
        } catch (NumberFormatException e) {
            System.out.println("The first parameter must be an integer. You entered \"" + params[0] + "\".");
            System.out.println("Example usage: g 1 String value");
            return;
        }
        printTabs(numTabs);
        System.out.println("public " + params[1] + " get" + params[2].substring(0, 1).toUpperCase() + params[2].substring(1) + "()");
        printTabs(numTabs);
        System.out.println("{");
        printTabs(numTabs + 1);
        System.out.println("return " + params[2] + ";");
        printTabs(numTabs);
        System.out.println("}");
    }


    /*param 1(ind 0): number of tabs
    param 2(ind 1): variable type
    param 3(ind 2): variable name
     */
    public static void setter(String args)
    {
        String params[] = args.split(" ");
        if(params.length != 3)
        {
            System.out.println("Invalid number of parameters for the setter. You have " + params.length + " parameters and you need 3.");
            System.out.println("Example usage: s 1 String value");
            return;
        }
        int numTabs;
        try {
            numTabs = Integer.parseInt(params[0]);
        } catch (NumberFormatException e) {
            System.out.println("The first parameter must be an integer. You entered \"" + params[0] + "\".");
            System.out.println("Example usage: s 1 String value");
            return;
        }
        printTabs(numTabs);
        System.out.println("public void set" + params[2].substring(0, 1).toUpperCase() + params[2].substring(1) + "(" + params[1] + " " + params[2] + ")");
        printTabs(numTabs);
        System.out.println("{");
        printTabs(numTabs + 1);
        System.out.println("this." + params[2] + " = " + params[2] + ";");
        printTabs(numTabs);
        System.out.println("}");
    }
    public static void printHelp()
    {
        System.out.println("Constructor format: c <number of tabs> <name of the constructor> <variable type> <variable name> [variable type 2] [variable name 2] ...");
        System.out.println("Getter format: g <number of tabs> <variable type> <variable name>");
        System.out.println("Setter format: s <number of tabs> <variable type> <variable name>");
    }
    public static void main(String args[])
    {
        printHelp();
        Scanner input = new Scanner(System.in);
        char firstChar = ' ';//default value
        do {
            System.out.println("c: constructor | g: getter | s: setter | e: end program");
            String command = input.nextLine();
            if(command.length() >= 1)
            {
                firstChar = command.charAt(0);
            } else {
                System.out.println("Okay tell me what to do; don't just expect me to read your mind.");
                printHelp();
                continue;
            }
            try {
                switch (firstChar)
                {
                    case 'c':
                        constructor(command.substring(2));
                        break;
                    case 'e':
                        break;
                    case 'g':
                        getter(command.substring(2));
                        break;
                    case 's':
                        setter(command.substring(2));
                        break;
                    default:
                        System.out.println("I didn't understand your command \"" + firstChar + "\".");
                        printHelp();
                }
            } catch (StringIndexOutOfBoundsException e)
            {
                System.out.println("Command too short. Expected a minimum of 3 characters.");
                printHelp();
            }
        } while (firstChar != 'e');

        System.out.println("Ending the program");

        input.close();
    }
}