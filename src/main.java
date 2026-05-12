// ini file main
public class main {

    public static void main(String[] args) {

        try {
            koleksi umum = new koleksi("Sang Eksekutor", 2026);
            koleksi umum2 = new koleksi("Surat Kecil Untuk Tuhan", 2030);
            Ebook ebook = new Ebook("Hujan", 2026, 114);

            umum.display();
            System.out.println();
            System.out.println();
            umum2.display();
            System.out.println();
            System.out.println();
            ebook.display();
            System.out.println();
            System.out.println();
            umum.setTahunTerbit(2027);
            umum.display();
        } catch (IllegalAccessException e) {
            System.out.println(e.getMessage());
        }
    }

}
