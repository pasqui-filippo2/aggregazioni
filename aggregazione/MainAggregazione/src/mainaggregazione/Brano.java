/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainaggregazione;

/**
 *
 * @author pasqui.filippo
 */
public class Brano {
    private String titolo;
    private String artista;
    protected int durataSecondi;

    public Brano(String titolo, String artista, int durataSecondi) {
        this.titolo = titolo;
        this.artista = artista;
        this.durataSecondi = durataSecondi;
    }
    
    

    @Override
    public String toString() {
        return "Brano{" + "titolo=" + titolo + ", artista=" + artista + ", durataSecondi=" + durataSecondi + '}';
    }
    
    
}
