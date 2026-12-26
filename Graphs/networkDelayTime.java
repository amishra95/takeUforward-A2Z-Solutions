class Solution {
   

   public int[] djk(int src, int n, List<List<int[]>> list){
    int[] dist = new int[n];
    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[src] = 0;
    
    PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
    heap.offer(new int[]{0, src});
    while(!heap.isEmpty()){
        int[] cur= heap.poll();
        int time = cur[0];
        int node = cur[1];

        if(time > dist[node]) continue;

    for(int[] edge : list.get(node)){
        int nei = edge[0];
        int w = edge[1];
        int newTime = time + w;

        if(newTime < dist[nei]){
            dist[nei] = newTime;
            heap.offer(new int[]{newTime, nei});
        }

    }

    }
    return dist;
   }
   
    public int networkDelayTime(int[][] times, int n, int k) {
        
        List<List<int[]>> list = new ArrayList<>();
        for(int i = 0; i < n; i++){
            list.add(new ArrayList<>());
        }
        
        for(int[] time: times){
            int u = time[0]-1;
            int v = time[1]-1;
            int w = time[2];
            list.get(u).add(new int[]{v,w});
        }
        int minTime[] = djk(k-1, n, list);
        int res = Integer.MIN_VALUE;

        for(int time : minTime){
            res = Math.max(res, time);
        }
        return (res == Integer.MAX_VALUE)?-1:res;
    }
}
