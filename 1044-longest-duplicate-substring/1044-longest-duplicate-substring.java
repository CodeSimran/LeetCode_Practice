class Solution {
    static final long MOD1=1_000_000_007;
    static final long MOD2=1_000_000_009;
    static final long Base=31;
    static long[]pow1;
    static long[]pow2;
    static long[]prefix1;
    static long[]prefix2;
    public String longestDupSubstring(String s) {
        int n=s.length();
        build(s);
        int lo=1;
        int high=n-1;
        int ans=0;
        int bestlen=0;
        int bestIdx=-1;
        while(lo<=high){
              int mid=lo+(high-lo)/2;
              int idx=check(s,mid);
              if(idx!=-1){
                bestlen=mid;
                bestIdx=idx;
                lo=mid+1;
              }
              else{
                high=mid-1;
              }
        }
        return bestIdx==-1?"":s.substring(bestIdx,bestIdx+bestlen);
    }
    public static void build(String s){
        int n=s.length();
        pow1=new long[n+1];
        pow2=new long[n+1];
        prefix1=new long[n+1];
        prefix2=new long[n+1];
        pow1[0]=1;
        pow2[0]=1;
        for(int i=0;i<n;i++){
            long p=s.charAt(i)+1;
            pow1[i+1]=(pow1[i]*Base)%MOD1;
            pow2[i+1]=(pow2[i]*Base)%MOD2;
            prefix1[i+1]=(prefix1[i]*Base+p)%MOD1;
            prefix2[i+1]=(prefix2[i]*Base+p)%MOD2;
        }
    }
    public static long getHash(long[]pow,long[]prefix,int l,int r,long MOD){
        long hash=(prefix[r+1]-prefix[l]*pow[r-l+1]%MOD+MOD)%MOD;
        return hash;
    }
    public static int check(String s,int len){
        HashSet<String>set=new HashSet<>();
        for(int i=0;i+len<=s.length();i++){
           long hash1=getHash(pow1,prefix1,i,i+len-1,MOD1);
           long hash2=getHash(pow2,prefix2,i,i+len-1,MOD2);
           String key=hash1+"#"+hash2;
           if(set.contains(key)){
            return i;
           }
           set.add(key);
        }
        return -1;
    }
}