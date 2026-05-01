public class Teacher extends Person {
    private int numCourses = 0;
    private String[] courses = new String[10];

    // Constructor
    public Teacher(String name, String address) {
        super(name, address);
    }

    // Menambah mata kuliah (return false jika sudah ada)
    public boolean addCourse(String course) {
        // Cek apakah course sudah ada
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equalsIgnoreCase(course)) {
                return false;  // course sudah ada
            }
        }

        if (numCourses >= 10) {
            System.out.println("Maksimal 10 mata kuliah sudah tercapai!");
            return false;
        }

        courses[numCourses] = course;
        numCourses++;
        return true;
    }

    // Menghapus mata kuliah (return false jika tidak ditemukan)
    public boolean removeCourse(String course) {
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equalsIgnoreCase(course)) {
                // Geser elemen ke kiri
                for (int j = i; j < numCourses - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                numCourses--;
                return true;
            }
        }
        return false; // course tidak ditemukan
    }

    @Override
    public String toString() {
        return "Teacher: " + getName() + "(" + getAddress() + ")";
    }

    // Bonus: menampilkan daftar mata kuliah
    public void printCourses() {
        System.out.println("Mata Kuliah yang diajar oleh " + getName() + ":");
        for (int i = 0; i < numCourses; i++) {
            System.out.println("- " + courses[i]);
        }
    }
}