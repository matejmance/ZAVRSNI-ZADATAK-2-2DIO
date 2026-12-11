import jakarta.persistence.Entity;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Scanner;


public class Main {
    private static final Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            System.out.println("Spojeno na bazu");
        }catch (Exception e){
            System.out.println("Greska"+ e.getMessage());
        }

        boolean radi = true;
        while(radi){
            System.out.println("1 - Unesi polaznika");
            System.out.println("2 - Unesi program obrazovanja");
            System.out.println("3 - Upisi polaznika na program obrazovanja");
            System.out.println("4 - Prebaci polaznika na drugi program");
            System.out.println("5 - Ispis podataka za trazeni program");
            System.out.println("6 - izlaz iz programa");

            try{switch (sc.nextLine()){
                case "1" -> unesiPolaznika();
                case "2" -> unesiProgramObrazovanja();
//                case "3" -> upisiPolaznikaNaProgram();
//                case "4" -> prebaciPolaznikaNaDrugiProgram();
//                case "5" -> ispisiPodatkeZaProgram();
                case "6" -> radi = false;
                default -> System.out.print("Nepoznata opcija");
            }
            }catch (NumberFormatException e){
                System.out.println("Neispravan unos");
            }
        }
        System.out.println("Dovidenja!");
    }

    private static void unesiPolaznika(){
        System.out.println("Ime: ");
        String ime = sc.nextLine();
        System.out.println("Prezime: ");
        String prezime = sc.nextLine();

        Polaznik polaznik = new Polaznik(ime,prezime);
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            Transaction tx = session.beginTransaction();
            session.persist(polaznik);
            tx.commit();
            System.out.println("Polaznik spremljen");
        }
    }

    private static void unesiProgramObrazovanja(){
        System.out.println("Naziv: ");
        String naziv = sc.nextLine();
        System.out.println("CSVET: ");
        int csvet = Integer.parseInt(sc.nextLine());

        ProgramObrazovanja programObrazovanja = new ProgramObrazovanja(naziv,csvet);

        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            Transaction tx = session.beginTransaction();
            session.persist(programObrazovanja);
            tx.commit();
        }
    }


}
