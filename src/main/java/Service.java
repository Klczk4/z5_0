import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
public class Service {

  public void addStudent(Student student) throws IOException {
    var f = new FileWriter("db.txt", true);
    var b = new BufferedWriter(f);
    b.append(student.ToString());
    b.newLine();
    b.close();
  }

  public Student findStudentByName(String name) throws IOException {
      var students = this.getStudents();
      for(Student current : students) {
          if(current.GetName().equals(name))
              return current;
      }
      return null;
  }

  public Collection<Student> getStudents() throws IOException {
    var ret = new ArrayList<Student>();
    var f = new FileReader("db.txt");
    var b = new BufferedReader(f);
    String line = "";
    while (true) {
      line = b.readLine();
      if(line == null)
        break;
      ret.add(Student.Parse(line));
    }
    reader.close();
    return ret;
  }

    public void deleteStudent(String name, String surname) throws IOException {
      var students = this.getStudents();
      var f = new FileWriter("db.txt"); 
      var b = new BufferedWriter(f);
      for(Student current : students) {
        if(current.GetName().equals(name) && current.GetSurname().equals(surname)) {
          continue;
        }
        b.append(current.ToString());
        b.newLine();
      }
      b.close();
    }
  
    public boolean updateStudentAge(String name, String surname, int newAge) throws IOException {
      var students = this.getStudents();
      boolean found = false;
      var f = new FileWriter("db.txt");
      var b = new BufferedWriter(f);
      for(Student current : students) {
        if(current.GetName().equals(name) && current.GetSurname().equals(surname)) {
          current.SetAge(newAge);
          found = true;
        }
        b.append(current.ToString());
        b.newLine();
      }
      b.close();
      return found;
    }
}