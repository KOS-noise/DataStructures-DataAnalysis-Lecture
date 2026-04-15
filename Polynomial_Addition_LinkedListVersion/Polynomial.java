// Polynomial.java (Linked List Version)

public class Polynomial {
    ListNode head;
    
    public Polynomial() {
        head = null;
    }
    
    public void insertNode(int coef, int expo){
        ListNode node = new ListNode(coef, expo);
        if(head==null){
            head = node;
        }else{
            ListNode current = head;
            while(current.next!=null){
                current = current.next;
            }
            current.next = node;
        }
    }
    
    public void print(){
        if(head==null){
            System.out.println(" 0 ");  //head가 비어있기 때문에 0
        }else{
            ListNode current = head;

            while(current.next!=null){
            	String isDigit = current.expo == 0?"":"X^"+current.expo ;
                System.out.print(current.coef + isDigit+ " + ");
                current = current.next;
            }
        	String isDigit = current.expo == 0?"":"X^"+current.expo ;
            System.out.print(current.coef + isDigit);
            System.out.println();
        }
    }
}

