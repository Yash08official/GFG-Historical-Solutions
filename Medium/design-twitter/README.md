# Design Twitter

**Difficulty:** `Medium`  
**Official GFG Problem URL:** [https://www.geeksforgeeks.org/problems/design-twitter/1](https://www.geeksforgeeks.org/problems/design-twitter/1)  
**Problem ID:** `706593`  
**Slug:** `design-twitter`  
**Accepted Submission Date:** `2026-11-30 10:59:24`  

---

## Problem Statement

Implement a class Twitter that supports the following operations:

postTweet(userId, tweetId): Post a new tweet with ID tweetId by user userId.getNewsFeed(userId): Return the 10 most recent tweet IDs posted by user userId and all users they currently follow, arranged from most recent to least recent. If fewer than 10 tweets are available, return all available tweets.follow(followerId, followeeId): Make user followerId follow user followeeId. Following is a one-way relationship.unfollow(followerId, followeeId): Make user followerId unfollow user followeeId. After unfollowing, tweets posted by followeeId, including previously posted tweets, should no longer appear in the news feed of followerId.There will be a sequence of q queries represented in numeric form:

Type 1: [1, userId, tweetId] - Call postTweet(userId, tweetId).Type 2: [2, userId] - Call getNewsFeed(userId).Type 3: [3, followerId, followeeId] - Call follow(followerId, followeeId).Type 4: [4, followerId, followeeId] - Call unfollow(followerId, followeeId).The driver code will process the queries, call the corresponding functions, and print the outputs of getNewsFeed() operations. You only need to implement the constructor and the above four functions in the Twitter class.

Examples:

```
Input: queries[][] = [[1, 1, 5], [2, 1], [3, 1, 2], [1, 2, 6], [2, 1], [4, 1, 2], [2, 1]]
Output: [[5], [6, 5], [5]]
Explanation: 
postTweet(1, 5): User 1 posts a tweet with ID 5.
getNewsFeed(1): Returns [5] because user 1 has posted one tweet.
follow(1, 2): User 1 starts following user 2.
postTweet(2, 6): User 2 posts a tweet with ID 6.
getNewsFeed(1): Returns [6, 5] because the feed contains tweets posted by user 1 and user 2, arranged from most recent to least recent.
unfollow(1, 2): User 1 unfollows user 2.
getNewsFeed(1): Returns [5] because user 2's previously posted tweets are no longer visible in user 1's feed.
```

```
Input: queries[][] = [[3, 1, 2], [1, 1, 3], [2, 2]]
Output: [[]]
Explanation:
follow(1, 2): User 1 starts following user 2.
postTweet(1, 3): User 1 posts a tweet with ID 3.
getNewsFeed(2): Returns an empty list because user 2 has not posted any tweets and does not follow user 1. Following is a one-way relationship.
```
Constraints:

1 <= no. of queries <= 1000
1 <= studentId, noteId, followerId, followeeId <= 105

---

## Solution & Approach

### Approach Explanation

Hash Maps with Min/Max Priority Queue (K-way Merge):
1. Maintain a map of user to chronological tweet history (`tweets`) and a map of follower to followed user sets (`following`).
2. Track a monotonic global timestamp to preserve strict chronological ordering across tweets.
3. For `getNewsFeed(userId)`: collect the user and all followed users.
4. Use a PriorityQueue (Max-Heap by timestamp) to perform a k-way merge of the latest tweet from each relevant user's list.
5. Extract the top tweet, record its ID, and push the previous tweet from the same user into the heap until 10 tweets are retrieved or the heap is empty.

### Complexity Analysis
- **Time Complexity:**
  - `postTweet`: O(1)
  - `getNewsFeed`: O(F + 10 * log F), where F is the number of followed users
  - `follow`: O(1)
  - `unfollow`: O(1)
- **Auxiliary Space:** O(U + T), where U is total users and T is total tweets

---

## Source Code

```java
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
```
