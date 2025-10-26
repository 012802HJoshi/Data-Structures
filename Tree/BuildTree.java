package Tree;
public class BuildTree {
    private class Node {
        int value;
        Node leftchild;
        Node rightchild;
        public Node(int _value){
           this.value = _value;
        }
    }
    private Node root;

    public void insert(int value){
        Node node = new Node(value);
        if(root == null){
            root=node;
            return;
        }
    }
   
    public static void main(String[] args){
        BuildTree tree = new BuildTree();
        tree.insert(7);
        System.out.println("Done");
    }
}
