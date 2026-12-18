class Node{
    int data;
    Node next;
    Node(int val){
        this.data=val;
        this.next=null;
    }
}
class SCLL{
    Node head=null;
    void addend(int val){
        Node n1=new Node(val);
        if(head==null){
            head=n1;
            n1.next=head;
        }
        else{
            Node tc=head;
            while(tc.next!=head){
                tc=tc.next;
            }
            tc.next=n1;
            n1.next=head;
        }
    }
    void printdata(){
        if(head==null){
            System.out.println("no nodes");
        }
        else{
            Node tc=head;
            while(tc.next!=head){
                System.out.println(tc.data+"-> connected to head");
                tc=tc.next;
            }
            System.out.println(tc.data+"-> connected to head");
        }
    }
    void addbegin(int val){
        Node n1=new Node(val);
        if(head==null){
            head=n1;
            n1.next=head;
        }
        else{
            Node tc=head;
            while(tc.next!=head){
                tc=tc.next;
            }
            tc.next=n1;
            n1.next=head;
            head=n1;
        }
        
    }
    void deleteend(int val){
        Node tc=head;
        while(tc.next.next!=head){
            tc=tc.next;
        }
        tc.next.next=null;
        tc.next=null;
        tc.next=head;
    }
}
class Main{
    public static void main(String[] args){
        SCLL s=new SCLL();
        s.addend(10);
        s.addend(20);
        s.addbegin(30);
        s.addend(40);
        s.addbegin(50);
        s.deleteend(40);
        s.printdata();
    }
}
