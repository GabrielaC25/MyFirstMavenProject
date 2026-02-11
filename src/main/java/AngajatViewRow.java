public class AngajatViewRow {
    private int id;
    private String nume;
    private String prenume;
    private double salariu;
    private String departament;
    private String numeManager;
    private String prenumeManager;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getPrenume() {
        return prenume;
    }

    public void setPrenume(String prenume) {
        this.prenume = prenume;
    }

    public double getSalariu() {
        return salariu;
    }

    public void setSalariu(double salariu) {
        this.salariu = salariu;
    }

    public String getDepartament() {
        return departament;
    }

    public void setDepartament(String departament) {
        this.departament = departament;
    }

    public String getNumeManager() {
        return numeManager;
    }

    public void setNumeManager(String numeManager) {
        this.numeManager = numeManager;
    }

    public String getPrenumeManager() {
        return prenumeManager;
    }

    public void setPrenumeManager(String prenumeManager) {
        this.prenumeManager = prenumeManager;
    }

    @Override
    public String toString() {
        return "AngajatViewRow{" +
                "id=" + id +
                ", nume='" + nume + '\'' +
                ", prenume='" + prenume + '\'' +
                ", salariu=" + salariu +
                ", departament='" + departament + '\'' +
                ", numeManager='" + numeManager + '\'' +
                ", prenumeManager='" + prenumeManager + '\'' +
                '}';
    }
}
