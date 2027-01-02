class Solution {
    public int trap(int[] h) {
        int n = h.length;
        int i=0,j=n-1,sum=0;
        int lmax=0,rmax=0;
        while(i<j){
        int s;
        if(h[i]<h[j]){
             s = Math.max(lmax,rmax)-h[i];
            lmax = Math.max(lmax,h[i]);
            
            i++;
        }else{
             s = Math.max(lmax,rmax)-h[j];
            rmax = Math.max(rmax,h[j]);
            j--;
        }
        if(s>0){
            sum+=s;
        }
        }
        return sum;
    }
}