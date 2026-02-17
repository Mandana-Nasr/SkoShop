public class Sko {
        private int skoID;
        private String märke;
        private int storlek;
        private String färg;
        private int pris;
        private int antal;
        private String skoNamn;

        public Sko(int skoID, String märke, int storlek, String färg, int pris, int antal, String skoNamn) {
            this.skoID = skoID;
            this.märke = märke;
            this.storlek = storlek;
            this.färg = färg;
            this.pris = pris;
            this.antal = antal;
            this.skoNamn = skoNamn;
        }

        public int getSkoID() { return skoID; }
        public String getMärke() { return märke; }
        public int getStorlek() { return storlek; }
        public String getFärg() { return färg; }
        public int getPris() { return pris; }
        public int getAntal() { return antal; }
        public String getSkoNamn() { return skoNamn; }

        public void setAntal(int antal) { this.antal = antal; }

        @Override
        public String toString() {
            return märke + " " + skoNamn + ", storlek " + storlek + ", färg " + färg + ", pris " + pris + "kr";
        }


}
