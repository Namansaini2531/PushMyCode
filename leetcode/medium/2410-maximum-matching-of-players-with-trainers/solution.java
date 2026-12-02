class Solution {
    public int matchPlayersAndTrainers(int[] players, int[] trainers) {
        Arrays.sort(players);
        Arrays.sort(trainers);

        int count = 0;

        for(int i = 0; i < trainers.length && count < players.length; i++){
            if(players[count] <= trainers[i]) count++;
        }
        
        return count;
    }
}