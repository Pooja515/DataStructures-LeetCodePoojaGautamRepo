/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
     HashMap<Node,Node> map = new HashMap<>();   
    public Node cloneGraph(Node node) {

     // step 1 : handle null

     if(node == null) return null;

     //step2 : check if already cloned

     if(map.containsKey(node)){
        return map.get(node);
     }

     //step3 : create a clone

     Node clone = new Node(node.val);
     map.put(node,clone);

     
//step4: clone all neighbors
     
    for (Node neigh : node.neighbors) {

    // Clone the current original neighbor
    Node clonedNeighbor = cloneGraph(neigh);

    // Add the cloned neighbor to the cloned node
    clone.neighbors.add(clonedNeighbor);
}
     return clone;
    }
}