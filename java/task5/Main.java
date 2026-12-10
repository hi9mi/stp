import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class School {

  private int students;
  private int teachers;

  public void Init(int students, int teachers) {
    this.students = students;
    this.teachers = teachers;
  }

  public void Read(Scanner scanner) {
    System.out.print("Students: ");
    students = scanner.nextInt();

    System.out.print("Teachers: ");
    teachers = scanner.nextInt();
  }

  public int GetStudents() {
    return students;
  }

  public int GetTeachers() {
    return teachers;
  }

  public double GetRatio() {
    if (teachers == 0) {
      return 0.0;
    }

    return (double) students / teachers;
  }

  public void Display() {
    System.out.println("Students: " + students);
    System.out.println("Teachers: " + teachers);
    System.out.println("Ratio: " + GetRatio());
  }
}

class EducationDepartment {

  private final ArrayList<School> schools = new ArrayList<>();

  private int inspectors;

  public void Init(int inspectors) {
    this.inspectors = inspectors;
    schools.clear();
  }

  public void AddSchool(School school) {
    schools.add(school);
  }

  public void RemoveSchool(int index) {
    schools.remove(index);
  }

  public int GetSchoolCount() {
    return schools.size();
  }

  public void Read(Scanner scanner) {
    System.out.print("Inspectors: ");
    inspectors = scanner.nextInt();

    System.out.print("Number of schools: ");
    int count = scanner.nextInt();

    schools.clear();

    for (int i = 0; i < count; i++) {
      School school = new School();

      System.out.println("\nSchool " + (i + 1) + ":");

      school.Read(scanner);
      AddSchool(school);
    }
  }

  public int GetTotalPeople() {
    int total = inspectors;

    for (School school : schools) {
      total += school.GetStudents();
      total += school.GetTeachers();
    }

    return total;
  }

  public School GetMaxRatioSchool() {
    if (schools.isEmpty()) {
      throw new IllegalStateException("No schools available");
    }

    return Collections.max(
      schools,
      Comparator.comparingDouble(School::GetRatio)
    );
  }

  public void Display() {
    System.out.println("Inspectors: " + inspectors);
    System.out.println("School count: " + schools.size());

    for (int i = 0; i < schools.size(); i++) {
      System.out.println("\nSchool " + (i + 1) + ":");

      schools.get(i).Display();
    }
  }
}

public class Main {

  public static void main(String[] args) {
    School school1 = new School();
    School school2 = new School();
    School school3 = new School();
    School school4 = new School();

    school1.Init(600, 40);
    school2.Init(800, 40);
    school3.Init(900, 60);
    school4.Init(1200, 40);

    EducationDepartment department = new EducationDepartment();

    department.Init(10);

    department.AddSchool(school1);
    department.AddSchool(school2);
    department.AddSchool(school3);

    System.out.println("=== Initial department ===");

    department.Display();

    System.out.println("\nTotal people: " + department.GetTotalPeople());

    System.out.println("\n=== School with max ratio ===");

    department.GetMaxRatioSchool().Display();

    // Добавление четвертой школы
    department.AddSchool(school4);

    System.out.println("\n=== After adding school ===");

    System.out.println("School count: " + department.GetSchoolCount());

    System.out.println("Total people: " + department.GetTotalPeople());

    System.out.println("\n=== School with max ratio ===");

    department.GetMaxRatioSchool().Display();

    // Удаление четвертой школы
    department.RemoveSchool(3);

    System.out.println("\n=== After removing school ===");

    System.out.println("School count: " + department.GetSchoolCount());

    System.out.println("Total people: " + department.GetTotalPeople());

    System.out.println("\n=== School with max ratio ===");

    department.GetMaxRatioSchool().Display();

    // Проверка ручного ввода
    System.out.println("\n=== Input test ===");

    try (Scanner scanner = new Scanner(System.in)) {
      EducationDepartment customDepartment = new EducationDepartment();

      customDepartment.Read(scanner);
      customDepartment.Display();

      System.out.println(
        "\nTotal people: " + customDepartment.GetTotalPeople()
      );

      if (customDepartment.GetSchoolCount() > 0) {
        System.out.println("\n=== School with max ratio ===");

        customDepartment.GetMaxRatioSchool().Display();
      }
    }
  }
}
