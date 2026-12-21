class Solution {
    public String getPermutation(int n, int k) {
        ArrayList<Integer> nums = new ArrayList<>();
        for(int i=0;i<n;i++){
            nums.add(i+1);
        }
        int f = 1;
        String ans = "";
        for(int i=1;i<n;i++){
            f=f*i;
        }
        k=k-1;
        while(nums.size() > 0){
            ans += nums.get(k/f);
            nums.remove(k/f);
            if(nums.isEmpty()){
                break;
            }
            k=k%f;
            f=f/nums.size();
        }
        return ans;
    }
}