#include <iostream>
#include <memory>

enum class CopyType { Shallow, Deep };

class School {
private:
  std::shared_ptr<int> students;
  int teachers;

public:
  School() : students(std::make_shared<int>(0)), teachers(0) {}

  School(int students, int teachers)
      : students(std::make_shared<int>(students)), teachers(teachers) {}

  // Конструктор поверхностного копирования
  School(const School &other)
      : students(other.students), teachers(other.teachers) {}

  // Конструктор с выбором типа копирования
  School(const School &other, CopyType type)
      : students(type == CopyType::Deep ? std::make_shared<int>(*other.students)
                                        : other.students),
        teachers(other.teachers) {}

  void SetStudents(int value) { *students = value; }

  void SetTeachers(int value) { teachers = value; }

  int GetStudents() const { return *students; }

  int GetTeachers() const { return teachers; }

  double GetRatio() const {
    if (teachers == 0) {
      return 0.0;
    }

    return static_cast<double>(*students) / teachers;
  }

  void Display() const {
    std::cout << "Students: " << *students << '\n';
    std::cout << "Teachers: " << teachers << '\n';
    std::cout << "Ratio: " << GetRatio() << '\n';
    std::cout << "Students address: " << students.get() << '\n';
  }
};

int main() {
  School original(600, 40);

  // Поверхностное копирование
  School shallow = original;

  // Глубокое копирование
  School deep(original, CopyType::Deep);

  std::cout << "=== Before changes ===\n";

  std::cout << "\nOriginal:\n";
  original.Display();

  std::cout << "\nShallow copy:\n";
  shallow.Display();

  std::cout << "\nDeep copy:\n";
  deep.Display();

  // Изменяем оригинальный объект
  original.SetStudents(800);
  original.SetTeachers(50);

  std::cout << "\n=== After changes ===\n";

  std::cout << "\nOriginal:\n";
  original.Display();

  std::cout << "\nShallow copy:\n";
  shallow.Display();

  std::cout << "\nDeep copy:\n";
  deep.Display();

  return 0;
}
