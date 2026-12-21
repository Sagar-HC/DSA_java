package linkedList;

public class linkedList {
    public static class Node{
        int data;
        Node next;
        
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }   
    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data){
        Node newNode = new Node(data);
         size++;
        if(head == null){
            head = tail = newNode;
           
            return ;
        }
        newNode.next = head; // current node wale head hai so we assign it to newNode.next wala pointer
        head = newNode;

    }
    public void addLast(int data){
        Node newNode = new Node(data);
         size++;
        if(tail == null){
            head = tail =newNode;
            return ;
        }
        tail.next = newNode;
        tail =newNode;

    }
    //printing ll
    public void print(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+ " =>");
            temp = temp.next;
        }
        System.out.println("null");
    }

    int i =0;
    public void addNode(int n,int data){
        if(n == 0 ){
            addFirst(data);
            return ;
        }
        Node newNode= new Node(data);
         size++;
        Node temp =head;
        while(i<n-1){
            temp = temp.next;
            i++;
        }
        //when i = n-1 this is prev
        newNode.next = temp.next;
        temp.next = newNode;

    }
    public int removeFirst(){
        if(size==0){
            System.out.print("LL is empty");
            return Integer.MIN_VALUE;
        }else if(size == 1){
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }
    
    // remove last
    public int removeLast(){
         if(size==0){
            System.out.print("LL is empty");
            return Integer.MIN_VALUE;
        }else if(size == 1){
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }
        Node prev = head;
        for(int i = 0;i<size-2;i++){
            prev = prev.next;
        }
        // we get exact prev of tail
        int val = prev.next.data;
        prev.next =null;
        size--;
        return val;
    }
    // iterative search
    public int searchKey(int x){
       
        Node temp = head;
        int i= 0;

        while(temp!= null){
            if(temp.data == x){
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }

    //recursive search
    public int helper(Node head, int key){//O(N)
        if(head == null){
            return -1;
        }
        if(head.data == key){
            return 0;
        }
        int idx = helper(head.next, key);
        if(idx == -1){
            return -1;
        }
        return idx +1;
    }

    public int recursiveSearch(int key){
        return helper(head, key);
    }

    //reverse the linked list
    public void reverse(){
        Node next;
        Node prev =null;
        Node curr= head;
        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    public void removeNthFromEnd(int n){
        Node temp = head;
        int i = 1;

        int sz = 0;
        while(temp != null){
            temp = temp.next;
            sz++;
        }
        if(sz == 0){
            System.out.println("faah");
            return ;
        }

        // we have to find prev which is size -n;
        //head case
        if(n == sz){
            head = head.next;
            return;
        }
        int p = size -n;
        Node prev = head;
        while( i != p){
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;

    }
    // find the mid node for the linkedlist
    public Node findMid(Node head){
        Node slow = head;
        Node fast = head;

        while(fast!= null && fast.next != null){
            slow = slow.next;//+1
            fast = fast.next.next;//+2
        }
        return slow;

    }

    // checkPalindrome
    public boolean checkPalindrome(){
        if(head == null || head.next == null){
            return true;
        }
        //step 1 get mid
        Node midNode = findMid(head);

        //step 2 reverse 2nd half of the ll
        Node prev = null;
        Node curr = midNode;
        Node next;

        while(curr != null){
            next  = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node rightHead = prev;//right half head after reversal , which is last elment of the reversed ll; 
        Node left = head;

        //3rd step check palindrome

        while(rightHead != null){
            if(left.data != rightHead.data){
                return false;
            }
            rightHead = rightHead.next;
            left = left.next;
        }
            return true;
    }

    public static boolean isCyclic(){
        Node slow = head;
        Node fast = head;
        while(fast.next!=null && fast !=null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow.data == fast.data){
                return true;
            }
        }
        return false;
    }

    public static void removeCycle(){
       //find cycle
        Node slow = head;
        Node fast = head;
        boolean cycle = false;
        while(fast.next!=null && fast !=null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                cycle = true;
                break;
            }}

        if(!cycle){
            return ;
        }

        Node prev = null;
       //find meeting point 
            slow = head;
            while(slow!=fast){
                prev = fast;
                slow = slow.next;
                fast = fast.next;
            }//fast is our meeting point so 

       //point it to null
       prev.next = null;
    }

    private Node getMid(Node head){
        Node fast = head;
        Node slow = head.next; // here the slow is at head.next 
        // just because to be able to get the precise mid node even if the ll is even or odd


        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

        }

        return slow;

    }
    // merge sort using linked list
    public Node mergeSort(Node head){
        if(head != null && head.next != null ){
            return head;
        }
        // find mid
        Node mid = getMid(head);
        //left and right 
        Node rightHead = mid.next;
        mid.next = null; 
        Node newLeft = mergeSort(head);
        Node newRight = mergeSort(rightHead);

        
        // merge

    }
    public static void main(String agrs[]){
        linkedList l1 = new linkedList();
        l1.addFirst(2);
        l1.addFirst(1);
        l1.addLast(3);
        l1.addLast(2);
        l1.addLast(9);
        l1.print();
        l1.reverse();
        l1.print();
        

        //  head = new Node(1);
        //  Node temp  = new Node(2);
        //  head.next = temp;
        //  head.next.next = new Node(3);
        
        // head.next.next.next= temp;
        
        //  System.out.println(isCyclic());
        //  removeCycle();
        //  System.out.println(isCyclic());
        
    } 
}
