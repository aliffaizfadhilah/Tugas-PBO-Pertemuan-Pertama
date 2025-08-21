/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LeluhurTumbuhan;

/**
 *
 * @author Alif
 */
public class Dikotil extends Tumbuhan {

    /**
     * @return the JenisBatang
     */
    protected String getJenisBatang() {
        return JenisBatang;
    }

    /**
     * @param JenisBatang the JenisBatang to set
     */
    protected void setJenisBatang(String JenisBatang) {
        this.JenisBatang = JenisBatang;
    }

    /**
     * @return the JenisAkar
     */
    protected String getJenisAkar() {
        return JenisAkar;
    }

    /**
     * @param JenisAkar the JenisAkar to set
     */
    protected void setJenisAkar(String JenisAkar) {
        this.JenisAkar = JenisAkar;
    }

    private String JenisBatang;
    private String JenisAkar;

}
