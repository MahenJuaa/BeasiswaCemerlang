/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import interfaces.CandidateInterface;

public class Candidate implements CandidateInterface{
    private int id;
    private String name;
    private String path;
    private double ipk; 
    private double portofolio;
    private double wawancara;
    public Candidate(){}
    public Candidate(String name, String path, double ipk, double portofolio, double ipkwawancara){
        this.name = name;
        this.path = path;
        this.ipk = ipk;
        this.portofolio = portofolio;
        this.wawancara = wawancara;
    }
    
    @Override
    public double calculateScore(){
        return (ipk + portofolio + wawancara) / 3;
    }
    
    @Override
    public String getStatus(){
        return calculateScore() >= 82.5
                ? "LULUS"
                : "TIDAK DITERIMA";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    public double getPortofolio() {
        return portofolio;
    }

    public void setPortofolio(double portofolio) {
        this.portofolio = portofolio;
    }

    public double getWawancara() {
        return wawancara;
    }

    public void setWawancara(double wawancara) {
        this.wawancara = wawancara;
    }
   
}
