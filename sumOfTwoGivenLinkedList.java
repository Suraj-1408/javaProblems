import java.util.List;
import java.util.LinkedList;
import java.lang.StringBuilder;

class Node{
    int val;
    Node next;

    Node(int val){
        this.val = val;
        this.next = null;
    }
}

public class sumOfTwoGivenLinkedList{
    public static Node addTwoLinkedList(Node l1, Node l2){
        // StringBuilder n1 = new StringBuilder();         
        // System.out.println("Size of List1:"+l1);
        // System.out.println("Size of List2:"+l2);
        // while(l1 != null){
        //     n1.append(l1.val);
        //     l1 = l1.next;
        // }
        // System.out.println("Size of List1 after tarversal:"+l1);
        //int number = Integer.parseInt(n1.toString());
        //return number;
        
        
        // Node curr = l1;
        // Node prev = null;
        // while(curr != null){
        //     Node next = curr.next;
        //     curr.next = prev;
        //     prev = curr;
        //     curr = next;
        // }


        // Node curr1 = l2;
        // Node prev1 = null;
        // while(curr1 != null){
        //     Node next1  = curr1.next;
        //     curr1.next = prev;
        //     prev1 = curr1;
        //     curr1 = next1;
        // }
        //return prev;

        Node root = new Node(0);    //start node to return list at end
        Node curr = root;       // temporary node to keep tracking sum.
        int carry = 0;          //track carry if sum >=10
        while(l1 != null || l2 != null || carry != 0){
            int num1 = (l1 != null)? l1.val : 0;
            int num2 = (l2 != null)? l2.val : 0;

            int sum = num1 + num2 + carry;
            carry = sum/10;                 //get us the carry if sum >= 10 else 0
            int unitvalue = sum % 10;       //helps to only get unit value if sum >= 10
            curr.next = new Node(unitvalue); //adding this sum to node.
            curr = curr.next;                //then updating the curr node to next that null. 

            if(l1 != null){
                l1 = l1.next;
            }

            if(l2 != null){
                l2 = l2.next;
            }
        }

        return root.next;
    }

    //main
    public static void main(String[] args){
        //list1
        Node root = new Node(2);
        Node node1 = new Node(4);
        Node node2 = new Node(3);
        //Node node3 = new Node(8);

        root.next = node1;
        node1.next = node2;
        node2.next = null;
        //node3.next = null;

        //list2
        Node r1 = new Node(5);
        Node n1 = new Node(6);
        Node n2 = new Node(4);
        //Node n3 = new Node(12);

        r1.next = n1;
        n1.next = n2;
        n2.next = null;
        //n3.next = null;

        Node start = addTwoLinkedList(root, r1);
        // System.out.println("Number of first List:"+num);
        while(start != null){
            System.out.print(start.val+"->");
            start = start.next;
        }
        System.out.print("null");
    }                                                                                        
}