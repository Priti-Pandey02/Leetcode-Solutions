class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();

        for(int num:nums1){
            set.add(num);
        }

        HashSet<Integer> finalset = new HashSet<>();

        for(int num:nums2){
            if(set.contains(num)) finalset.add(num);
        }
        int[] arr = new int[finalset.size()];
        int i=0;
        for(int num:finalset){
            arr[i]=num;
            i++;
        }
        return arr;
    }
}