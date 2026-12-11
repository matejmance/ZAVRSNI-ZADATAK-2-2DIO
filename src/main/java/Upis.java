import jakarta.persistence.*;

@Entity
@Table(name = "Upis")
public class Upis {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "UpisID")
    private int upisId;

    @ManyToOne
    @JoinColumn(name = "IDPolaznik")
    private Polaznik polaznik;


    @ManyToOne
    @JoinColumn(name = "IDProgramObrazovanja")
    private ProgramObrazovanja programObrazovanja;

    public Upis() {
    }

    public Upis(Polaznik idPolaznik, ProgramObrazovanja idProgramObrazovanja) {
        this.polaznik = idPolaznik;
        this.programObrazovanja = idProgramObrazovanja;
    }

    public int getUpisId() {
        return upisId;
    }

    public void setUpisId(int upisId) {
        this.upisId = upisId;
    }

    public ProgramObrazovanja getProgramObrazovanja() {
        return programObrazovanja;
    }

    public void setProgramObrazovanja(ProgramObrazovanja programObrazovanja) {
        this.programObrazovanja = programObrazovanja;
    }

    public Polaznik getPolaznik() {
        return polaznik;
    }

    public void setPolaznik(Polaznik polaznik) {
        this.polaznik = polaznik;
    }
}
