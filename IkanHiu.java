/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LeluhurHewan;

/**
 *
 * @author Alif
 */
public class IkanHiu extends Ikan {

    /**
     * @return the PeranEkologis
     */
    protected String getPeranEkologis() {
        return PeranEkologis;
    }

    /**
     * @param PeranEkologis the PeranEkologis to set
     */
    protected void setPeranEkologis(String PeranEkologis) {
        this.PeranEkologis = PeranEkologis;
    }

    /**
     * @return the JenisKerangka
     */
    protected String getJenisMakanan() {
        return JenisMakanan;
    }

    /**
     * @param JenisKerangka the JenisKerangka to set
     */
    protected void setJenisMakanan(String JenisKerangka) {
        this.JenisMakanan = JenisKerangka;
    }

    /**
     * @return the JenisSisik
     */
    protected String getJenisSisik() {
        return JenisSisik;
    }

    /**
     * @param JenisSisik the JenisSisik to set
     */
    protected void setJenisSisik(String JenisSisik) {
        this.JenisSisik = JenisSisik;
    }

    /**
     * @return the KisaranUmur
     */
    protected String getKisaranUmur() {
        return KisaranUmur;
    }

    /**
     * @param KisaranUmur the KisaranUmur to set
     */
    protected void setKisaranUmur(String KisaranUmur) {
        this.KisaranUmur = KisaranUmur;
    }

    private String PeranEkologis;
    private String JenisMakanan;
    private String JenisSisik;
    private String KisaranUmur;

    public static void main(String[] args) {
        IkanHiu paus = new IkanHiu();

        paus.setCaraBergerak("Berenang");
        paus.setAlatPernapasan("Insang");
        paus.setLingkunganHidup("Air Laut Tropis");
        paus.setCaraBerkembangbiak("Ovovivipar");
        paus.setJumlahSirip(5);
        paus.setJumlahMata(2);
        paus.setPeranEkologis("Jinak dan tidak berbahaya");
        paus.setJenisMakanan("Planton dan ikan kecil");
        paus.setJenisSisik("Pola Tutul Putih di tubuhnya");
        paus.setKisaranUmur("70-100 tahun");

        System.out.println("Ikan Hiu Paus termasuk hewan dengan cara bergerak melalui " + paus.getCaraBergerak()
                + ". Dia termasuk ke dalam hewan yang menggunakan " + paus.getAlatPernapasan()
                + ". Hiu Paus juga dapat berkembangbiak dengan cara " + paus.getCaraBerkembangbiak());
        
        System.out.println("Hiu Paus adalah ikan yang mempunyai habitat di " + paus.getLingkunganHidup()
                + ". Yang memiliki jumlah sirip " + paus.getJumlahSirip()
                + ". Serta memiliki mata sebanyak " + paus.getJumlahMata() + " pada umumnya.");

        System.out.println("Hiu Paus adalah salah satu hewan " + paus.getPeranEkologis()
                + ". Dengan Kisaran Umur " + paus.getKisaranUmur()
                + ". Hiu paus memakan " + paus.getJenisMakanan()
                + " serta memiliki keunikan yaitu " + paus.getJenisSisik());

    }

}
