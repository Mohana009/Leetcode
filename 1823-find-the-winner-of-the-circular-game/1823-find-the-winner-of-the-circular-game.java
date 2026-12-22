class Solution {
    public int findTheWinner(int n, int k) {
        ArrayList<Integer> frnds = new ArrayList<>();
        for(int i = 1; i <= n; i++){
            frnds.add(i);
        }
        int index = 0;
        while(frnds.size() > 1){
            index = (index + k - 1) % frnds.size();
            frnds.remove(index);
        }
        return frnds.get(0);
    }
}