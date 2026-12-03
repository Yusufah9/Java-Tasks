
public class isPalindrome {

    public boolean isPalindrome(String words) {
        int left = 0;
        int right = words.length() - 1;

        while (left < right) {
            char leftChar = words.charAt(left);
            char rightChar = words.charAt(right);

            if (!Character.isLetter(leftChar)) {
                left++;
            } else if (!Character.isLetter(rightChar)) {
                right--;
            } else {
                if (Character.toLowerCase(leftChar) != Character.toLowerCase(rightChar)) {
                    return false;
                }
                left++;
                right--;
            }
        }

        return true;
    }

}