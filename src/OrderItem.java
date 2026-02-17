public class OrderItem {
        private int orderID;
        private int skoID;
        private int bestallningsID;
        private int antal;
        private int totalPris;

        public OrderItem(int orderID, int skoID, int bestallningsID, int antal, int totalPris) {
            this.orderID = orderID;
            this.skoID = skoID;
            this.bestallningsID = bestallningsID;
            this.antal = antal;
            this.totalPris = totalPris;
        }

        public int getOrderID() { return orderID; }
        public int getSkoID() { return skoID; }
        public int getBestallningsID() { return bestallningsID; }
        public int getAntal() { return antal; }
        public int getTotalPris() { return totalPris; }

        public void setAntal(int antal) { this.antal = antal; }
        public void setTotalPris(int totalPris) { this.totalPris = totalPris; }

        @Override
        public String toString() {
            return "Order #" + orderID + ", skoID: " + skoID + ", beställningID: " + bestallningsID +
                    ", antal: " + antal + ", totalpris: " + totalPris + "kr";
        }


}
