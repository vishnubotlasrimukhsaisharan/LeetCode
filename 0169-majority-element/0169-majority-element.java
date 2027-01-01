class Solution {
    public int majorityElement(int[] nums) {
         Map<Integer,Integer> m = new HashMap<>();
        for(int x:nums){
            m.put(x,m.getOrDefault(x,0)+1);
        }
        int max=Integer.MIN_VALUE;
        int maxele=-1;
        for(int x:m.keySet()){
            if(max<m.get(x)){
                max = m.get(x);
                maxele = x;
            }
        }
        return maxele;
    }
    }
