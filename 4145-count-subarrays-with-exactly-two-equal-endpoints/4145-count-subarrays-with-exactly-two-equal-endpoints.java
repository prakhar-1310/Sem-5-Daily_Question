class Solution {
    public int countSubarrays(int[] nums) {
        HashMap<Integer, Integer>map = new HashMap<>();

        for(int i : nums){
            if(!map.containsKey(i)){
                map.put(i, 0);
            }

            map.put(i,map.get(i)+1);
        }

        int sum=0;

        for(int i : map.values()){
            sum+=i-1;
        }

        return sum;
    }
}