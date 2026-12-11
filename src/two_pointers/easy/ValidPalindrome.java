package two_pointers.easy;

import java.util.HashSet;
import java.util.Set;

public class ValidPalindrome {

    public boolean isPalindrome(String s) {

        Set<Character> valid = new HashSet<>();
        int j = s.length()-1;

        for (char c = 'A'; c <= 'Z'; c++) { //need to include end character so use =
            valid.add(c);
        }

        for (char c = 'a'; c <= 'z'; c++) {
            valid.add(c);
        }

        for (char c = '0'; c <= '9'; c++) {
            valid.add(c);
        }


        for (int i = 0; i < s.length(); i++) {

            if (!valid.contains(s.charAt(i))) {
                while (!valid.contains(s.charAt(i))) {
                    i++;
                    if (i >= s.length()) {return true;}
                }
            }

            if (!valid.contains(s.charAt(j))) {
                while (!valid.contains(s.charAt(j))) {
                    j--;
                    if (j <= 0) {return true;}
                }
            }

            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) {return false;}

            if (j == i) {return true;}

            j--;

        }

        return true;

    }

}
