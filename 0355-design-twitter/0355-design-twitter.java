
import java.util.*;

class Twitter {

    // Represents an individual tweet.
    class Tweet {
        int userId;
        int tweetId;
        Tweet next;

        Tweet(int userId, int tweetId) {
            this.userId = userId;
            this.tweetId = tweetId;
            this.next = null;
        }
    }

    // Stores the users followed by each user.
    Map<Integer, Set<Integer>> following;

    // Dummy head of the global tweet linked list.
    // latest.next always points to the newest tweet.
    Tweet latest;

    public Twitter() {
        following = new HashMap<>();

        // Initialize the dummy node.
        latest = new Tweet(-1, -1);
    }

    public void postTweet(int userId, int tweetId) {

        // Initialize the user's following set if it doesn't exist.
        if (!following.containsKey(userId)) {
            following.put(userId, new HashSet<>());
        }

        // A user should always be able to see their own tweets.
        following.get(userId).add(userId);

        // Insert the new tweet at the beginning of the linked list.
        // This maintains tweets in newest-first order.
        Tweet tweet = new Tweet(userId, tweetId);

        tweet.next = latest.next;
        latest.next = tweet;
    }

    public List<Integer> getNewsFeed(int userId) {

        List<Integer> ans = new ArrayList<>();

        // Get all users whose tweets should appear in the feed.
        Set<Integer> iFollow = following.get(userId);

        // If the user doesn't exist, return an empty feed.
        if (iFollow == null) return ans;

        // Start traversing from the newest tweet.
        Tweet tmp = latest.next;

        // Collect at most 10 relevant tweets.
        while (tmp != null) {

            // Include tweets posted by the user or their followees.
            if (iFollow.contains(tmp.userId)) {
                ans.add(tmp.tweetId);
            }

            // Stop after collecting 10 tweets.
            if (ans.size() == 10) break;

            tmp = tmp.next;
        }

        return ans;
    }

    public void follow(int followerId, int followeeId) {

        // Initialize the follower's set if it doesn't exist.
        if (!following.containsKey(followerId)) {
            following.put(followerId, new HashSet<>());
        }

        // Add the followee to the follower's following list.
        following.get(followerId).add(followeeId);

        // Ensure the follower can always see their own tweets.
        following.get(followerId).add(followerId);
    }

    public void unfollow(int followerId, int followeeId) {

        // A user cannot unfollow themselves.
        if (followerId == followeeId) return;

        // If the follower doesn't exist, there is nothing to remove.
        if (!following.containsKey(followerId)) {
            return;
        }

        // Remove the followee from the following list.
        following.get(followerId).remove(followeeId);
    }
}

/**
 * Your Twitter object will be instantiated and called as such:
 * Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId);
 * List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId);
 * obj.unfollow(followerId,followeeId);
 */