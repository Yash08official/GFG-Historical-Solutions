import java.util.*;

class Twitter {

    // Stores a tweet and its posting time
    static class Tweet {
        int tweetId;
        long time;

        Tweet(int tweetId, long time) {
            this.tweetId = tweetId;
            this.time = time;
        }
    }

    // Stores a tweet along with its user's tweet-list index
    static class FeedItem {
        int userId;
        int index;
        Tweet tweet;

        FeedItem(int userId, int index, Tweet tweet) {
            this.userId = userId;
            this.index = index;
            this.tweet = tweet;
        }
    }

    // Stores tweets posted by each user
    HashMap<Integer, ArrayList<Tweet>> tweets;

    // Stores the users followed by each user
    HashMap<Integer, HashSet<Integer>> following;

    // Global timestamp
    long timestamp;

    // Initialize Twitter
    Twitter() {
        tweets = new HashMap<>();
        following = new HashMap<>();
        timestamp = 0;
    }

    // Post a new tweet
    void postTweet(int userId, int tweetId) {
        tweets.putIfAbsent(userId, new ArrayList<>());

        tweets.get(userId).add(new Tweet(tweetId, timestamp++));
    }

    // Retrieve the 10 most recent tweets
    ArrayList<Integer> getNewsFeed(int userId) {

        ArrayList<Integer> result = new ArrayList<>();

        // Max Heap: newest tweet comes first
        PriorityQueue<FeedItem> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(b.tweet.time, a.tweet.time)
        );

        // Include the user's own tweets
        HashSet<Integer> users = new HashSet<>();
        users.add(userId);

        // Include currently followed users
        if (following.containsKey(userId)) {
            users.addAll(following.get(userId));
        }

        // Add the latest tweet of each user to the heap
        for (int id : users) {

            ArrayList<Tweet> list = tweets.get(id);

            if (list != null && !list.isEmpty()) {
                int index = list.size() - 1;

                pq.add(new FeedItem(id, index, list.get(index)));
            }
        }

        // Get at most 10 most recent tweets
        while (!pq.isEmpty() && result.size() < 10) {

            FeedItem item = pq.poll();

            result.add(item.tweet.tweetId);

            // Add the previous tweet from the same user
            int previousIndex = item.index - 1;

            if (previousIndex >= 0) {

                ArrayList<Tweet> list = tweets.get(item.userId);

                pq.add(new FeedItem(
                    item.userId,
                    previousIndex,
                    list.get(previousIndex)
                ));
            }
        }

        return result;
    }

    // Follower follows a followee
    void follow(int followerId, int followeeId) {

        following.putIfAbsent(followerId, new HashSet<>());

        following.get(followerId).add(followeeId);
    }

    // Follower unfollows a followee
    void unfollow(int followerId, int followeeId) {

        if (following.containsKey(followerId)) {
            following.get(followerId).remove(followeeId);
        }
    }
}
