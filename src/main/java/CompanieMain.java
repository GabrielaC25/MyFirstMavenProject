import java.util.Scanner;

public class CompanieMain {
    private static final AngajatRepo angajatRepo = new AngajatRepo();
    private static final ProiecteRepo proiecteRepo = new ProiecteRepo();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while(true){
            printMenu();
            int optiune = scanner.nextInt();
            switch (optiune){
                case 1:
                    System.out.println(angajatRepo.getAll());
                    break;
                case 2:
                    angajatRepo.insertAngajat("jullia", "jullia", "23456789", 4000, 1,1);
                    break;
                case 3:
                    angajatRepo.updateSalariu(1, 99);
                    break;
                case 4: angajatRepo.deleteAngajat(5);
                    break;
                case 5:
                    System.out.println(angajatRepo.getAngajatiCuDepartamentSiSupervizor());
                    break;
                case 6: angajatRepo.countAngajati();
                        angajatRepo.avgSalariu();
                        break;
                case 7:
                    System.out.println(proiecteRepo.getAllProjectsName());
                    break;
                case 0:
                    System.out.println("byeee");
                    return;
                default:
                    System.out.println("optiune invalida");
            }
        }
    }

    private static void printMenu(){
        System.out.println("==== companie app jdbc ====");
        System.out.println("1 lista angajati simpla");
        System.out.println("2 adauga angajat");
        System.out.println("3 update salariu");
        System.out.println("4 sterge angajat");
        System.out.println("5 lista angajati + dep + manager");
        System.out.println("6 rapoarte count/avg");
        System.out.println("7 nume proiecte");
        System.out.println("0 exit");
        System.out.println("alege optiune");

    }
}
