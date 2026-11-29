class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        TreeMap<Integer,Integer> map = new TreeMap<>();

      for(int[] arr : nums1){
        map.put(arr[0],map.getOrDefault(arr[0], 0)+arr[1]);
      }
    
        for(int[] arr : nums2){
             map.put(arr[0],map.getOrDefault(arr[0], 0)+arr[1]);
        }

int[][] res = new int[map.size()][2];
 int index=0;

 for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            res[index][0] = entry.getKey();
            res[index][1] = entry.getValue();
            index++;
        }
    
    return res;
}
}