public class Main {

    public static void main(String[] args) {
        DatacenterConfig.printSop();

        ComputeNode node1 = new ComputeNode("C-01", 16);
        DatabaseNode node2 = new DatabaseNode("DB-01", 500);

        CloudResource[] datacenterNodes = { node1, node2 };

        for (CloudResource node : datacenterNodes) {
            node.togglePower();
            node.allocateMemory(32);
            System.out.println(node.generateHealthReport());
        }
    }
}
