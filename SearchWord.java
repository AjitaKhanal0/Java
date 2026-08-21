import java.util.Scanner;

public class SearchWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine();

        System.out.println("Search word:");
        String wordSearch = sc.nextLine();

        System.out.println("Replacement word:");
        String wordReplace = sc.nextLine();

        if (sentence.contains(wordSearch)) {
            System.out.println("Sentence contains the search word; its first index is " + sentence.indexOf(wordSearch));
            System.out.println("After replacement: " + sentence.replace(wordSearch, wordReplace));
        } else {
            System.out.println("Word not found.");
        }

        
    }
}