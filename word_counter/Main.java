import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine();

        System.out.println("Enter n:");
        int n = sc.nextInt();
        
        String[] words = sentence.split(" ");

        String w = word_Counter(words, n);

        System.out.println("Result of the task: ");
        System.out.println(w);

        sc.close();
    }

    public static String word_Counter(String[] words, int n){
        Map<String,Integer> wordCounter = new HashMap<>();

        for(String word: words){
            word = word.trim().toLowerCase();
            if(!word.isEmpty()){
                wordCounter.put(word, wordCounter.getOrDefault(word, 0)+1);
            }
        }

        StringBuilder res = new StringBuilder();

        for(Map.Entry<String,Integer> val: wordCounter.entrySet()){
            if(val.getValue() == n){
                if(res.length() > 0) res.append(", "); 
                res.append(val.getKey());
            }
        }

        return res.toString();
    }
}