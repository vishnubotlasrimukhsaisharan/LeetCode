class Solution {
    static boolean[] arr;
    static int pre[];
    static{
       arr = new boolean[5_000_001];
        Arrays.fill(arr,true);
        arr[0]=false;
        arr[1] = false;
        for(int i=2;i*i<arr.length;i++){
            if(arr[i]==true){
            for(int j=i*i;j<arr.length;j+=i){
                arr[j] = false;
            }
            }
        }
         pre = new int[arr.length];
        pre[0] = 0;
        for(int i=1;i<arr.length;i++){
            if(arr[i]==true)
            pre[i] = pre[i-1]+1;
            else
            pre[i] = pre[i-1];
        }
    }
    public int countPrimes(int n) {
        if(n==0) return 0;
     return pre[n-1];
    }
}