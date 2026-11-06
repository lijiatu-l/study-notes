package queue.link;

public class LQNode {
    public Object data;
    public LQNode next;
    public LQNode(){
    }
    public LQNode(Object data){
        this.data = data;
        this.next = null;
    }
}