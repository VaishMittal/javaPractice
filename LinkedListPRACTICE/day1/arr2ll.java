package day1;

public class arr2ll {
  

    private static Node convertarr2ll(int[] arr){
        Node head = new Node(arr[0]);
        Node mover = head;
        for(int i=1;i<arr.length;i++){
            Node temp = new Node(arr[i]);
            mover.next=temp;
            mover=mover.next;
        }
        return head;
    }
    public static void main(String[] args) {
        int[] arr ={2,3,4,5,6};
        Node head = convertarr2ll(arr);
        System.out.println(head);

        Node temp =head;
        int cnt=0;
        //traversal of the linked list with count
        while(temp!=null){
            System.out.print(temp.data + "->");
            cnt++;
            temp=temp.next;
        }
        System.out.println("\nlength of ll is:" + cnt);
    }
}

class Node{
    int data;
    Node next;

    Node(int data , Node next){
        this.data=data;
        this.next=next;
    }
    Node(int data ){
        this.data=data;
        this.next=null;
    }
}
