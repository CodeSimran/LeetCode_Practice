class Solution {
    public boolean repeatedSubstringPattern(String s) {
        StringBuilder sb = new StringBuilder();

        if(sb.append(s).append(s).deleteCharAt(0).deleteCharAt(sb.length()-1).toString().contains(s)) return true;
        return false;
    }
}