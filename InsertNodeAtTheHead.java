class Node{
    int val;
    Node next;
    Node (int val){
        this.val = val;
    }
} 
public class InsertNodeAtTheHead{
    static Node Head;
    public static void InsertNodeAtHead(int val){
    Node temp = new Node(val);
    temp.next = Head;
    Head = temp;
    }
    public static void Display(){
    Node temp = Head;
    while(temp!=null){
            System.out.print(temp.val+" ");
            temp = temp.next;
    }
}
    public static void main(String[] args) {
        InsertNodeAtHead(10);
        InsertNodeAtHead(20);
        InsertNodeAtHead(30);
        Display();
 
       }
    }

