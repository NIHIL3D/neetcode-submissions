class MinStack {
    List<Integer> list = new ArrayList<Integer>();
    List<Integer> minList = new ArrayList<Integer>();
    int prevMin;
    int size;
    int sizeMinList;

    public MinStack() {
        
    }
    
    public void push(int val) {
        if (this.list.isEmpty()) {
            this.minList.add(val);
            this.sizeMinList++;

        }
        else if (val <= this.minList.get(sizeMinList-1)){
            this.minList.add(val);
            this.sizeMinList++;
        }
        this.list.add(val);
        this.size++;
    }
    
    public void pop() {
        int poped = this.list.get(this.size - 1);
        this.list.remove(this.size - 1);
        this.size--;
        if (poped == this.minList.get(sizeMinList - 1))
        {
            this.minList.remove(sizeMinList - 1);
            this.sizeMinList--;
        }
            
        
    }
    
    public int top() {
        return this.list.get(this.size - 1);
    }
    
    public int getMin() {
        return this.minList.get(sizeMinList - 1);
    }
}
