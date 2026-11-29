class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int n=nums.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,1);
        int prefix=0;
        int cnt=0;
       for(int num:nums){
        prefix+=num;
        int find=((prefix%k)+k)%k;
        cnt+=map.getOrDefault(find,0);
        map.put(find,map.getOrDefault(find,0)+1);
       }
       return cnt;
    }
}
