class Solution {
    public int findMaximumXOR(int[] nums) {
        int max = 0;
        int mask = 0;

        for (int i = 30; i >= 0; i--) {
            mask |= (1 << i); //we're checking all the bits going from the highest 

            Set<Integer> set = new HashSet<>();

            for (int num : nums) {
                set.add(num & mask); //adding the prefixes based on the mask
            }

            int candidate = max | (1 << i); //after finding max 1000, let's try 1100

            for (int prefix : set) {
                if (set.contains(prefix ^ candidate)) { // p xor q = a <=> a xor q = p
                    //checking if xoring can set at least one higher bit
                    max = candidate;
                    break;
                }
            }        
        }

        return max;
    }
}