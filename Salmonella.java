/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LeluhurMonera;

/**
 *
 * @author Alif
 */
public class Salmonella extends Bakteri {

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
     * @return the PertahananDiri
     */
    protected String getPertahananDiri() {
        return PertahananDiri;
    }

    /**
     * @param PertahananDiri the PertahananDiri to set
     */
    protected void setPertahananDiri(String PertahananDiri) {
        this.PertahananDiri = PertahananDiri;
    }

    /**
     * @return the BentukSel
     */
    protected String getBentukSel() {
        return BentukSel;
    }

    /**
     * @param BentukSel the BentukSel to set
     */
    protected void setBentukSel(String BentukSel) {
        this.BentukSel = BentukSel;
    }
    private String Habitat;
    private String PertahananDiri;
    private String BentukSel;

    public static void main(String[] args) {
        Salmonella telur = new Salmonella();

        telur.setCaraBerkembangbiak("Membelah Diri");
        telur.setUkuran("Sangat Kecil");
        telur.setJumlahSel("Terdiri dari Satu Sel Tunggal atau Uniseluler");
        telur.setDindingSel("Peptodoglikan atau Dinding sel");
        telur.setMembranPlasma("Membran Plasma");
        telur.setJumlahRna(3);
        telur.setBentukSel("Basil atau Batang");
        telur.setPertahananDiri("Asam dan Dingin");
        telur.setHabitat("Cangkang Telur");

        System.out.println("Bakteri Salmonella adalah kingdom monera yang " + telur.getJumlahSel()
                + ". Salmonella memiliki ukuran " + telur.getUkuran()
                + " dengan cara berkembangbiak " + telur.getCaraBerkembangbiak());

        System.out.println("Salmonella adalah bakteri yang memiliki " + telur.getDindingSel()
                + ". Dia juga memiliki " + telur.getMembranPlasma()
                + " serta memiliki RNA sebanyak " + telur.getJumlahRna());

        System.out.println("Bentuk Sel Salmonella adalah " + telur.getBentukSel()
                + ". Salmonella meiliki kekebalan terhadap " + telur.getPertahananDiri()
                + " dan biasanya hidup di sekitar " + telur.getHabitat());

    }
}
