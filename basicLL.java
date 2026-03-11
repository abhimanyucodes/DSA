//This is normal method without making class
public class basicLL
{
  public static class Node
  {
    int data;
    Node next;//address of next node

         Node(int data) {
          this.data = data;
        }
  }


  public static void main(String[] args) {
    Node a = new Node(5); // head node
    Node b = new Node(3);
    Node c  = new Node(2);

    a.next = b; // 5 -> 3
    b.next = c; // 5 -> 3 -> 2
  }
}
