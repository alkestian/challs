package dictAttack;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class DictAttack {
    public void main() {
        String userPass = getPassword();
        ArrayList<String> wordList = getWordList();
        if (!wordList.isEmpty()) {
            if (wordList.contains(userPass)) {
                System.out.println("Passwords match! You're in trouble!");
            } else {
                System.out.println("Passwords don't match. Adding your password to the list, good luck :)");
            }
        }
    }

    public String getPassword() {
        String userPassword;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("Please enter your password:");
            userPassword = scanner.nextLine();
        } while (userPassword.isEmpty());

        return userPassword;
    }

    public ArrayList<String> getWordList() {
        ArrayList<String> wordList = new ArrayList<>();
        File file = new File("src/rockyou.txt");
        if (!file.exists()) {
            System.out.println("File does not exist");
            return wordList;
        }
        try {
            FileReader reader = new FileReader(file);
            BufferedReader buf = new BufferedReader(reader);
            String line;
            while ((line = buf.readLine()) != null) {
                wordList.add(line.trim());
            }
            reader.close();
            buf.close();
        } catch (IOException e) {
            System.out.println("Problem getting file");
        }

        return wordList;
    }
}
