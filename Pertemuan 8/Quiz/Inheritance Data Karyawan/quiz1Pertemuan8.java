// bagian super Class- nya
class Employee { // class induk
    String name = "Budi";// atribut yang akan diwarisi
    int salary = 7000000; // atribut yang akan diwarisi
}

// Sub Class 1 
class Developer extends Employee { //extends = mewarisi Employee
    String language = "Java";//atribut milik Developer sendiri
    int bonus = 2000000;
}

// Sub Class 2 hierarcy
class Cashier extends Employee { //anak kedua dari Employee
    int shift = 2;
    int allowance = 500000;
}

// Sub Class 3 Multilevel
class SeniorDeveloper extends Developer { //cucu yg mewarisi Developer + Employee
    int projectBonus = 3000000;
}

public class quiz1Pertemuan8 {
    public static void main(String args[]) {
        // Objek Developer atau anak pertamanya 
        Developer d1 = new Developer();// buat objek dari subclass
        System.out.println("=== Developer ===");
        System.out.println("Name     : " + d1.name); // name diwarisin dari Employee
        System.out.println("Salary   : " + d1.salary); // salary yang diwarisin dari Employee
        System.out.println("Language : " + d1.language);// punya Developer
        System.out.println("Bonus    : " + d1.bonus);

        // Objek Cashier atau anak keduanya 
        Cashier c1 = new Cashier();
        System.out.println("\n=== Cashier ===");
        System.out.println("Name      : " + c1.name);     // diwarisi dari Employee
        System.out.println("Salary    : " + c1.salary);   // diwarisi dari Employee
        System.out.println("Shift     : " + c1.shift);    // milik Cashier
        System.out.println("Allowance : " + c1.allowance);

        // Objek SeniorDeveloper atau anak ketiganya yang mewarisi Developer & Employee
        SeniorDeveloper s1 = new SeniorDeveloper();
        System.out.println("\n=== Senior Developer ===");
        System.out.println("Name          : " + s1.name);          // dari Employee (kakek)
        System.out.println("Salary        : " + s1.salary);        // dari Employee (kakek)
        System.out.println("Language      : " + s1.language);      // dari Developer (induk)
        System.out.println("Bonus         : " + s1.bonus);         // dari Developer (induk)
        System.out.println("Project Bonus : " + s1.projectBonus);  // milik SeniorDeveloper
    }
}
