public class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < m; i++) {
            pq.offer(nums1[i]);
        }
        for (int j = 0; j < n; j++) {
            pq.offer(nums2[j]);
        }

        int idx = 0;
        while (!pq.isEmpty()) {
            nums1[idx++] = pq.poll();
        }
    }
}