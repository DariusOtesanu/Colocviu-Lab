public class ListaJudete {
    private String cod;
    private String nume;
    private String regiune;
    private int nrLoc;
    private int suprafata;

    public ListaJudete(String cod, String nume, String regiune, int nrLoc, int suprafata){
        this.cod = cod;
        this.nume = nume;
        this.regiune = regiune;
        this.nrLoc = nrLoc;
        this.suprafata = suprafata;
    }

    public String getCod(){
        return cod;
    }
    public String getNume(){
        return nume;
    }
    public String getRegiune(){
        return regiune;
    }
    public int getNrLoc(){
        return nrLoc;
    }
    public int getSuprafata(){
        return suprafata;
    }

    @Override
    public String toString(){
        return cod + "   " + nume + "    " + regiune + "   " + nrLoc + "   " + suprafata + "  ";
    }

    public static double getDensitate(Object o) {
        return 0;
    }
}



