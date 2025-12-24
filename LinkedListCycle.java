public class LinkedListCycle {
    static class ListNode{
        ListNode next;
        int val;
        public ListNode(int val){
            this.val = val;
            next = null;
        }
    }
    public static boolean hasCycle(ListNode head){
        ListNode fastPtr = head;
        ListNode slowPtr = head;
        while(slowPtr != null && fastPtr != null && fastPtr.next != null){
            slowPtr = slowPtr.next;
            fastPtr = fastPtr.next;
            if(fastPtr == slowPtr){
                return true;
            }
        }
        return false;
        
    }
    public static void main(String[] args){
        ListNode head = new ListNode(21);
        head.next = new ListNode(22);
        head.next.next = new ListNode(23);
        head.next.next.next = new ListNode(24);
        head.next.next.next.next = new ListNode(25);
        head.next.next.next.next.next = head.next;

        System.out.println(hasCycle(head));
    }
}
