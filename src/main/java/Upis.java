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
    private Polaznik idPolaznik;


    @ManyToOne
    @JoinColumn(name = "IDProgramObrazovanja")
    private ProgramObrazovanja idProgramObrazovanja;

    public Upis() {
    }

    public Upis(Polaznik idPolaznik, ProgramObrazovanja idProgramObrazovanja) {
        this.idPolaznik = idPolaznik;
        this.idProgramObrazovanja = idProgramObrazovanja;
    }

    public int getUpisId() {
        return upisId;
    }

    public void setUpisId(int upisId) {
        this.upisId = upisId;
    }

    public ProgramObrazovanja getIdProgramObrazovanja() {
        return idProgramObrazovanja;
    }

    public void setIdProgramObrazovanja(ProgramObrazovanja idProgramObrazovanja) {
        this.idProgramObrazovanja = idProgramObrazovanja;
    }

    public Polaznik getIdPolaznik() {
        return idPolaznik;
    }

    public void setIdPolaznik(Polaznik idPolaznik) {
        this.idPolaznik = idPolaznik;
    }
}
