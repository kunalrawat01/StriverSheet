class Node{
    int val;
    Node next;
    Node (int val){
        this.val = val;
    }
}
public class FindElementInLinkedList {
    public static void Display(Node Head){
        Node temp = Head;
        while(temp != null){
            System.out.println("Found at this index = "+temp.val+" ");
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        System.out.println(get(a,3));
    }
    public static int get(Node Head,int index){
                Node temp = Head;
                for(int i=1;i<=index;i++){
                        temp = temp.next;
                }
                return temp.val;
        }
}
