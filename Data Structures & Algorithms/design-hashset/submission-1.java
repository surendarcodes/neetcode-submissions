class MyHashSet {

    List<List<Integer>> buckets;
    int size;

    public MyHashSet() {
        buckets = new ArrayList<>();
        size = 1000;
        for (int i=0; i<size; i++)
            buckets.add(new ArrayList<>());
    }

    private int getHash(int key) {
        return key % size;
    }

    public List getBucket(int key) {
        return buckets.get(getHash(key));
    }
    
    public void add(int key) {
        List bucket = getBucket(key);
        if (bucket.contains(key))
            return;
        bucket.add(key);
    }
    
    public void remove(int key) {
        List bucket = getBucket(key);
        bucket.remove(Integer.valueOf(key));
    }
    
    public boolean contains(int key) {
        List bucket = getBucket(key);
        return bucket.contains(key);
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */