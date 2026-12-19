class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        findCombo(0,candidates,target,ans,new ArrayList<>());
        return ans;
    }

    public void findCombo(int idx, int[] arr, int target,List<List<Integer>> ans,List<Integer> seq){
        if(target == 0){
            ans.add(new ArrayList<>(seq));
            return;
        }

        for(int i = idx; i<arr.length; i++){
            if(i> idx && arr[i]==arr[i-1]) continue;
            if(arr[i]> target) continue;

            seq.add(arr[i]);
            findCombo(i+1, arr, target-arr[i],ans,seq);
            seq.remove(seq.size()-1);
        }
    }
}