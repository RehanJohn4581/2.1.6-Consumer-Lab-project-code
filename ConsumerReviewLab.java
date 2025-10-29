import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class ConsumerReviewLab {

    // ================================
    // Why this program:
    // This program compares public sentiment toward TikTok and YouTube
    // using positive and negative word values from text files.
    // It calculates total sentiment scores to determine which platform
    // people like more.
    //
    // Development process:
    // 1. Load sentiment values from text files.
    // 2. Store them in a HashMap.
    // 3. Process reviews from internet for TikTok and YouTube.
    // 4. Calculate the total sentiment score for each.
    // 5. Display the results and compare which is better.
    // ================================

    public static void main(String[] args) {
        // Program with main

        // Load sentiment dictionary (Two method calls)
        HashMap<String, Double> sentiment = new HashMap<>();
        sentiment.putAll(loadSentimentFile("positiveAdjectives.txt"));
        sentiment.putAll(loadSentimentFile("negativeAdjectives.txt"));

        // Example input:
        String tiktokReviews =
                "TikTok is amazing fun and entertaining. " +
                "Love how fast videos go viral. " +
                "Comments can be annoying sometimes. " +
                "Great for creative people. " +
                "Cringe content appears sometimes. " +
                "Good for quick laughs. " +
                "Hate when the app is glitchy. " +
                "Fun dances and cool challenges. " +
                "Entertaining but sometimes boring trends repeat. " +
                "Creative edits and great music choices. " +
                "Fast algorithm but annoying ads. " +
                "Amazing reach for new creators. " +
                "Good community but some cringe comments. " +
                "Fun but terrible moderation at times. " +
                "Love how entertaining short videos are. " +
                "Great potential but can be frustrating. " +
                "Fast growth but bad privacy concerns. " +
                "Cool features but glitchy updates. " +
                "Creative content everywhere. " +
                "Love the good editing tools. ";

        String youtubeReviews =
                "YouTube is helpful and great for learning. " +
                "Slow growth for new creators. " +
                "Amazing long content variety. " +
                "Annoying ads make watching boring sometimes. " +
                "Creative channels that are super helpful. " +
                "Love educational videos. " +
                "Comments can be terrible. " +
                "Good search tools and fun communities. " +
                "Slow recommendations get frustrating. " +
                "Great and helpful tutorials. " +
                "Entertaining creators but annoying copyright issues. " +
                "Love movie clips and music videos. " +
                "Bad monetization for small creators. " +
                "Good and creative animations. " +
                "Boring content appears on home page. " +
                "Amazing documentaries and cool creators. " +
                "Hate glitchy live streams. " +
                "Helpful and great reviews on tech. " +
                "Terrible ads but entertaining videos. " +
                "Good for long relaxing content. ";

        // Calculate sentiment (Two method calls)
        double tiktokTotal = calculateSentiment(tiktokReviews, sentiment);
        double youtubeTotal = calculateSentiment(youtubeReviews, sentiment);

        // Example output:
        System.out.println("------- Sentiment Results -------");
        System.out.println("TikTok Review: \n" + tiktokReviews);
        System.out.println("YouTube Review: \n" + youtubeReviews);
        System.out.println("TikTok score: " + tiktokTotal);
        System.out.println("YouTube score: " + youtubeTotal);

        // Nested or compound boolean example
        if ((tiktokTotal > youtubeTotal) && (tiktokTotal - youtubeTotal > 0.5)) {
            System.out.println("People generally like TikTok more.");
        } else if (youtubeTotal > tiktokTotal) {
            System.out.println("People generally like YouTube more.");
        } else {
            System.out.println("People feel equally about both platforms.");
        }

        // Describes another way / shows code another way:
        // Equivalent logic using ternary operator:
        // String result = (tiktokTotal > youtubeTotal) ? "TikTok" :
        //                 (youtubeTotal > tiktokTotal) ? "YouTube" : "Both";
        // System.out.println("People like " + result + " more.");
    }

    // Method with (param) & Explain method(param)
    // Reads a CSV-like file where each line contains a word and a sentiment value.
    // Returns a HashMap of <word, sentimentValue>.
    public static HashMap<String, Double> loadSentimentFile(String fileName) {
        HashMap<String, Double> map = new HashMap<>();
        try {
            Scanner sc = new Scanner(new File(fileName));
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim().toLowerCase();

                // Skip empty lines or headers
                if (line.isEmpty() || line.startsWith("word")) continue;

                // Split by comma (Two String methods: split, trim)
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    String word = parts[0].trim();
                    try {
                        double value = Double.parseDouble(parts[1].trim());
                        map.put(word, value);
                    } catch (NumberFormatException e) {
                        // skip invalid lines
                    }
                }
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("Missing file: " + fileName);
        }
        System.out.println("Loaded " + map.size() + " sentiment words from " + fileName);
        return map;
    }

    // Method with (param)
    // Calculates the total sentiment value of all known words in the text.
    // Uses iteration code to go through every word and add up its value.
    public static double calculateSentiment(String text, HashMap<String, Double> sentiment) {
        double total = 0;

        // Two String methods: toLowerCase() and split()
        String[] words = text.toLowerCase().split("[^a-z]+");

        // Iteration code: for-each loop to process each word
        for (String word : words) {
            // Compound boolean to check multiple conditions
            if (sentiment.containsKey(word) && sentiment.get(word) != 0) {
                total += sentiment.get(word);
            }
        }

        // Describes iteration:
        // Each word is checked against the sentiment dictionary.
        // If it exists, its value is added to the total score.

        // Show equivalent code another way:
        // Same iteration using while loop:
        // int i = 0;
        // while (i < words.length) {
        //     String w = words[i];
        //     if (sentiment.containsKey(w)) total += sentiment.get(w);
        //     i++;
        // }

        return total;
    }
}
