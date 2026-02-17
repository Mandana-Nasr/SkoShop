public class Kund {
        private int kundID;
        private String namn;
        private String lösenord;

        public Kund(int kundID, String namn, String lösenord) {
            this.kundID = kundID;
            this.namn = namn;
            this.lösenord = lösenord;
        }

        public int getKundID() { return kundID; }
        public String getNamn() { return namn; }
        public String getLösenord() { return lösenord; }

        @Override
        public String toString() {
            return namn;
        }


}
