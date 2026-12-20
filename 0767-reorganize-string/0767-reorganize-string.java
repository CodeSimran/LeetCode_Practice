class Solution {
    public String reorganizeString(String s) {
        if (s == null) return "";

        int[] stringFreq = new int[26];
        for (int i = 0; i < s.length(); i++)
            stringFreq[s.charAt(i) - 'a'] += 1;

        int lastChar = -1;
        int charToBePlaced = s.length();
        StringBuilder res = new StringBuilder();

        while (charToBePlaced > 0) {
            int best = -1;
            for (int i = 0; i < 26; i++) {
                if (i == lastChar || stringFreq[i] == 0) continue;
                if (best == -1 || stringFreq[i] > stringFreq[best]) best = i;
            }

            if (best == -1) return "";

            res.append((char) ('a' + best));
            stringFreq[best]--;
            lastChar = best;
            charToBePlaced--;
        }

        return res.toString();
    }
}