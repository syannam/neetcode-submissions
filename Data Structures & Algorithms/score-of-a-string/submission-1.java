class Solution {
    public int scoreOfString(String s) {

        int sum = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            sum += absoulute(s.charAt(i) - s.charAt(i + 1));
        }
        return sum;
    }

    static int absoulute(int number){
        return  (number < 0 ? -number : number);
    }
}