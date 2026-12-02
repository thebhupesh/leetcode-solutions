class RandomizedSet {
    Map<Integer,Integer> map;
    List<Integer> list;
    LinkedHashSet<Integer> space;
    Random rand;

    public RandomizedSet() {
        map = new HashMap<>();
        list = new ArrayList<>();
        space = new LinkedHashSet<>();
        rand = new Random();
    }
    
    public boolean insert(int val) {
        if(map.containsKey(val)) return false;

        
        if(space.isEmpty()) {
            map.put(val,list.size());
            list.add(val);
        } else {
            int pos = space.removeLast();
            map.put(val,pos);
            list.set(pos,val);
        }

        return true;
    }
    
    public boolean remove(int val) {
        if(map.containsKey(val)) {
            space.addLast(map.get(val));
            map.remove(val);
            return true;
        }

        return false;
    }
    
    public int getRandom() {
        int len = list.size();
        int val = rand.nextInt(len);

        while(space.contains(val)) {
            val = rand.nextInt(len);
        }

        return list.get(val);
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */