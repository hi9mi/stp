#include <algorithm>
#include <iostream>
#include <stdexcept>
#include <vector>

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

  int GetStudents() const { return students; }

  int GetTeachers() const { return teachers; }

  double GetRatio() const {
    if (teachers == 0) {
      return 0.0;
    }

    return static_cast<double>(students) / teachers;
  }

  void Display() const {
    std::cout << "Students: " << students << '\n';
    std::cout << "Teachers: " << teachers << '\n';
    std::cout << "Ratio: " << GetRatio() << '\n';
  }
};

class EducationDepartment {
private:
  std::vector<School> schools;
  int inspectors = 0;

public:
  void Init(int inspectors) {
    this->inspectors = inspectors;
    schools.clear();
  }

  void AddSchool(const School &school) { schools.push_back(school); }

  void RemoveSchool(std::size_t index) {
    if (index >= schools.size()) {
      throw std::out_of_range("Invalid school index");
    }

    schools.erase(schools.begin() + index);
  }

  std::size_t GetSchoolCount() const { return schools.size(); }

  void Read() {
    int count;

    std::cout << "Inspectors: ";
    std::cin >> inspectors;

    std::cout << "Number of schools: ";
    std::cin >> count;

    schools.clear();

    for (int i = 0; i < count; i++) {
      School school;

      std::cout << "\nSchool " << i + 1 << ":\n";

      school.Read();
      AddSchool(school);
    }
  }

  int GetTotalPeople() const {
    int total = inspectors;

    for (const School &school : schools) {
      total += school.GetStudents();
      total += school.GetTeachers();
    }

    return total;
  }

  School GetMaxRatioSchool() const {
    if (schools.empty()) {
      throw std::logic_error("No schools available");
    }

    auto result = std::max_element(schools.begin(), schools.end(),
                                   [](const School &a, const School &b) {
                                     return a.GetRatio() < b.GetRatio();
                                   });

    return *result;
  }

  void Display() const {
    std::cout << "Inspectors: " << inspectors << '\n';
    std::cout << "School count: " << schools.size() << '\n';

    for (std::size_t i = 0; i < schools.size(); i++) {
      std::cout << "\nSchool " << i + 1 << ":\n";
      schools[i].Display();
    }
  }
};

int main() {
  School school1;
  School school2;
  School school3;
  School school4;

  school1.Init(600, 40);
  school2.Init(800, 40);
  school3.Init(900, 60);
  school4.Init(1200, 40);

  EducationDepartment department;

  department.Init(10);

  department.AddSchool(school1);
  department.AddSchool(school2);
  department.AddSchool(school3);

  std::cout << "=== Initial department ===\n";

  department.Display();

  std::cout << "\nTotal people: " << department.GetTotalPeople() << '\n';

  std::cout << "\n=== School with max ratio ===\n";
  department.GetMaxRatioSchool().Display();

  // Добавление четвертой школы
  department.AddSchool(school4);

  std::cout << "\n=== After adding school ===\n";

  std::cout << "School count: " << department.GetSchoolCount() << '\n';

  std::cout << "Total people: " << department.GetTotalPeople() << '\n';

  std::cout << "\n=== School with max ratio ===\n";
  department.GetMaxRatioSchool().Display();

  // Удаление четвертой школы
  department.RemoveSchool(3);

  std::cout << "\n=== After removing school ===\n";

  std::cout << "School count: " << department.GetSchoolCount() << '\n';

  std::cout << "Total people: " << department.GetTotalPeople() << '\n';

  std::cout << "\n=== School with max ratio ===\n";
  department.GetMaxRatioSchool().Display();

  // Проверка ручного ввода
  std::cout << "\n=== Input test ===\n";

  EducationDepartment customDepartment;

  customDepartment.Read();
  customDepartment.Display();

  std::cout << "\nTotal people: " << customDepartment.GetTotalPeople() << '\n';

  if (customDepartment.GetSchoolCount() > 0) {
    std::cout << "\n=== School with max ratio ===\n";
    customDepartment.GetMaxRatioSchool().Display();
  }

  return 0;
}
