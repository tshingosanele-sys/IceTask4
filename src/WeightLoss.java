
    public class WeightLoss implements customerName {
        private String customerName;
        private double weightLoss;

        //Only keep this constructor - the one that the Model
        public WeightLoss(IWeightLoss customerName, double weightLoss) {
            WeightLoss model = null;
            this.customerName = model.customerName;
            this.weightLoss = weightLoss;
        }

        public WeightLoss(WeightLoss model) {
            this.customerName = model.getCustomerName();
            this.weightLoss = model.getWeightLoss();
        }

        public WeightLoss(String s, double weightLoss) {
        }

        @Override
        public String getCustomerName() {
            return customerName;
        }

        @Override
        public double getWeightLoss() {
            return weightLoss;}
        }

