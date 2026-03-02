import java.util.*;

public class OOPSBannerApp {

    // Static Inner Class
    static class CharacterPattern {
        private char character;
        private String[] pattern;

        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    public static void main(String[] args) {

        // Create Character Objects
        CharacterPattern O = new CharacterPattern('O', new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        });

        CharacterPattern P = new CharacterPattern('P', new String[]{
                "**** ",
                "*   *",
                "**** ",
                "*    ",
                "*    "
        });

        CharacterPattern S = new CharacterPattern('S', new String[]{
                " ****",
                "*    ",
                " *** ",
                "    *",
                "**** "
        });

        // Store in Map for easy retrieval
        Map<Character, CharacterPattern> patternMap = new HashMap<>();
        patternMap.put('O', O);
        patternMap.put('P', P);
        patternMap.put('S', S);

        String word = "OOPS";

        // Print Banner Row by Row
        for (int row = 0; row < 5; row++) {
            for (char ch : word.toCharArray()) {
                System.out.print(patternMap.get(ch).getPattern()[row] + "  ");
            }
            System.out.println();
        }
    }
}