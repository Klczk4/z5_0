import java.io.IOException;
import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    try {
      Service s = new Service();
      int inp = 9;
      do{
        System.out.println();
        System.out.println("Wybierz dzialanie programu:");
        System.out.println("- Dodawanie studentow, wpisz 1:");
        System.out.println("- Wyswietlanie bazy, wpisz 2:");
        System.out.println("- Usuwanie studenta, wpisz 3");
        System.out.println("- Zaktualizuj wiek studenta, wpisz 4");
        System.out.println("- Zakonczenie programu, wpisz 0:");
        inp = scan.nextInt();
        scan.nextLine();
        System.out.println();
        
      switch (inp) {
        case 1:
          do{
            System.out.println("Podaj imie: ");
            String imie = scan.nextLine();
            System.out.println("Podaj nazwisko: ");
            String nazw = scan.nextLine();
            System.out.println("Podaj wiek: ");
            int wiek = scan.nextInt();
            scan.nextLine();
            System.out.println("Podaj date urodzenia: ");
            String dataUr = scan.nextLine();

            s.addStudent(new Student(imie, nazw, wiek, dataUr));

            System.out.println("Czy chcesz kontynuowac dodawanie?");
            System.out.println("- Wpisz 9, aby zakonczyc dodawanie.");
            inp = scan.nextInt();
            scan.nextLine(); 
          } while (inp != 9);
        break;

        case 2:
          System.out.println();
          System.out.println("Lista studentow: ");
          var students = s.getStudents();
          for (Student current : students) {
          System.out.println(current.ToString());
          }
        break;

        case 3:
            scan.nextLine();
            System.out.println("Podaj imię: ");
            var name = scan.nextLine();
            var szuk = (new Service()).findStudentByName(name);
            if(wanted == null)
                System.out.println("Nie znaleziono studenta.");
            else {
                System.out.println("Znaleziono studenta: ");
                System.out.println(szuk.ToString());
              break;
            }
          
        case 3:
            System.out.println("Podaj imie studenta do usuniecia: ");
            String delName = scan.nextLine();
            System.out.println("Podaj nazwisko studenta do usuniecia: ");
            String delSurname = scan.nextLine();
            s.deleteStudent(delName, delSurname);
            System.out.println("Usunieto studenta.");
            break;
          
        case 4: 
            System.out.println("Podaj imie studenta do edycji: ");
            String editName = scan.nextLine();
            System.out.println("Podaj nazwisko studenta do edycji: ");
            String editSurname = scan.nextLine();
            System.out.println("Podaj nowy wiek: ");
            int newAge = scan.nextInt();
            scan.nextLine();
    } while (inp != 0);
      System.out.println("Zakonczono program.");
      scan.close();
    } catch (IOException e) {
    }

  }
}