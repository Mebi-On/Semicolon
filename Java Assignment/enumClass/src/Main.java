import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner userInput  = new Scanner(System.in);
        System.out.print("Enter the name of your state: ");
        String userState = userInput.next().toLowerCase();

        GeoPoliticalZones[] result = GeoPoliticalZones.values();
        for (GeoPoliticalZones c : result) {
            String [] listOfStates = c.getState();
           for (String i : listOfStates){
               if (userState.equals(i.toLowerCase())){
                   System.out.print(c);
               }
           }

        }
    }
}
