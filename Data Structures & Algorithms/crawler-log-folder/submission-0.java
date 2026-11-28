class Solution {
    public int minOperations(String[] logs) {
        
        int count = 0;
        for(String l:logs){
            if(l.equals("./")){
                continue;
            }
            if (l.equals("../")) {
                count = Math.max(0, count - 1);
            } else {
                count++;
            }
        }
        return count;
    }
}