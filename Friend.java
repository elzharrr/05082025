//Object Class --> tidak butuh main method
public class Friend {
    //property class
    String nama;
    int usia;
    String cita;
    String hobi;

    //Constructor
    public Friend(String n, int u, String c, String h) {
      nama = n;
      usia = u;
      cita = c;
      hobi = h;
    }

    //method untuk menampilkan data
    public void print() {
        System.out.println(nama);
        System.out.println(usia +" tahun");
        System.out.println(cita);
        System.out.println(hobi);
        System.out.println("=====================================");
    }
}
