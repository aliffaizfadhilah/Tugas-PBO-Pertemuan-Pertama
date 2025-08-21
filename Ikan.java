/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LeluhurHewan;

/**
 *
 * @author Alif
 */
public class Ikan extends Hewan {

    /**
     * @return the LingkunganHidup
     */
    protected String getLingkunganHidup() {
        return LingkunganHidup;
    }

    /**
     * @param LingkunganHidup the LingkunganHidup to set
     */
    protected void setLingkunganHidup(String LingkunganHidup) {
        this.LingkunganHidup = LingkunganHidup;
    }

    /**
     * @return the JumlahSirip
     */
    protected int getJumlahSirip() {
        return JumlahSirip;
    }

    /**
     * @param JumlahSirip the JumlahSirip to set
     */
    protected void setJumlahSirip(int JumlahSirip) {
        this.JumlahSirip = JumlahSirip;
    }

    /**
     * @return the JumlahMata
     */
    protected int getJumlahMata() {
        return JumlahMata;
    }

    /**
     * @param JumlahMata the JumlahMata to set
     */
    protected void setJumlahMata(int JumlahMata) {
        this.JumlahMata = JumlahMata;
    }

    private String LingkunganHidup;
    private int JumlahSirip;
    private int JumlahMata;

}
