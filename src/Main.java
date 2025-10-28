@SuppressWarnings("SpellCheckingInspection") // i don't want to see all the "typos" - i don't care here
/*
 * 31 AUG 3311
 * Z2A-4
 * WE'VE BEEN ATTACKED!
 *
 * DECODING MESSAGE .... TORA CODEX PROTOCOL///
 * We were attacked by opportunist pirates while aiding Terri
 * on her 'little quest'. I fear this is our last message unless
 * we're rescued, but she asked us to encode her last
 * transmission in the hope you find this, Prof. Frank. It's just
 * a bunch of letters : kjmpk rppq omplozbk.
 * She said it's a two-stage encryption and to use our ship
 * as the key, whatever that means.
 * Good luck and don't be too annoyed with us next time you
 * see us in class!
 * - Alex
 */



public class Main {
    public static void main(String[] args) {
        final String input = "kjmpk rppq omplozbk"; // the original encrypted transmission message.
        final char[] alphabetChars = "abcdefghijklmnopqrstuvwxyz".toCharArray();
        final char[] reversedChars = "zyxwvutsrqponmlkjihgfedcba".toCharArray();
        final String[] words = input.split(" "); // split each word to its own String
        final String[] outputZ2A = new String[3]; // output from first stage of decoding
        final String[] output_4 = new String[3];

        /* Here's the plan:
         * The original message said "it's a two-stage encryption and to use our ship as the key"
         * The ship's name is, conveniently, Z2A-4
         * I think the two stages are Z2A and 4
         * So, first, we're gonna do the Z2A bit, then the +4 bit
         * Z2A meaning Z -> A, Y -> B, etc.
         */

        // the Z2A bit:
        for (int w = 0; w < words.length; w++) {
            String testStr = words[w];
            StringBuilder testOut = new StringBuilder();
            for (int character = 0; character < testStr.length(); character++) {
                char tempChar = testStr.charAt(character);
                for (int c = 0; c < reversedChars.length; c++) {
                    if (tempChar == reversedChars[c]) {
                        testOut.append(alphabetChars[c]);
                        break;
                    }
                }
            }
            outputZ2A[w] = testOut.toString();
        }

        // the +4 bit: (-4 didn't give anything legible)
        int count = 0;
        for (String word : outputZ2A) {
            char[] tempWordToCharArray = word.toCharArray();
            StringBuilder output = new StringBuilder();
            for (char c : tempWordToCharArray) {
                char plusFour;
                if (c + 4 > 122) {
                    c -= 26;
                }
                plusFour = (char) (c + 4);
                output.append(plusFour);
            }
            output_4[count++] = output.toString();
        }

        System.out.printf("%10s", "Original:");
        for (String word : words) {
            System.out.printf("%10s", word);
        }
        System.out.println();

        System.out.printf("%10s", "Z2A:");
        for (String word : outputZ2A) {
            System.out.printf("%10s", word);
        }
        System.out.println();

        System.out.printf("%10s", "+4:");
        for (String word : output_4) {
            System.out.printf("%10s", word);
        }
        System.out.println();
    }
}