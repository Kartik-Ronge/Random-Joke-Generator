import java.util.Scanner;

public class RandomJokeGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] jokes = new String[100] ;
        String[] category = new String[100];
        boolean[] fav = new boolean[100];
        boolean[] used = new boolean[100];

        int count = 5;
        jokes[0] = "Why do Java developers wear glasses? Because they can't C# 😆";
        category[0] = "tech";

        jokes[1] = "Why did the programmer quit? Because he didn't get arrays 😂";
        category[1] = "tech";

        jokes[2] = "I only know 25 letters of alphabet. I don't know y 😄";
        category[2] = "dad";

        jokes[3] = "Why don't skeletons fight? They don't have guts 💀";
        category[3] = "general";

        jokes[4] = "Why was computer cold? It forgot to close Windows 🪟";
        category[4] = "tech";

        while (true){
        System.out.println("=== Welcome to random Joke genarator! ===");
        System.out.println("Enter your choice : ");
        System.out.println("1. Tell a joke");
        System.out.println("2. tell a joke category wise (Tech / Dad / General)");
        System.out.println("3. View Favorite jokes ");
        System.out.println("4. create a joke ");
        System.out.println("5. Exit.....!!!!");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                int index = (int) (Math.random() * count);

                if (used[index]){
                    System.out.println("No new jokes!!");
                    break;
                }
                System.out.println("Joke : "+jokes[index]);
                used[index] = true;

                System.out.println("Want to add this joke to favorites (1-yes / 0-no)");
                int f = sc.nextInt();
                if (f == 1){
                    fav[index] = true;
                }
                break;
            case 2 :
                sc.nextLine();
                System.out.println("Enter Category : ");
                String cat = sc.nextLine();

                boolean foundCat = false;

                for (int i = 0; i < count; i++){
                    if (category[i].equalsIgnoreCase(cat)){
                        System.out.println(jokes[i]);
                        foundCat = true;
                    }
                }
                if (!foundCat){
                    System.out.println("No jokes in this category!!");
                }
                break;
            case 3 :
                boolean found = false;
                System.out.println("Favorte jokes :::");
                for (int i = 0; i < count; i++){
                    if (fav[i]) {
                        System.out.println(i +" "+jokes[i]);
                        found = true;
                    }
                }
                if (!found) {
                    System.out.println("No favorite jokes yet!");
                }
                break;
            case 4 :
                sc.nextLine();
                System.out.println("Enter your joke  : ");
                String newJoke = sc.nextLine();
                System.out.println("Enter category of a joke (Tech / Dad / General)");
                String newCat = sc.nextLine();

                jokes[count] = newJoke;
                category[count] = newCat;
                used[count] = false;
                fav[count] = false;

                count++;
                System.out.println("Joke added!");
                break;
            case 5 :
                System.out.println("Exiting!!!!");
                return;
            default:
                System.out.println("Invalid choice");
            }
        }
    }
}
