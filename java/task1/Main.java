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

  public void Display() {
    System.out.println("Students: " + students);
    System.out.println("Teachers: " + teachers);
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
}

class EducationDepartment {

  private School school1 = new School();
  private School school2 = new School();
  private School school3 = new School();

  private int inspectors;

  public void Init(
    School school1,
    School school2,
    School school3,
    int inspectors
  ) {
    this.school1 = school1;
    this.school2 = school2;
    this.school3 = school3;
    this.inspectors = inspectors;
  }

  public void Read(Scanner scanner) {
    school1.Read(scanner);
    school2.Read(scanner);
    school3.Read(scanner);

    System.out.print("Inspectors: ");
    inspectors = scanner.nextInt();
  }

  public void Display() {
    System.out.println("School 1:");
    school1.Display();

    System.out.println("\nSchool 2:");
    school2.Display();

    System.out.println("\nSchool 3:");
    school3.Display();

    System.out.println("\nInspectors: " + inspectors);
  }

  public int GetTotalPeople() {
    return (
      school1.GetStudents() +
      school1.GetTeachers() +
      school2.GetStudents() +
      school2.GetTeachers() +
      school3.GetStudents() +
      school3.GetTeachers() +
      inspectors
    );
  }

  public School GetMaxRatioSchool() {
    School result = school1;

    if (school2.GetRatio() > result.GetRatio()) {
      result = school2;
    }

    if (school3.GetRatio() > result.GetRatio()) {
      result = school3;
    }

    return result;
  }
}

public class Main {

  public static void main(String[] args) {
    School school1 = new School();
    School school2 = new School();
    School school3 = new School();

    school1.Init(600, 40);
    school2.Init(800, 40);
    school3.Init(900, 60);

    System.out.println("=== School test ===");

    school1.Display();

    System.out.println("Students per teacher: " + school1.GetRatio());

    EducationDepartment department = new EducationDepartment();

    department.Init(school1, school2, school3, 10);

    System.out.println("\n=== Department ===");
    department.Display();

    System.out.println("\nTotal people: " + department.GetTotalPeople());

    System.out.println("\n=== School with max ratio ===");

    School result = department.GetMaxRatioSchool();

    result.Display();

    System.out.println("Students per teacher: " + result.GetRatio());

    // Проверка ручного ввода
    System.out.println("\n=== Input test ===");

    try (Scanner scanner = new Scanner(System.in)) {
      EducationDepartment customDepartment = new EducationDepartment();

      customDepartment.Read(scanner);
      customDepartment.Display();

      System.out.println(
        "\nTotal people: " + customDepartment.GetTotalPeople()
      );

      System.out.println("\n=== School with max ratio ===");

      customDepartment.GetMaxRatioSchool().Display();
    }
  }
}
