class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer> ans=new ArrayList<>();
        for(int num=left;num<=right;num++){
            if(IsSelfDividing(num)){
                ans.add(num);
            }
        }
        return ans;

    }
    public boolean IsSelfDividing(int num){
        int n=num;
        while(n!=0){
            int rem=n%10;
            if(rem==0||num%rem!=0){
                return false;
            }
            n=n/10;
        }
        return true;
    }
}