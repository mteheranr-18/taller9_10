/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Miguel
 */
public class Pez extends Animal {

    private final String tipoDeAgua;

    public Pez(String especie, String tipoDeAgua) {

        super(especie);
        this.tipoDeAgua = tipoDeAgua;
    }

    public void mostrarDatos() {

        super.mostrarEspecie();
        System.out.println("Tipo de agua: " + tipoDeAgua);
    }
}