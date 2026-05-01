public class Student extends Person {
    private int numCourses = 0;
    private String[] courses = new String[10];  // maksimal 10 mata kuliah
    private int[] grades = new int[10];

    // Constructor
    public Student(String name, String address) {
        super(name, address);
    }

    // Menambah mata kuliah dan nilai
    public void addCourseGrade(String course, int grade) {
        if (numCourses >= 10) {
            System.out.println("Maksimal 10 mata kuliah sudah tercapai!");
            return;
        }
        courses[numCourses] = course;
        grades[numCourses] = grade;
        numCourses++;
        System.out.println("Berhasil menambahkan: " + course + " dengan nilai " + grade);
    }

    // Menampilkan semua nilai
    public void printGrades() {
        System.out.println("Daftar Nilai " + getName() + ":");
        for (int i = 0; i < numCourses; i++) {
            System.out.println(courses[i] + ": " + grades[i]);
        }
    }

    // Menghitung rata-rata nilai
    public double getAverageGrade() {
        if (numCourses == 0) return 0.0;
        
        int total = 0;
        for (int i = 0; i < numCourses; i++) {
            total += grades[i];
        }
        return (double) total / numCourses;
    }

    @Override
    public String toString() {
        return "Student: " + getName() + "(" + getAddress() + ")";
    }
}