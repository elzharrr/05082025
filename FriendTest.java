//Object Class --> perlu main method
public class FriendTest {
    public static void main(String[] args) {
        //membuat object 
        Friend Bryan = new Friend ("Ahmad Fabryan Dwi Pradana", 16, "Computer Science", "Menonton Film");
        Bryan.print();
        Friend Zizi = new Friend("Fildzah Lail Azizi", 16, "Terserah", "Menonton Drakor"); 
        Zizi.print();
        Friend Rohman = new Friend("M Rohman Nur Muhammad", 15, "Web Designer", "Running");
        Rohman.print();
        Friend Gita = new Friend("Anggita Dewi Madhina", 16, "Kerja diluar negeri", "Mendengarkan Musik");
        Gita.print();
        Friend Rahman = new Friend("Abdurrahman Al Ghazi", 15, "kerja diluar negeri", "olahraga");
        Rahman.print();
    }
   
}

