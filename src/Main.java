import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CourseManager manager = new CourseManager();
        Scanner scanner = new Scanner(System.in);

        // Создание тестовых данных
        initializeTestData(manager);

        boolean running = true;

        while (running) {
            System.out.println("\n=== Система управления онлайн-курсами ===");
            System.out.println("1. Показать все курсы");
            System.out.println("2. Показать всех студентов");
            System.out.println("3. Поиск студентов по курсу");
            System.out.println("4. Фильтрация курсов по продолжительности");
            System.out.println("5. Выход");
            System.out.print("Выберите опцию: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    showAllCourses(manager);
                    break;
                case 2:
                    showAllStudents(manager);
                    break;
                case 3:
                    searchStudentsByCourse(manager, scanner);
                    break;
                case 4:
                    filterCoursesByDuration(manager, scanner);
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор!");
            }
        }

        scanner.close();
        System.out.println("Программа завершена.");
    }

    private static void initializeTestData(CourseManager manager) {
        // Создание преподавателей
        Teacher teacher1 = new Teacher("Иван Петров");
        Teacher teacher2 = new Teacher("Мария Сидорова");
        Teacher teacher3 = new Teacher("Алексей Иванов");

        // Создание курсов
        Course javaCourse = new Course("Java Programming", 120, teacher1);
        Course pythonCourse = new Course("Python Basics", 80, teacher2);
        Course webCourse = new Course("Web Development", 150, teacher3);

        manager.addCourse(javaCourse);
        manager.addCourse(pythonCourse);
        manager.addCourse(webCourse);

        // Создание студентов
        Student student1 = new Student("Анна Ковалева");
        Student student2 = new Student("Петр Смирнов");
        Student student3 = new Student("Ольга Орлова");

        // Запись студентов на курсы
        student1.enrollInCourse(javaCourse);
        student1.enrollInCourse(webCourse);

        student2.enrollInCourse(pythonCourse);
        student2.enrollInCourse(webCourse);

        student3.enrollInCourse(javaCourse);
        student3.enrollInCourse(pythonCourse);

        manager.addStudent(student1);
        manager.addStudent(student2);
        manager.addStudent(student3);
    }

    private static void showAllCourses(CourseManager manager) {
        System.out.println("\n=== Все курсы ===");
        List<Course> courses = manager.getAllCourses();
        for (int i = 0; i < courses.size(); i++) {
            System.out.println((i + 1) + ". " + courses.get(i));
        }
    }

    private static void showAllStudents(CourseManager manager) {
        System.out.println("\n=== Все студенты ===");
        List<Student> students = manager.getAllStudents();
        for (Student student : students) {
            System.out.println(student);
            System.out.println("  Записан на курсы:");
            for (Course course : student.getCourses()) {
                System.out.println("  - " + course.getName());
            }
        }
    }

    private static void searchStudentsByCourse(CourseManager manager, Scanner scanner) {
        System.out.println("\n=== Поиск студентов по курсу ===");
        List<Course> courses = manager.getAllCourses();

        for (int i = 0; i < courses.size(); i++) {
            System.out.println((i + 1) + ". " + courses.get(i).getName());
        }

        System.out.print("Выберите курс (номер): ");
        int courseIndex = scanner.nextInt() - 1;

        if (courseIndex >= 0 && courseIndex < courses.size()) {
            Course selectedCourse = courses.get(courseIndex);
            List<Student> students = manager.findStudentsByCourse(selectedCourse);

            System.out.println("\nСтуденты на курсе '" + selectedCourse.getName() + "':");
            if (students.isEmpty()) {
                System.out.println("Нет студентов на этом курсе.");
            } else {
                for (Student student : students) {
                    System.out.println("- " + student.getName());
                }
            }
        } else {
            System.out.println("Неверный выбор курса!");
        }
    }

    private static void filterCoursesByDuration(CourseManager manager, Scanner scanner) {
        System.out.println("\n=== Фильтрация курсов по продолжительности ===");
        System.out.print("Введите минимальную продолжительность (часы): ");
        int minDuration = scanner.nextInt();
        System.out.print("Введите максимальную продолжительность (часы): ");
        int maxDuration = scanner.nextInt();

        List<Course> filteredCourses = manager.filterCoursesByDuration(minDuration, maxDuration);

        System.out.println("\nКурсы с продолжительностью от " + minDuration + " до " + maxDuration + " часов:");
        if (filteredCourses.isEmpty()) {
            System.out.println("Курсы не найдены.");
        } else {
            for (Course course : filteredCourses) {
                System.out.println("- " + course.getName() + " (" + course.getDuration() + " часов)");
            }
        }
    }
}