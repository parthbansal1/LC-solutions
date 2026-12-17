class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for(int num:arr){
            if(k>0){
                minHeap.offer(num);
                k--;
            }
            else if(Math.abs(minHeap.peek()-x)>Math.abs(x-num)){
                minHeap.poll();
                minHeap.offer(num);
            }
        }
        List<Integer> result = new ArrayList<>();
        while(minHeap.size()>0){
            result.add(minHeap.poll());
        }
        return result;
    }
}