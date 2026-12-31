package LinkedList;
/*
 * Basic Operations on Doubly Linked List
 *
 * Operations Covered:
 * 1. Insertion at the beginning
 * 2. Insertion at the end
 * 3. Insertion at a specific position
 * 4. Deletion from the beginning
 * 5. Deletion from the end
 * 6. Deletion at a specific position
 *
 * Indexing: 0-based
 * Language: Java
 */
/*
 * Doubly Linked List:
 * Each node contains three fields:
 * 1. data - Stores the node value.
 * 2. next - Points to the next node.
 * 3. prev - Points to the previous node.
 *
 * Both forward and backward traversal are possible.
 */
class DNode{
    int data;
    DNode next;
    DNode prev;
    DNode(int data){
        this.data=data;
        this.next=null;
        this.prev=null;
    }
}
public class BasicOperationsDoublyLL {
    public static void main(String[] args) {
        DNode head=new DNode(5);
//        Adding new node at the beginning
        System.out.println("Adding First");
        head=addFirst(head,6);
        printList(head);
//        Adding Last
        System.out.println("Adding Last");
        head=addLast(head, 3);
        printList(head);
//        Adding at a given specific point
        System.out.println("Adding at a specific given point");
        head=addAt(head,4,2);
        printList(head);
//        deleting first Node
        System.out.println("Deleting first node: ");
          head=deleteFirst(head);
          printList(head);
        System.out.println("Deleting last node: ");
        head=deleteLast(head);
        printList(head);
//        deleting node at a specific position
        System.out.println("Deleting a specific node");
        head=deleteAt(head, 1);
        printList(head);
    }
    /*
     * Adds a new node at the beginning.
     * Updates newNode.next and head.prev.
     * Time Complexity: O(1)
     * Space Complexity: O(1)
     */
    private static DNode addFirst(DNode head, int data){
        DNode newNode=new DNode(data);
        if(head==null){
            return newNode;
        }
        newNode.next=head;
        head.prev=newNode;
        head=newNode;
        return head;
    }
    /*
     * Adds a new node at the end of the list.
     * Traverses to the last node and updates next and prev pointers.
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    private static DNode addLast(DNode head,int data){
        DNode newNode=new DNode(data);
        if(head==null){
            return newNode;
        }
        DNode temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
        newNode.prev=temp;
        return head;
    }
    /*
     * Inserts a new node at a specified position (0-based indexing).
     * Handles insertion at the beginning, middle, and end.
     * Maintains both next and prev connections.
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    private static DNode addAt(DNode head,int data,int pos){
        if(pos<0){
            System.out.println("Invalid position");
            return head;
        }
        if(pos==0){
           return addFirst(head, data);
        }
        DNode temp=head;
        DNode newNode=new DNode(data);
        int count=0;
        while(temp!=null && count<pos-1){
            temp=temp.next;
            count++;
        }
        if(temp==null){
            System.out.println("out of bound");
            return head;
        }
        if(temp.next==null){
            temp.next=newNode;
            newNode.prev=temp;
            return head;
        }
        newNode.next=temp.next;
        newNode.prev=temp;
        temp.next=newNode;
        temp=newNode.next;
        temp.prev=newNode;
        return head;
    }
    /*
     * Deletes the first node of the list.
     * Updates head and sets the new head's prev to null.
     * Time Complexity: O(1)
     * Space Complexity: O(1)
     */
    private static DNode deleteFirst(DNode head){
        if(head==null){
            System.out.println("The given LinkedList is empty");
            return head;
        }
        if(head.next==null){
            return null;
        }
        DNode temp=head;
        temp=temp.next;
        head.next=null;
        head=temp;
        temp.prev=null;
        return head;
    }
    /*
     * Deletes the last node of the list.
     * Traverses to the last node and disconnects it.
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    private static DNode deleteLast(DNode head){
        if(head==null){
            System.out.println("The given list is Empty");
            return head;
        }
        if(head.next==null){
            return null;
        }
        DNode temp=head;
        DNode tail=head;
        while(temp.next.next!=null){
            temp=temp.next;
            tail=tail.next;
        }
        tail=tail.next;
        temp.next=null;
        tail.prev=null;
        return head;
    }
    /*
     * Deletes a node at a specified position (0-based indexing).
     * Updates the previous and next nodes to bypass the deleted node.
     * Handles beginning, middle, and end deletion.
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    private static DNode deleteAt(DNode head, int pos){
        if(head==null){
            System.out.println("The given list is empty");
            return head;
        }
        if(pos<0){
            System.out.println("Invalid position input");
            return head;
        }
        if(pos==0){
            return deleteFirst(head);
        }
        DNode temp=head;
        int count=0;
        while(temp!=null && count<pos-1){
            temp=temp.next;
            count++;
        }
        //temp is null
        if(temp==null){
            System.out.println("Out of Bound");
            return head;
        }
        //temp is last node which means we have to delete the node after that
        else if(temp.next==null){
            return head;
        }
        //temp is second last node
        else if(temp.next.next==null){
            DNode next=temp.next;
            next.prev=null;
            temp.next=null;
            return head;
        }
        DNode next=temp.next.next;
        DNode curr=temp.next;
        temp.next=next;
        next.prev=temp;
        curr.next=null;
        curr.prev=null;
        return head;
    }
    private static void printList(DNode head){
        DNode temp=head;
        while(temp!=null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println("null");
    }
}
