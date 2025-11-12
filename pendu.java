import java.util.Scanner;

public class pendu {

    public static String[] list = {
            "salut", "age", "camion", "tortue", "papier"
    };

    public static String randomWord(String[] list) {
        java.util.Random random = new java.util.Random();
        int randomWord = random.nextInt(list.length);
        String word = list[randomWord];
        System.out.println(word);
        return word;
    };

    public static String[] splitRandomWord(String word) {
        String[] wordSplit = word.split("");
        for (int i = 0; i < word.length(); i++) {
            System.out.println(wordSplit[i]);
        }
        return wordSplit;
    };

    public static char userLetter() {
        Scanner myObj = new Scanner(System.in);
        System.out.println("Enter a letter");
        char letter = myObj.next(".").charAt(0);
        System.out.println("User letter is : " + letter);
        myObj.close();
        return letter;
    }

    public static boolean letterInWord(char userLetter, String[] splitRandomWord) {
        for (int i = 0; i < splitRandomWord.length; i++) {
            String letterTest = splitRandomWord[i];
            char charLetter = letterTest.charAt(0);
            if (charLetter == userLetter) {
                System.out.println("Bravo, il y a bien la lettre" + userLetter + "!");
                return true;
            }
        }
        System.out.println("Noooon, il n'y a pas la lettre" + userLetter + "!");
        return false;
    }

    public static void main(String[] args) {
        String[] wordRandomSplit = splitRandomWord(randomWord(list));
        int nbLetter = wordRandomSplit.length;
        String trueLetters = "";
        int life = 7;
        while (life != 0 || trueLetters.length() != nbLetter) {
            System.out.println("Le mot que tu cherches contient " + nbLetter + " lettres");
            System.out.println("Tu as trouvé " + trueLetters + " lettres");
            char inputUser = userLetter();
            if (letterInWord(inputUser, wordRandomSplit) == true) {
                trueLetters += inputUser;
            } else {
                life -= 1;
                System.out.println("Il te reste " + life + " vies");
            }

        }

    }

}