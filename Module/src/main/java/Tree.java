public class Tree {

    public record list(Object o, list l, list r){};

    public list li;
    public Tree(){
        li = new list(null, null, null);
    }

    public int countNodes(Tree tree){
        int count = 0;
        list t = tree.li;
         return switch(t){
             case (t.l != null && t.r != null) -> {
                 return
             }
             case(t.r ==null) -> {
                return
             }

         }

    }

}
