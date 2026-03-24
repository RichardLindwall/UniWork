import java.util.Scanner;
import java.lang.Math;
import java.util.HashMap;

public class AntennaGraph{

  private class Node {
    String nodeNr;
    String x;
    String y;
    String r;
  }

  private DataBuffer<Node> buffer;
  private String links;
  private Graph graph;
  private CC cc;

  public AntennaGraph(Scanner in){
    links = "";
    buffer = new DataBuffer<Node>(100);
    while(in.hasNext()){
      Node temp = new Node();
      in.next();
      temp.nodeNr = in.next();
      in.next();
      temp.x = in.next();
      in.next();
      temp.y = in.next();
      in.next();
      temp.r = in.next();
      for (Node a : buffer) {
        if (Math.sqrt(Math.pow(Integer.parseInt(a.x) - Integer.parseInt(temp.x), 2) + Math.pow(Integer.parseInt(a.y) - Integer.parseInt(temp.y), 2)) < Integer.parseInt(a.r) + Integer.parseInt(temp.r)) {
          links = links + " " + a.nodeNr + " " + temp.nodeNr;
        }
      }
      if (buffer.isFull()) {buffer.changeBufferSize(buffer.size()*10);}
      buffer.enqueue(temp);
    }
    in = new Scanner(links);
    graph = new Graph(in);
    in.close();
    cc = new CC(graph);
  }

  public boolean connected(String a, String b){
    boolean aExists = false;
    boolean bExists = false;
    for (String c : graph.vertices()) {
      if (c.equals(a)) {aExists = true;}
      if (c.equals(b)) {bExists = true;}
    }
    if (aExists == false || bExists == false) {return false;}
    return cc.connected(a, b);
  }

  public int nrOfNwks(){
    return cc.count();
  }

  public double distanceToBorder(String a){
    double dist = 0;
    DataBuffer<Node> tempBuffer = new DataBuffer<Node>(buffer.size());
    for (Node c : buffer) {
      tempBuffer.enqueue(c);
    }
    for (int i = 0 ; i < Integer.parseInt(a) ; i++) {
      tempBuffer.dequeue();
    }
    Node aNode = tempBuffer.dequeue();
    for (Node b : buffer) {
      if (connected(a, b.nodeNr)) {
        double temp = Math.sqrt(Math.pow(Integer.parseInt(aNode.x) - Integer.parseInt(b.x), 2) + Math.pow(Integer.parseInt(aNode.y) - Integer.parseInt(b.y), 2));
        if (temp > dist) {
          dist = temp;
        }
      }
    }
    return dist;
  }

  public int shortestDistance(String a, String b){
    if (!connected(a, b)) {return -1;}
    int dist = 0;
    String temp;
    Queue<String> queue = new Queue<String>();
    HashMap<String, String> visited = new HashMap<String, String>();
    queue.enqueue(a);
    queue.enqueue("-1");
    while(!queue.isEmpty()){
      temp = queue.dequeue();
      if (temp.equals("-1")){
        queue.enqueue("-1");
        dist++;
      } else {
        if (temp.equals(b)) {return dist;}
        if (!visited.containsKey(temp)) {
          visited.put(temp, temp);
          for (String c : graph.adj(temp)) {
            queue.enqueue(c);
          }
        }
      }
    }
    return -1;
  }

  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    AntennaGraph G = new AntennaGraph(in);

    System.out.println("Number of networks: " + G.nrOfNwks());
    System.out.println("Node 0 and node 2 are connected: " + G.connected("0", "2"));
    System.out.println("Shortest distance of connected nodes between node 0 and node 2: " + G.shortestDistance("0", "2"));
    System.out.println("Node 0 and node 1 are connected: " + G.connected("0", "1"));
    System.out.println("Shortest distance of connected nodes between node 0 and node 1: " + G.shortestDistance("0", "1"));
    System.out.println("Distance to furthest connected node from node 1: " + G.distanceToBorder("1"));
    System.out.println("Distance to furthest connected node from node 4: " + G.distanceToBorder("4"));
  }
}
