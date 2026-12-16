
import java.util.Arrays;
import java.util.Comparator;

public class LeaderboardTieBreaker {

    static void rankPlayers(String[] players, int[] scores) {

        if (players.length != scores.length) {
            throw new IllegalArgumentException(
                "Players and scores must have equal length"
            );
        }

        // Create index array
        Integer[] indexes = new Integer[players.length];

        for (int i = 0; i < indexes.length; i++) {
            indexes[i] = i;
        }

        // Sort indexes based on scores and player names
        Arrays.sort(indexes, new Comparator<Integer>() {

            public int compare(Integer a, Integer b) {

                // Descending score
                int scoreCompare =
                    Integer.compare(scores[b], scores[a]);

                if (scoreCompare != 0) {
                    return scoreCompare;
                }

                // Alphabetical order ignoring uppercase/lowercase
                return players[a].compareToIgnoreCase(players[b]);
            }
        });

        // Create sorted player array
        String[] sortedPlayers = new String[players.length];

        for (int i = 0; i < indexes.length; i++) {
            sortedPlayers[i] = players[indexes[i]];
        }

        // Update original players array
        System.arraycopy(sortedPlayers, 0,
                         players, 0, players.length);
    }

    public static void main(String[] args) {

        String[] players = {
            "zara", "Anu", "bella", "anu", "Chris"
        };

        int[] scores = {90, 95, 90, 95, 80};

        System.out.println("Before Sorting:");
        System.out.println(Arrays.toString(players));

        rankPlayers(players, scores);

        System.out.println("\nAfter Sorting:");
        System.out.println(Arrays.toString(players));

        System.out.println("\nScores (Unchanged):");
        System.out.println(Arrays.toString(scores));
    }
}
