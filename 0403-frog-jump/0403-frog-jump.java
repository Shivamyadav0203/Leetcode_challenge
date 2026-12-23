class Solution {
    public boolean canCross(int[] stones) {
        int n=stones.length;
        if(stones[1]!=1){
            return false;
        }
        boolean arr[][]=new boolean[n][n+1];
        arr[0][0]=true;
        for(int i=0;i<n;i++){
            for(int k=0;k<=n;k++){
                if(arr[i][k]){
                    for(int jump=k-1;jump<=k+1;jump++){
                        if(jump>0){
                            int next=stones[i]+jump;
                            for(int j=i+1;j<n;j++){
                                if(stones[j]==next){
                                    arr[j][jump]=true;
                                    break;
                                }
                            }
                        }

                    }
                }
            }

        }
        for(int k=0;k<=n;k++){
            if(arr[n-1][k]){
                return true;
            }
        }
        return false;
    }
}