/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainaggregazione;

import java.util.ArrayList;

/**
 *
 * @author pasqui.filippo
 */
public class Playlist {
    private String nome;
    private String proprietario;
    private int durataTot;
    private ArrayList<Brano> brani= new ArrayList<>();

    public Playlist(String nome, String proprietario) {
        this.nome = nome;
        this.proprietario = proprietario;
    }
    
    public void aggiungi(Brano song){
        brani.add(song);
    }
    
    public void rimuovi(Brano song){
        brani.add(song);
    }
    
    public ArrayList<Brano> getBrani(){
        return this.brani;
    }
    
    public int calcolaDurata(int seconda){
        durataTot+=durataSecondi;
    }

    @Override
    public String toString() {
        return "Playlist{" + "nome=" + nome + ", proprietario=" + proprietario + ", brani=" + brani + '}';
    }

   
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
