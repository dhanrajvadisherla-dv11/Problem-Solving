class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        
        int n = k;
        for(int i = 0;i<arr.length;i++)
        {
            map.put(arr[i],map.getOrDefault(arr[i], 0) + 1);
        }
        String ans ="";
        for(int i = 0;i<arr.length;i++)
        {
            if(map.get(arr[i]) == 1)
            {
                n--;
                if(n == 0)
                {
                    ans = arr[i];
                }
            }
        }
        return ans;
    }
}