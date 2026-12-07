class Solution {
    public int minMeetingRooms(int[][] intervals) {
        int count = 1;
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int[] arr : intervals){
            if(!pq.isEmpty() && pq.peek() <= arr[0]){
                pq.poll();
            }
            pq.offer(arr[1]);
        }

       return pq.size();


    }
}
