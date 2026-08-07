public class RunApplication {
    public static void main(String[] args) {
        //Creat printWeightLoss instances directly with customer data
        // We need to create intermediate WeightLoss object to pass to printWeightLoss

        // Create concrete WeightLoss instances(not abstract)
        WeightLoss Model1 = new WeightLoss ("John Smith", 8.5){};
        WeightLoss Model2 = new WeightLoss("Sarah Johnson", 12.3){};
        WeightLoss Model3 = new WeightLoss("Mike Wilson",6.7){};

        //Create PrintWeightLoss instances and display results
        printWeightLoss customer1 = new printWeightLoss(Model1){};
        printWeightLoss customer2 = new printWeightLoss(Model2){};
        printWeightLoss customer3 = new printWeightLoss(Model3){};

        System.out.println("======== Weight Loss Tracker ======== ");
        System.out.println();

        customer1.print();
        System.out.println();

        customer2.print();
        System.out.println();

        customer3.print();
        System.out.println();
    }
}
