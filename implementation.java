// ------------------------------------These are Implementation of LinkedList---------------------------
public class implementation
{
  public static class Node
  {
    int data;
    Node next;
    Node(int data)
    {
      this.data = data;
    }
  }
  //
  public static class Linkedlist
  {
    Node head = null;
    Node tail = null;

    //--------Implement a method to insert a node at end of LinkedList------
    void insertAtEnd(int val)
    {
      Node temp = new Node(val);     //making new node
      if(head == null)
      {
        head = temp;  
      }
      else
      {
        tail.next = temp;
      }
      tail = temp;
      
    }

    //---------Implement a method to insert a node at starting of LinkedList--------
    void inserAtStart(int val)
    {
      Node temp = new Node(val);
      if(head == null)
      {
        // head = temp;
        // tail = temp;
        head = tail = temp;   // You can also use this instead of above
      }
      else{
        temp.next = head;
        head = temp;
      }
    }

    //------Implement a method to insert a node at any given index------
    void insertAt(int idx , int val)
    {
      Node t = new Node(val);
      Node temp = head;
      if(idx == size())
      {
        insertAtEnd(val);
        return;
      }
    else if(idx == 0)
      {
        inserAtStart(val);
        return;
      }
      else if(idx < 0 || idx > size())
      {
        System.out.println("WRONG INDEX !!");
        return;
      }
      for(int i = 1; i <= idx -1; i++)
      {
        temp = temp.next;
      }
      t.next = temp.next;
      temp.next = t;
    }

    //------Implement a method to insert a node at any given index--------
    int getElementAt(int idx)
    {
      Node temp = head;
      for(int i = 1; i <= idx; i++)
      {
        temp = temp.next;
      }
      return temp.data;
    }

      //------Implement a method to delete a node at any given index -------
     void deleteAt(int idx)
     {
      Node temp = head;
      for(int i = 1; i <= idx - 1; i++)
      {
        temp = temp.next;
      }
      if(idx == size() - 1)
      {
       tail = temp;
      }
      else if( idx == 0)
      {
        head = head.next;
      }
      temp.next = temp.next.next;
     }
        //------------To Display LinkedList------ 
    void display()
    {
      Node temp = head;
      while(temp!=null) 
      {
        System.out.print(temp.data+" ");
        temp = temp.next;
      }

    }

    //To Get Size of LinkedList
    int size()
    {
      Node temp = head;
      int count = 0;
      while(temp!=null)
      {
        count++;
        temp = temp.next;
      }
      return count;
    }
  }
  public static void main(String[] args) {
    Linkedlist ll = new Linkedlist();

    ll.insertAtEnd(4);
    ll.insertAtEnd(2);
    ll.insertAtEnd(19); 
    ll.inserAtStart(1);
    ll.inserAtStart(9);
    ll.insertAt(2, 11);
    ll.display();
    System.out.println("");
    ll.deleteAt(2);
    ll.display();
    System.out.println("");
    System.out.println("Size: "+ll.size());
    System.out.println(ll.getElementAt(2));

  }
}