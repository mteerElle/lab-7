public class LLStack {

    public list l;
    public int count;
    public record list(Object s, list rest){}

    public LLStack(){
        l = null;
        count = 0;
    }

    public LLStack( list l, int cnt){
        this.l = l;
        count = cnt;
    }

    public boolean equals( LLStack other){
        if(other==null){
            return false;
        }
        if(this.count !=  other.count){
            return false;
        }
        list c1=this.l;
        list c2 = other.l ;
        while(c1 != null && c2 != null){
            if(!c1.s().equals(c2.s())){
                return false;
            }
            c1=c1.rest();
            c2=c2.rest();
        }
        return c1 == null && c2 == null;
    }

    public LLStack empty_stack(){
        return new LLStack();
    }


    public void push(String s){
        l = new list( s, l);
        count++;
    }
    public Object pop(){
        if(count ==0){
            throw new IndexOutOfBoundsException();
        }
        Object s = l.s();
        l=l.rest();
        count--;
        return s;
    }

    public Object peek(){
        if(count ==0){
            throw new IndexOutOfBoundsException();
        }
        return l.s();
    }

    public int size(){
        return count;
    }

    public boolean is_empty(){
        return (count ==0);
    }

}

