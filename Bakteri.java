/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LeluhurMonera;

/**
 *
 * @author Alif
 */
public class Bakteri extends Monera {

    /**
     * @return the DindingSel
     */
    protected String getDindingSel() {
        return DindingSel;
    }

    /**
     * @param DindingSel the DindingSel to set
     */
    protected void setDindingSel(String DindingSel) {
        this.DindingSel = DindingSel;
    }

    /**
     * @return the JumlahRna
     */
    protected int getJumlahRna() {
        return JumlahRna;
    }

    /**
     * @param JumlahRna the JumlahRna to set
     */
    protected void setJumlahRna(int JumlahRna) {
        this.JumlahRna = JumlahRna;
    }

    /**
     * @return the MembranPlasma
     */
    protected String getMembranPlasma() {
        return MembranPlasma;
    }

    /**
     * @param MembranPlasma the MembranPlasma to set
     */
    protected void setMembranPlasma(String MembranPlasma) {
        this.MembranPlasma = MembranPlasma;
    }

    private String DindingSel;
    private int JumlahRna;
    private String MembranPlasma;

}
