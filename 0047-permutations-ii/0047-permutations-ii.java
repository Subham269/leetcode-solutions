class Solution {
    List<List<Integer>> fin = new ArrayList<>();
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        combi(new ArrayList<>(),nums,new boolean[nums.length]);
        return fin;
    }
    public void combi(List<Integer> list,int[] nums,boolean[] used)
    {
        if(list.size()==nums.length)
        {
            fin.add(new ArrayList<>(list));
            return;
        }
        else
        {
            for(int i=0;i<nums.length;i++)
            {
                if(used[i])
                continue;
                else if(i>0&&nums[i]==nums[i-1]&&!used[i-1])
                continue;
                else
                {
                    list.add(nums[i]);
                    used[i]=true;
                    combi(list,nums,used);
                    list.remove(list.size()-1);
                    used[i]=false;
                }
            }
        }
    }
}