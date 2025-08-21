/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LeluhurTumbuhan;

/**
 *
 * @author Alif
 */
public class Kaktus extends Dikotil {

    /**
     * @return the Habitat
     */
    protected String getHabitat() {
        return Habitat;
    }

    /**
     * @param Habitat the Habitat to set
     */
    protected void setHabitat(String Habitat) {
        this.Habitat = Habitat;
    }

    /**
     * @return the Umur
     */
    protected String getUmur() {
        return Umur;
    }

    /**
     * @param Umur the Umur to set
     */
    protected void setUmur(String Umur) {
        this.Umur = Umur;
    }

    /**
     * @return the BagianUnik
     */
    protected String getBagianUnik() {
        return BagianUnik;
    }

    /**
     * @param BagianUnik the BagianUnik to set
     */
    protected void setBagianUnik(String BagianUnik) {
        this.BagianUnik = BagianUnik;
    }

    /**
     * @return the Umur
     */
    private String BagianUnik;
    private String Umur;
    private String Habitat;

    public static void main(String[] args) {
        Kaktus uban = new Kaktus();

        uban.setJenisBatang("Kambium");
        uban.setJenisAkar("Tunggang");
        uban.setCaraMendapatkanMakanan("Fotosintesis");
        uban.setHabitat("Daerah Kering Bebatuan");
        uban.setCaraBergerak("Tidak bisa Bergerak");
        uban.setBagianUnik("Uban atau Rambut Putih");
        uban.setUmur("100 - 200 tahun");

        System.out.println("Kaktus uban adalah salah satu tumbuhan yang bisa " + uban.getCaraMendapatkanMakanan()
                + " juga sama seperti tumbuhan lainnya yang " + uban.getCaraBergerak());

        System.out.println("Kaktus termasuk ke dalam dikotil yang berbatang " + uban.getJenisBatang()
                + " juga memiliki akar " + uban.getJenisAkar());

        System.out.println("Kaktus uban memiliki keunikan yaitu " + uban.getBagianUnik()
                + ". Dia biasanya ada di " + uban.getHabitat()
                + " serta memiliki umur yang cukup lama sekitar " + uban.getUmur());

    }
}
