package comp1110.lab8;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

/**
 * Boggle is a word-finding game: Die, with letters on each side, are
 * rolled and placed into a SIZE x SIZE grid (in this implementation,
 * SIZE == 4).  The goal of the game is then to find as many words as
 * possible in the grid of letters, subject to the rules that
 * consecutive letters in each word must be adjacent in the grid
 * (horizontally, vertically or diagonally) and that each word cannot
 * use the same die more than once. If you're not familiar with the
 * game, see https://en.wikipedia.org/wiki/Boggle, for example.
 *
 * Running this class will generate an instance of the game (a grid of
 * random letters) and run a search for all words that can be found in
 * it. What counts as a "word" is determined by a list of words, found
 * in `assets/dictionary.txt`.
 */
public class Boggle {
    final static int SIZE = 4;
    final static String[] dice = {"AJBBOO","AFFPSK","ANEAGE","APSHCO","QNUMHI","ZNHRLN","TDSTYI","TTWOOA","TLRYET","TUMIOC","EDVLRY","EDRLXI","EEGNHW","EIOTSS","ERHTWV","EENUSI"};
    public static final Set<String> dictionary = loadDictionary("assets/dictionary.txt");
    static final List<List<Integer>> neighbours = new ArrayList<>();

    final Random rand;

    // The letter grid is represented by the list `game`: it is indexed in
    // row-major order, top-to-bottom, left-to-right, i.e.:
    //    0 1 2 3 x
    // 0  0 1 2 3
    // 1  4 5 6 7
    // 2  8 9 ...
    // 3
    // y
    List<Character> game;

    static {
        for (int pos = 0; pos <= SIZE * SIZE; pos++) {
            var neighs = new ArrayList<Integer>();
            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    var x = (pos % SIZE) + i;
                    var y = (pos / SIZE) + j;
                    if (x >= 0 && x < SIZE && y >= 0 && y < SIZE) { // on the board
                        int neighbour = y * SIZE + x;
                        neighs.add(neighbour);
                    }
                }
            }
            neighbours.add(neighs);
        }
    }

    /**
     * Load in dictionary from file.
     * @param filename
     * @return
     */
    private static Set<String> loadDictionary(String filename) {
        // Could use List / ArrayList instead of Set / HashSet for dictionary.
        // However, given we will be doing many calls to `contains()`, we pick HashSet for its
        // constant time lookup performance.
        var dict = new HashSet<String>();
        try {
            var scan = new Scanner(new File(filename));
            while (scan.hasNext()) {
                var word = scan.next();
                if (word.length() >= 3) { // Boggle rules
                    dict.add(word.toUpperCase());
                }
            }
            System.out.println("Found " + dict.size() + " words in our dictionary");
        } catch (FileNotFoundException e){
            e.printStackTrace();
        }
        return dict;
    }

    public Boggle() {
        rand = new Random();
        shake();
    }

    @Override
    public String toString() {
        var string = new StringBuilder();
        for (int i = 0; i < game.size(); i++) {
            string.append(game.get(i));
            if ((i + 1) % SIZE == 0) {
                string.append(System.lineSeparator());
            } else {
                string.append(" ");
            }
        }
        return string.toString();
    }

    /**
     * Shake up the dice creating a new game
     */
    public void shake() {
        game = new ArrayList<>();
        var available = new ArrayList<String>(Arrays.asList(dice));
        for (var i = 0; i < SIZE * SIZE; i++) {
            var aDice = available.remove(rand.nextInt(available.size()));
            game.add(aDice.charAt(rand.nextInt(aDice.length())));
        }
    }

    void findWords(int node, String word, Set<Integer> visited, Set<String> words) {
        visited.add(node);
        word = word + game.get(node);
        if (dictionary.contains(word)) {
            words.add(word);
        }
        for (var neighbour : neighbours.get(node)) {
            if (!visited.contains(neighbour)) {
                findWords(neighbour, word, visited, words);
            }
        }
        visited.remove(node);
    }

    /**
     * @return list of all valid words in alphabetical order
     */
    public List<String> solve() {
        // We use a recursive depth-first search, treating the grid as graph
        var words = new HashSet<String>();
        var visited = new HashSet<Integer>();
        for (var node = 0; node < SIZE * SIZE; node++) {
            findWords(node, "", visited, words);
        }
        var wordList = new ArrayList<>(words);
        wordList.sort(null);
        return wordList;
    }

    public static boolean isAdjacent(int id1, int id2) {
        return neighbours.get(id1).contains(id2);
    }

    public static void main(String[] args) {
        var boggle = new Boggle();
        System.out.println(boggle);
        System.out.println(boggle.solve());
    }
}
