package LinkedList;
/*
 * Singly Linked List Node
 *
 * Each node contains:
 * 1. data - Stores the value.
 * 2. next - Stores the reference to the next node.
 */
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class BasicOperations {
    public static void main(String[] args) {
        Node head=null;
        //Adding elements at the beginning
        System.out.println("Add First");
        head=addFirst(head,5);
        head=addFirst(head,12);
        head=addFirst(head,19);
        printList(head);

        //adding elements at the end
        System.out.println("Add Last");
        head=addLast(head,12);
        head=addLast(head,19);
        printList(head);

        // Adding an element at a specific position
        System.out.println("Add Middle");
        head=addMiddle(head,1,3);
        printList(head);

        //Deleting first node
        System.out.println("Delete First");
        head=deleteFirst(head);
        printList(head);

        //Deleting last node
        System.out.println("Delete Last");
        head=deleteLast(head);
        printList(head);

        // Deleting a node at a specific position
        System.out.println("Delete Middle");
        head=deleteMiddle(head,2);
        printList(head);
    }
    /*
     * INSERTION AT BEGINNING
     *
     * Approach:
     * 1. Create a new node.
     * 2. Point its next reference to the current head.
     * 3. Update head to the new node.
     *
     * Time Complexity: O(1)
     * Auxiliary Space: O(1)
     */
    private static Node addFirst(Node head, int data){
        Node newNode=new Node(data);
        // If the list is empty, the new node becomes the head.
        if(head==null){
            return newNode;
        }
        // Connect the new node to the existing list.
        newNode.next=head;
        // Update head to point to the new node.
        head=newNode;
        return head;
    }
    /*
     * INSERTION AT END
     *
     * Approach:
     * 1. Create a new node.
     * 2. Handle the empty list.
     * 3. Traverse until the last node.
     * 4. Connect the last node to the new node.
     *
     * Time Complexity: O(n)
     * Auxiliary Space: O(1)
     */
    private static Node addLast(Node head, int data){
        Node newNode=new Node(data);
        // If the list is empty, the new node becomes the head.
        if(head==null){
            head=newNode;
            return head;
        }
        Node temp=head;
        // Traverse until temp reaches the last node.
        while(temp.next!=null){
            temp=temp.next;
        }
        // Attach the new node after the last node.
        temp.next=newNode;
        return head;
    }
    /*
     * INSERTION AT A GIVEN POSITION
     *
     * Position follows zero-based indexing.
     *
     * Approach:
     * 1. Validate the given position.
     * 2. If position is 0, insert at the beginning.
     * 3. Traverse to the node immediately before the target position.
     * 4. Adjust references to insert the new node.
     *
     * Time Complexity: O(n)
     * Auxiliary Space: O(1)
     */
    private static Node addMiddle(Node head, int data, int pos){
        // Negative positions are invalid.
        if(pos<0){
            System.out.println("Invalid input");
            return head;
        }
        // Position 0 means insertion at the beginning.
        if(pos==0){
            return addFirst(head,data);
        }
        Node temp=head;
        int curr=0;
        // Reach the node immediately before the target position.
        while(temp!=null && curr<pos-1){
            temp=temp.next;
            curr++;
        }
        // If temp is null, the requested position is invalid.
        if(temp==null){
            System.out.println("Position out of bound");
            return head;
        }
        Node newNode=new Node(data);
        // First connect the new node to the remaining list.
        newNode.next=temp.next;
        // Then connect the previous node to the new node.
        temp.next=newNode;
        return head;

    }
    /*
     * DELETION AT BEGINNING
     *
     * Approach:
     * 1. Handle empty and single-node lists.
     * 2. Store the current head temporarily.
     * 3. Move head to the second node.
     * 4. Disconnect the old head.
     *
     * Time Complexity: O(1)
     * Auxiliary Space: O(1)
     */
    private static Node deleteFirst(Node head){
        // Handle an empty linked list.
        if(head==null){
            System.out.println("There is no node to delete");
            return null;
        }
        // If only one node exists, the list becomes empty.
        if(head.next==null){
            return null;
        }
        Node temp=head;
        // Move head to the next node.
        head=head.next;
        // Disconnect the previous head.
        temp.next=null;
        return head;
    }
    /*
     * DELETION AT END
     *
     * Approach:
     * 1. Handle empty and single-node lists.
     * 2. Traverse until the second-last node.
     * 3. Set its next reference to null.
     *
     * Time Complexity: O(n)
     * Auxiliary Space: O(1)
     */
    private static Node deleteLast(Node head){
        // Handle an empty linked list.
        if(head==null){
            System.out.println("There is no node to delete");
            return null;
        }
        // If only one node exists, the list becomes empty.
        if(head.next==null){
            return null;
        }
        Node temp=head;
        // Stop at the second-last node.
        while(temp.next.next!=null){
            temp=temp.next;
        }
        // Disconnect the last node.
        temp.next=null;
        return head;
    }
    /*
     * DELETION AT A GIVEN POSITION
     *
     * Position follows zero-based indexing.
     *
     * Approach:
     * 1. Validate the position and handle an empty list.
     * 2. If position is 0, delete the first node.
     * 3. Traverse using prev, curr and next pointers.
     * 4. Connect the previous node directly to the next node.
     * 5. Disconnect the deleted node.
     *
     * Time Complexity: O(n)
     * Auxiliary Space: O(1)
     */
    private static Node deleteMiddle(Node head,int pos){
        // Negative positions are invalid.
        if(pos<0){
            System.out.println("Invalid position of deletion");
            return head;
        }
        // Handle an empty linked list.
        if(head==null){
            System.out.println("There is no node to delete");
            return null;
        }
        // Position 0 means deletion at the beginning.
        if(pos==0){
            return deleteFirst(head);
        }
        Node prev=null;
        Node curr=head;
        Node next=head.next;
        int currpos=0;
        // Traverse until curr reaches the target position.
        while(curr.next!=null && currpos<pos){
            next=next.next;
            prev=curr;
            curr=curr.next;
            currpos++;
        }
        // Check whether the requested position exists.
        if(currpos != pos) {
            System.out.println("Position out of bound");
            return head;
        }
        // Bypass the current node by connecting prev to next.
        prev.next=next;
        // Disconnect the deleted node from the list.
        curr.next=null;
        return head;
    }
    /*
     * TRAVERSAL AND DISPLAY
     *
     * Approach:
     * 1. Start from the head.
     * 2. Print the current node's data.
     * 3. Move to the next node until null is reached.
     *
     * Time Complexity: O(n)
     * Auxiliary Space: O(1)
     */
    private static void printList(Node head){
        Node temp=head;
        // Traverse and print every node.
        while(temp!=null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println("null");
    }
}
