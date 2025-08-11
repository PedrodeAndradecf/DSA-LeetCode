 public class LinkedList {
     private Node head;
     private Node tail;
     private int length;

     public class Node {
         int value;
         Node next;


         public Node(int value) {
             this.value = value;
         }
     }

     public LinkedList(int value) {
         Node newNode = new Node(value);
         head = newNode;
         tail = newNode;
         length = 1;
     }


     public void getHead() {
         System.out.println("Head: " + head.value);
     }

     public void getTail() {
         System.out.println("Tail: " + tail.value);
     }

     public void getLength() {
         System.out.println("Length: " + length);
     }

     public void printList() {
         Node temp = head;
         while (temp != null) {
             System.out.println(temp.value);
             temp = temp.next;
         }
     }

    // adicionar um no ao fim da lista
     public void appendNode(int value){
         Node newNode = new Node(value);
         if (length == 0){
             head = newNode;
             tail = newNode;
         }
         else{
             tail.next = newNode;
             tail = newNode;
         }
         length++;

     }
    // remover o ultimo no
     public Node removeLast() {
         if (length == 0) return null;
         Node temp = head;
         Node prev = head;
         while (temp.next != null) {
             prev = temp;
             temp =temp.next;
         }
         tail = prev;
         tail.next = null;
         length--;
         if(length == 0){
             head = null;
             tail = null;
         }
         return temp;
     }
    // remover o ultimo no
     public Node removeLastNode() {
         if (length == 0) return null;

         Node temp = head;

         while (temp.next != null && temp.next.next != null) {
             temp = temp.next;
         }

         Node removed = temp.next;   // último nó real
         tail = temp;
         tail.next = null;
         length--;

         if (length == 0) {
             head = null;
             tail = null;
         }
         return removed;             // devolve o nó removido
     }
    // adicionar um no em primeiro na lista
     public void prependNode(int value){
         Node newNode = new Node(value);
         if (length == 0){
             head = newNode;
             tail = newNode;
         }
         Node temp = head;
         head = newNode;
         newNode.next = temp;
         length++;
     }

     //prepend corrigdo professor
     public void prepend(int value){
         Node newNode = new Node(value);
         if (length == 0){
             head = newNode;
             tail = newNode;
         }
         newNode.next = head;
         head = newNode;
         length++;
     }
     // remover um no que esta em primeiro

     public Node removeFirst(){
         Node temp = head;

         head = head.next;

         return temp;
     }

     public Node getNode(int index){
         int counter = 0;
         Node temp = head;
         Node prev = head;

         while (counter < index){
             if (temp.next != null){
                 prev = temp;
                 temp = temp.next;
                 counter++;
             }

         }

         return temp;
     }


 }