// Floyd's Cycle Detection Algorithm - Slow and Fast pointer
/**
Think about two people running on a circular track.
- One person walks slowly.
- Another person runs twice as fast.
If the track is circular, eventually the faster person will catch up with the slower person.
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null)
        {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) 
            {
                return true;
            }
        }
        return false;
    }
}