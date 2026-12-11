class Fruits { // class induk /superclass
    String type = "Buah"; // atribut yang akan diwarisi
    public void showInfo() { // method yang akan diwarisi
        System.out.println("Ini adalah " + type);
    }
}

// Sub Class 1, turunan Fruits
class Mangga extends Fruits { // extends = mewarisi Fruits
    String color = "Hijau"; // atribut milik Mangga sendiri
    public void showColor() {
        System.out.println("Warna mangga : " + color);
    }
}

// Sub Class 2, turunan Fruits, termasuk ke Hierarchical
class Citrus extends Fruits { // anak kedua dari Fruits
    String taste = "Manis Asam";
    public void showTaste() { //untuk nampilin rasa Kiwi ke layar,jadi pas di main tinggal manggil
        System.out.println("Rasa kiwi : " + taste);
    }
}

//Sub Class 3, turunan Citrus, termasuk ke Multilevel
class Kiwi extends Citrus { //mewarisi Citrus + Fruits
    int vitaminC = 75;
    public void showVitamin() {
        System.out.println("Vitamin C  : " + vitaminC + " mg");
    }
}

public class quiz2Pertemuan8 {
    public static void main(String args[]) {
        // Objek Mangga
        Mangga a1 = new Mangga(); // buat objek dari subclass
        System.out.println("=== Mangga ===");
        a1.showInfo(); // method diwarisi dari Fruits
        a1.showColor(); // method milik Mangga

        // Objek Kiwi mewarisi Citrus & Fruits
        Kiwi o1 = new Kiwi();
        System.out.println("\n=== Kiwi ===");
        o1.showInfo(); // dari kakek Fruits
        o1.showTaste(); // dari induk Citrus 
        o1.showVitamin(); // milik Kiwi
    }
}
