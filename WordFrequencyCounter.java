import java.util.HashMap;
import java.util.Map;

public class WordFrequencyCounter {
    public static void main(String[] args) {
        String text = "This is me Linda Subedi. I am currently purusing my bachelor degree in" +
                    " Bachelor in Computer Science here at Kathmandu Model College. This is me Linda " +
                    "Subedi. I am currently purusing my bachelor degree in Bachelor in " +
                    "Computer Science here at Kathmandu Model College. " +
                    "I am not just a Student I am a Learner.";
            String[] words = text.toLowerCase().split("\\W+");

            Map<String,Integer> wordCounts = new HashMap<>();
        for (String word : words) {
            if (wordCounts.containsKey(word)) {
                wordCounts.put(word, wordCounts.get(word) + 1);
            } else {
                wordCounts.put(word, 1);
            }
        }
        for (Map.Entry<String, Integer> entry : wordCounts.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        }
    }

