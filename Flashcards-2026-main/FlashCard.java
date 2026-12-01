import java.io.*;
import java.util.*;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>

        HashMap<String, String> map = new HashMap<String, String>();

        
        // Set up file reading   
        String fileName = "Flashcards-2026-main/data/numbers.txt";
        FileReader fin = new FileReader(fileName);
        Scanner info = new Scanner(fin);
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\r\\n]+");
        
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        String keyInfo = info.next();
        String valueInfo = info.next();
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

        boolean stop = false;
        Scanner scan = new Scanner(System.in);
        System.out.println("Select a term: ");
        while(!stop)
        {
            // Interact with user, getting keys and displaying value
            String userKey = scan.nextLine().trim();

            if(userKey.equals("quit"))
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
} 
