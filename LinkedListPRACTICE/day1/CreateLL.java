package day1;

//self define data type
class Node{
    int data;
    Node next;

    Node(int data1,Node next1){
        this.data = data1;
        this.next = next1;
    }

    Node (int data1){
        this.data=data1;
        this.next=null;
    }
}

public class CreateLL {
    public static void main(String[] args) {
        int [] arr = {4,12,87,45};

        Node x = new Node(arr[0]);
        System.out.println(x.data);
        System.out.println(x.next);
    }
}
