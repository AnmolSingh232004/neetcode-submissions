class MinStack {
    List<Integer> list = new ArrayList<>();
    int min = Integer.MAX_VALUE;
    public MinStack() {
        list = new ArrayList<>();
    }
    
    public void push(int val) {
        list.add(val);
        min = Math.min(min, val);
    }
    
    public void pop() {
        if (list.get(list.size()-1) == min) {
            min = Integer.MAX_VALUE;
            for (int i=0; i<list.size()-1; i++) {
                min = Math.min(min, list.get(i));
            }
        }
        list.remove(list.size()-1);
    }
    
    public int top() {
        return list.get(list.size()-1);
    }
    
    public int getMin() {
        return min;
    }
}
