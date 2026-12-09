#include <iostream>

class School {
private:
  int students = 0;
  int teachers = 0;

public:
  void Init(int students, int teachers) {
    this->students = students;
    this->teachers = teachers;
  }

  void Read() {
    std::cout << "Students: ";
    std::cin >> students;

    std::cout << "Teachers: ";
    std::cin >> teachers;
  }

  void Display() const {
    std::cout << "Students: " << students << '\n';
    std::cout << "Teachers: " << teachers << '\n';
  }

  int GetStudents() const { return students; }

  int GetTeachers() const { return teachers; }

  double GetRatio() const {
    if (teachers == 0) {
      return 0.0;
    }

    return static_cast<double>(students) / teachers;
  }
};

class EducationDepartment {
private:
  School school1;
  School school2;
  School school3;

  int inspectors = 0;

public:
  void Init(const School &school1, const School &school2, const School &school3,
            int inspectors) {
    this->school1 = school1;
    this->school2 = school2;
    this->school3 = school3;
    this->inspectors = inspectors;
  }

  void Read() {
    school1.Read();
    school2.Read();
    school3.Read();

    std::cout << "Inspectors: ";
    std::cin >> inspectors;
  }

  void Display() const {
    std::cout << "School 1:\n";
    school1.Display();

    std::cout << "\nSchool 2:\n";
    school2.Display();

    std::cout << "\nSchool 3:\n";
    school3.Display();

    std::cout << "\nInspectors: " << inspectors << '\n';
  }

  int GetTotalPeople() const {
    return school1.GetStudents() + school1.GetTeachers() +
           school2.GetStudents() + school2.GetTeachers() +
           school3.GetStudents() + school3.GetTeachers() + inspectors;
  }

  School GetMaxRatioSchool() const {
    School result = school1;

    if (school2.GetRatio() > result.GetRatio()) {
      result = school2;
    }

    if (school3.GetRatio() > result.GetRatio()) {
      result = school3;
    }

    return result;
  }
};

int main() {
  School school1;
  School school2;
  School school3;

  school1.Init(600, 40);
  school2.Init(800, 40);
  school3.Init(900, 60);

  std::cout << "=== School test ===\n";

  school1.Display();

  std::cout << "Students per teacher: " << school1.GetRatio() << '\n';

  EducationDepartment department;

  department.Init(school1, school2, school3, 10);

  std::cout << "\n=== Department ===\n";
  department.Display();

  std::cout << "\nTotal people: " << department.GetTotalPeople() << '\n';

  std::cout << "\n=== School with max ratio ===\n";

  School result = department.GetMaxRatioSchool();

  result.Display();

  std::cout << "Students per teacher: " << result.GetRatio() << '\n';

  std::cout << "\n=== Input test ===\n";

  EducationDepartment customDepartment;

  customDepartment.Read();
  customDepartment.Display();

  std::cout << "\nTotal people: " << customDepartment.GetTotalPeople() << '\n';

  std::cout << "\n=== School with max ratio ===\n";
  customDepartment.GetMaxRatioSchool().Display();

  return 0;
}
