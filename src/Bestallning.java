import java.sql.Date;

public class Bestallning {

        private int bestallningsID;
        private int kundID;
        private Date datum;
        private String status;

        public Bestallning(int bestallningsID, int kundID, Date datum, String status) {
            this.bestallningsID = bestallningsID;
            this.kundID = kundID;
            this.datum = datum;
            this.status = status;
        }

        public int getBestallningsID() { return bestallningsID; }
        public int getKundID() { return kundID; }
        public Date getDatum() { return datum; }
        public String getStatus() { return status; }

        public void setStatus(String status) { this.status = status; }

        @Override
        public String toString() {
            return "Beställning #" + bestallningsID + ", kundID: " + kundID + ", status: " + status;
        }


}
