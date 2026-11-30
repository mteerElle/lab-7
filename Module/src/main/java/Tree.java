public class Tree {

    public record list(Object o, list l, list r){};

    public list li;
    public Tree(){
        li = new list(null, null, null);
    }

    public int countNodes(Tree tree){
        list t = tree.li;
         return countHelper(t);
    }
    public int countHelper(list list){
        int count = 0;
        if(list.r !=null){
            return count +1 + countHelper(list.r);
        }
        if (list.l != null){
            return count + 1 + countHelper(list.l);
        }
        return count;
    }

    public void mirror(Tree tre){
        //yikes
    }

    public LLStack preorder(Tree tre){
        LLStack vals = new LLStack();
        if(tre.li.o != null){
            vals.push(tre.li.o ); //fix ts idk
        }
        if(tre.li.l != null){

        }
        if(tre.li.r != null){

        }
        return vals;
    }

    public LLStack findPath( Object val, Tree tre){
        LLStack path = new LLStack();



        return path;
    }

}
