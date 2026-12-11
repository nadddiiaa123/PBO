class Person { //superclass
    String name = "Andi"; //atribut yang akan diwarisi
    int age = 20; //atribut yang akan diwarisi
    public void showPerson() { //method yang akan diwarisi
        System.out.println("Nama : " + name);
        System.out.println("Umur : " + age);
    }
}

// Sub Class 1 (turunan Person)
class Student extends Person { //extends, mewarisi Person
    String nim = "20260001";//atribut milik Student sendiri
    public void showStudent() {
        System.out.println("NIM  : " + nim);
    }
}

// Sub Class 2, turunan dari Person
class Teacher extends Person {//anak kedua dari Person
    String subject = "Pemrograman Java";
    public void showTeacher() {
        System.out.println("Mengajar : " + subject);
    }
}

// Sub Class 3, turunan dari Student
class GraduateStudent extends Student { // incu na, ngewarisin Student ama Person
    String thesis = "Sistem Informasi Akademik";
    public void showThesis() {
        System.out.println("Skripsi  : " + thesis);
    }
}

public class quiz3Pertemuan8 {
    public static void main(String args[]) {
        // Objek Teacher
        Teacher t1 = new Teacher(); // buat objek dari subclass
        System.out.println("=== Teacher ===");
        t1.showPerson();// method diwarisi dari Person
        t1.showTeacher();// method milik Teacher

        // Objek GraduateStudent (mewarisi Student & Person)
        GraduateStudent g1 = new GraduateStudent();
        System.out.println("\n=== Graduate Student ===");
        g1.showPerson(); // dari Person (kakek)
        g1.showStudent();// dari Student (induk)
        g1.showThesis(); // punya GraduateStudent
    }
}
