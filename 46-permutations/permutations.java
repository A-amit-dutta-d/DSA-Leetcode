class Solution {

    public void solve(int[] arr,List<Integer> ds,boolean[] freq,List<List<Integer>> ans){
        if(ds.size() == arr.length){
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i = 0;i<arr.length;i++){
            if(!freq[i]){
                freq[i] = true;
                ds.add(arr[i]);
                solve(arr,ds,freq,ans);
                freq[i] = false;
                ds.removeLast();
            }
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        boolean[] freq = new boolean[nums.length];
        List<Integer> ds = new ArrayList<>();
        solve(nums,ds,freq,ans);
        return ans;
    }
}