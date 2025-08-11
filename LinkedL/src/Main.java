//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        LinkedList myLinkedList = new LinkedList(4);
        myLinkedList.getHead();
        myLinkedList.getTail();
        myLinkedList.getLength();

        myLinkedList.appendNode(2);
        myLinkedList.appendNode(3);
        myLinkedList.appendNode(6);
        myLinkedList.appendNode(0);



        System.out.println("---------Lista--------");

        myLinkedList.printList();

        myLinkedList.removeLast();


        System.out.println("---------Lista Apos Remover o Ultimo--------");


        myLinkedList.printList();

        System.out.println("---------removendo o ultimo e retornando--------");

        System.out.println(myLinkedList.removeLast().value);

        System.out.println("---------Lista Apos Remover Mais uma vez o Ultimo--------");
        myLinkedList.printList();


        System.out.println("---------Lista Apos Prepend duas vezes--------");

        myLinkedList.prependNode(2);
        myLinkedList.prependNode(8);

        myLinkedList.printList();

        System.out.println("---------Lista Apos Remover o primeiro-------");

        myLinkedList.removeFirst();

        myLinkedList.printList();

        System.out.println("---------Teste de retorno getNode------");
        System.out.println(myLinkedList.getNode(1).value);






    }
}