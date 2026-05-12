// ini file Ebook
public class Ebook extends koleksi{

    private int ukuranFile;

    Ebook(String judul, int tahunTerbit, int ukuranFile) throws IllegalAccessException{
        super(judul, tahunTerbit);
        this.ukuranFile = ukuranFile;
    }

    public int getTahunTerbit(){
        return super.getTahunTerbit();
    }

    public void setTahunTerbit(int tahunTerbit) throws IllegalAccessException{
        super.setTahunTerbit(tahunTerbit);
    }

    public int getUkuranFile() {
        return ukuranFile;
    }

    @Override
    void display(){
        System.out.println("Kategori             : Koleksi Ebook");
        System.out.println("Koleksi judul        : " + getJudul());
        System.out.println("Koleksi Tahun Terbit : " + getTahunTerbit());
        System.out.println("Koleksi Ukuran File  : " + getUkuranFile()+ "Mb");

    }
}
