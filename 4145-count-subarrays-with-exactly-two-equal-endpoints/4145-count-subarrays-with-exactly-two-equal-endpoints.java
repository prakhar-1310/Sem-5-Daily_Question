class Solution {
    public int countSubarrays(int[] nums) {
        HashSet<Integer>set = new HashSet<>();

        int sum=0;

        for(int i : nums){
            if(set.contains(i)){
                sum++;
            }

            set.add(i);
        }

        return sum;
    }
}