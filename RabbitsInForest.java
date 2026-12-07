class RabbitsInForest{
    public int numRabbits(int[] answers) {
        int[] rabbit=new int[1001];
        for(int r:answers)
        rabbit[r]++;
        int total=0;
        for(int i=0;i<rabbit.length;i++){
        if(rabbit[i]==0)
        continue;
        int size=i+1;
        int groups=(rabbit[i]+size-1)/size;
        total+=size*groups;
        }
        return total;
    }
}