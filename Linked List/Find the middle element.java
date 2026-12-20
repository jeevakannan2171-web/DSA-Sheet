
//     ==============================================================
//     L13. FIND THE MIDDLE ELEMENT OF THE LINKED LIST
//     ==============================================================
//     Problem: Find the middle element of a linked list.
//
//     Brute Force:
//     First, count the number of nodes in the linked list. Then, traverse
//     again and return the node at position n / 2 + 1.
//
//     Optimal Solution - Tortoise and Hare Algorithm:
//     Fast pointer ---> 2 steps  Slow pointer ---> 1 step
//     Move the slow pointer one step and the fast pointer two steps. When
//     the fast pointer reaches the end, the slow pointer will point to the
//     middle node.


class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Solution {
    Node findMiddle(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }
}

class Main {
    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        Solution solution = new Solution();
        Node middle = solution.findMiddle(head);

        System.out.println(middle.data);
    }
}
