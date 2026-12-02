class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> deadSet = new HashSet<>(Arrays.asList(deadends));

        // Edge Cases
        if (target.equals("0000")) return 0;
        if (deadSet.contains("0000") || deadSet.contains(target)) return -1;

        // Queue holds pairs of: {current combination, move count}
        Queue<Pair> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();

        queue.offer(new Pair("0000", 0));
        visited.add("0000");

        while (!queue.isEmpty()) {
            Pair pair = queue.poll();
            String currLock = pair.lock;
            int currMoveCnt = pair.moveCnt;

            if (currLock.equals(target)) {
                return currMoveCnt;
            }

            // Generate all 8 possible next combinations
            for (int i = 0; i < 4; i++) {
                char[] lockArr = currLock.toCharArray();
                char originalChar = lockArr[i];

                // Option A: Rotate wheel forward (+1)
                char forward = (originalChar == '9') ? '0' : (char) (originalChar + 1);
                lockArr[i] = forward;
                String nextForward = new String(lockArr);
                if (!deadSet.contains(nextForward) && !visited.contains(nextForward)) {
                    visited.add(nextForward);
                    queue.offer(new Pair(nextForward, currMoveCnt + 1));
                }

                // Option B: Rotate wheel backward (-1)
                char backward = (originalChar == '0') ? '9' : (char) (originalChar - 1);
                lockArr[i] = backward;
                String nextBackward = new String(lockArr);
                if (!deadSet.contains(nextBackward) && !visited.contains(nextBackward)) {
                    visited.add(nextBackward);
                    queue.offer(new Pair(nextBackward, currMoveCnt + 1));
                }
            }
        }

        return -1;
    }

    private static class Pair {
        String lock;
        int moveCnt;

        public Pair(String lock, int moveCnt) {
            this.lock = lock;
            this.moveCnt = moveCnt;
        }
    }
}