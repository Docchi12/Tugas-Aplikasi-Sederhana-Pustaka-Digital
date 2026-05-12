// ini file koleksi
public class koleksi {

    private String judul;
    private int tahunTerbit;

    koleksi(String judul, int tahunTerbit) throws IllegalAccessException{
        this.judul = judul;
        if(tahunTerbit <= 2026){
            this.tahunTerbit = tahunTerbit;
        } else {
            throw new IllegalAccessException("Data yang Anda masukkan tahunnya tidak valid");
        }
        display();

    }

    public String getJudul(){
        return this.judul;
    }

    public int getTahunTerbit(){
        return this.tahunTerbit;
    }

    public void setTahunTerbit(int tahunTerbit) throws IllegalAccessException{
        if(tahunTerbit <= 2026) {
            this.tahunTerbit = tahunTerbit;
        } else{
            throw new IllegalAccessException("Akses pada tahun ini tidak diizinkan");
        }
    }

    void display(){
        System.out.println("Kategori             : Koleksi Umum");
        System.out.println("Koleksi judul        : " + this.judul);
        System.out.println("Koleksi Tahun Terbit : " + this.tahunTerbit);
    }

}
