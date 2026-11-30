class MyHashMap {
    static class Pair{
        int key;
        int value;
        Pair(int key, int value){
            this.key=key;
            this.value=value;
        }
    }
    public List<Pair> [] buckets;
    public static final int N = 100000;
    public MyHashMap() {
        buckets = new List[N];
        for(int i = 0; i < N; i++){
            buckets[i] = new ArrayList<>();
        }
    }
    
    public void put(int key, int value) {
        int hash = key%N;
         for(int i = 0; i < buckets[hash].size(); i++){
                if(buckets[hash].get(i).key==key){
                    buckets[hash].set(i,new Pair(key,value));
                    return;
                } 
               
            }
        buckets[hash].add(new Pair(key,value));
        
    }
    
    public int get(int key) {
        int hash = key%N;
        if(buckets[hash]==null) return -1; 
        for(Pair pair : buckets[hash]){
            if(pair.key==key) return pair.value;
        }
        return -1;
    }
    
    public void remove(int key) {
        int hash = key%N;
        if(buckets[hash]!=null) {
            for(int i = 0; i < buckets[hash].size(); i++){
                if(buckets[hash].get(i).key==key) {
                    buckets[hash].remove(i);
                    return;
                }
            }
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */