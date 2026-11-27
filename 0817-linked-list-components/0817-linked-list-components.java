import java.util.HashSet;
import java.util.Set;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int numComponents(ListNode head, int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }

        int components = 0;
        boolean inComponent = false;

        ListNode curr = head;
        while (curr != null) {
            if (numSet.contains(curr.val)) {
                // Start of a new consecutive run inside nums
                if (!inComponent) {
                    components++;
                    inComponent = true;
                }
            } else {
                // Gap in the sequence; next matching node starts a new component
                inComponent = false;
            }
            curr = curr.next;
        }

        return components;
    }
}