/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Map<Node, Node> hashmap = new HashMap<>();
        Node current = head;
        while(current != null){
            hashmap.put(current, new Node(current.val));
            current = current.next;
        }
        for (Node keyNode : hashmap.keySet()) {
            Node valueNode = hashmap.get(keyNode);
            valueNode.next = hashmap.get(keyNode.next);
            valueNode.random = hashmap.get(keyNode.random);
        }
        return hashmap.get(head);
    }
}
