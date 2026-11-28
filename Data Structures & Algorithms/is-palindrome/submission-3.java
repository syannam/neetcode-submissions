public class Solution {
    public boolean isPalindrome(String s) {
        char[] stringChar = s.toCharArray();
        int i = 0, j = stringChar.length-1;
        while(i<j) {
            while(i<j && !alphaNum(stringChar[i])) {
                i++;
            }
            while(j>i && !alphaNum(stringChar[j])) {
                j--;
            }
            if(Character.toLowerCase(stringChar[i]) != Character.toLowerCase(stringChar[j])){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public boolean alphaNum(char c) {
        return (c >= 'A' && c <= 'Z' ||
                c >= 'a' && c <= 'z' ||
                c >= '0' && c <= '9');
    }
}