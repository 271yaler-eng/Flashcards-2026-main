import java.io.*;
import java.util.*;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>

        HashMap<String, String> map = new HashMap<String, String>();

        Scanner scan = new Scanner(System.in);

        int me = menu(scan);
        
        // Set up file reading   
        String fileName = "Flashcards-2026-main/data/numbers.txt";
        FileReader fin = new FileReader(fileName);
        Scanner info = new Scanner(fin);
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\r\\n]+");
        
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        //String keyInfo = info.next();
        //String valueInfo = info.next();
        //info.nextLine().trim();

        
        String key;
        String value;

        boolean done = false;
        //replace false with the appropriate method call
        while (!done)   // Reads the key/value pairs from the file and puts them into the map   
        {
            if(!info.hasNext())
            {
                done = true;
            }
            else
            {
                key = info.next().trim();
                if(info.hasNext())
                {
                    value = info.next().trim();
                    map.put(key,value);
                }
                else
                {
                    done = true;
                }
                //info.nextLine().trim();
                //Add the <key, value> pair to the map
            }
        }
        while(me != 3)
        {
            if(me == 1)
            {
                boolean stop = false;
                System.out.println("Select a term: ");
                while(!stop)
                {
                    // Interact with user, getting keys and displaying value
                    String userKey = scan.nextLine().trim();

                    if(userKey.equalsIgnoreCase("quit"))
                    {
                        stop = true;
                    }
                    else if(map.get(userKey) != null)
                    {
                        System.out.println(map.get(userKey));
                        System.out.println("Select another term: ");
                    }
                    else
                    {
                        System.out.println("No information available.");
                        System.out.println("What is the associated value of the key? ");
                        String userValue = scan.nextLine().trim();
                        map.put(userKey, userValue);
                        FileWriter f = new FileWriter(fileName, true);
                        PrintWriter p = new PrintWriter(f);
                        p.println(userKey + "#" + userValue);
                        System.out.println("Term is now added...");
                        System.out.println("Select another term: ");
                        p.close();
                    }
                }
            }
            else if(me == 2)
            {
                boolean stop = false;
                System.out.println("You are now taking a quiz!");
                boolean start = false;
                int q = 0;
                int count = 0;
                int correct = 0;
                boolean message = true;
                while(!start)
                {
                    try
                    {
                        System.out.println("How many questions would you like? (Enter a valid number): ");
                        String questions = scan.nextLine();
                        int question = Integer.parseInt(questions);
                        if(question > 0)
                        {
                            start = true;
                            q = question;
                        }
                        else
                        {
                            System.out.println("There must be at least one question");
                        }
                    }
                    catch(NumberFormatException e)
                    {
                        System.out.println("Invalid number try again: ");
                    }
                }
                while(!stop && count < q)
                {
                    String k = getRandomKey(map);
                    if(k == null)
                    {
                        System.out.println("Map is empty... Cannot proceed with the quiz");
                        stop = true;
                        message = false;
                    }
                    else
                    {
                        System.out.println("What is: " + k);
                        String userinput = scan.nextLine().trim();
                        if(userinput.equalsIgnoreCase("quit"))
                        {
                            stop = true;
                        }
                        else if(userinput.equalsIgnoreCase(map.get(k)))
                        {
                            System.out.println("Correct!");
                            count++;
                            correct++;
                            if(count < q)
                            {
                                System.out.println("That was question #" + count + ". " + correct + "/" + q + " correct! Next question...");
                            }
                        }
                        else
                        {
                            System.out.println("Sorry, that's incorrect. The answer was " + map.get(k));
                            count++;
                            if(count < q)
                            {
                                System.out.println("That was question #" + count + ". Next question...");
                            }
                        }
                    }
                }
                if(!stop)
                {
                    System.out.println("Ending quiz... You got " + correct + "/" + q + " correct.");
                }
                else if(stop && message)
                {
                    if(count == 0)
                    {
                        System.out.println("No questions answered. Returning to main menu... ");
                    }
                    else
                    {
                        System.out.println("Ending quiz early... You got " + correct + "/" + count + " correct.");
                    }
                }
            }
            me = menu(scan);
        }
    }
    
    public static <K,V> K getRandomKey(Map<K,V> map)
    {
        if(map == null)
        {
            return null;
        }
        if (map.isEmpty())
        {
            return null;
        }
        List<K> m = new ArrayList<K>(map.keySet());
        int random = (int)(Math.random()*map.size());
        return m.get(random);
    }

    public static int menu(Scanner scan)
    {
        boolean m = true;
        while(m)
        {
            System.out.println("-----------------------");
            System.out.println("MENU: Please type...");
            System.out.println("1 - Practice");
            System.out.println("2 - Quiz");
            System.out.println("3 - Leave");
            System.out.println("'quit' to exit a practice session or practice quiz");
            System.out.println("-----------------------");
            String input = scan.nextLine();
            if(input.equals("1"))
            {
                m = false;
                return 1;
            }
            else if(input.equals("2"))
            {
                m = false;
                return 2;
            }
            else if(input.equals("3"))
            {
                m = false;
                return 3;
            }
            else
            {
                System.out.println("Invalid Selection");
            }
        }
        return -1;
    }
} 
