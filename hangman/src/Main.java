import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;
void main() throws IOException{
    Scanner sc = new Scanner(System.in);

    String x = getWord();
    boolean fetchWord=true;
    if (x.contains(" ")){
        System.out.println(x);
        fetchWord=false;
    }
    if(fetchWord){
        int z = 0;

        System.out.println("<---Welcome to Guess to Save Game--->");
        System.out.print("Enter your friend's name:");
        String name=sc.next();
        System.out.println("Save "+name+" before he/she sink!");
        ArrayList<Character> wordState = new ArrayList<>();

        System.out.println("Guess the word!");
        for (int i = 0; i < x.length(); i++) {
            wordState.add('_');
        }


        char guess;
        while (z < 6) {
            System.out.println("_________________________");
            System.out.println(getArt(z));
            System.out.print("word: ");
            for (Character w : wordState) {
                System.out.print(w + " ");
            }
            System.out.print("\nenter your guess: ");
            guess = sc.next().toLowerCase().charAt(0);
            if (x.indexOf(guess) >= 0) {
                System.out.println("Correct guess");
                for (int i=0;i<x.length();i++){
                    if (x.charAt(i)==guess && wordState.get(i).equals('_')) {
                        wordState.set(i, guess);
                        break;
                    }
                }

            } else {
                System.out.println("wrong guess!");
                z++;
            }
            if (!wordState.contains('_')) {
                System.out.println("you won");
                System.out.println("The word was "+ x);
                break;
            }
        }
        if (z >= 6) {
            System.out.println("-----game over----");
            System.out.println(getArt(z));
            System.out.println("you lost");
            System.out.println("The word was "+ x);

        }
    }else {
        System.out.println("Unable to find the file of words");
    }
}
    static String getArt(int z){
        return switch (z){
            case 0-> """
                      ☺️ ---> Don't let me sink
                    / | \\
                     / \\
                    |   |
                    -------
                    """;
            case 1-> """
                      😦--> Oh.oo...!
                    / | \\
                     / \\
                    ------
                    """;
            case 2-> """
                      😣 --> Don't let me die
                    / | \\
                    -------
                    """;
            case 3-> """
                        🤚🏻
                      ☹️/ -> Help me.....!
                    / |
                    ------
                    """;
            case 4-> """
                       🤚🏻
                     😭/ -> ahh..save me please..
                    ------
                    """;
            case 5-> """
                      🤚🏻 -> save me if you aren't GAY
                    -----
                    """;
            case 6-> """
                         🖕🏻 -> I am dead Yo Ho Ho Ho Ho Ho Ho Ho!
                    ---- /---
                      💀/
                    / |
                     / \\
                    |   |
                    """;

            default -> "ERROR";
        };
    }
    static String getWord() {
        Random rd=new Random();
        ArrayList<String> words=new ArrayList<>();
        String path="/Users/vikasbm/Library/Mobile Documents/com~apple~CloudDocs/user.txt";
        try (BufferedReader reader=new BufferedReader(new FileReader(path))){
            String line;
            while ((line=reader.readLine())!=null){
                words.add(line);
            }
            int v=rd.nextInt(0, words.size());
            return words.get(v);
        }catch (FileNotFoundException e){
            return "File not found";
        }catch (IOException e){
            return "something went wrong";
        }

    }