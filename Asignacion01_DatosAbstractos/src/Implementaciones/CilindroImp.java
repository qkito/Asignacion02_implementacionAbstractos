package Implementaciones;

import asignacion01_datosabstractos.CilindroAbstracto;

public class CilindroImp extends CilindroAbstracto{

    public CilindroImp(double radio, double altura) {
        
        super(radio, altura);
        
        if (radio < 0 || altura < 0) {
            throw new IllegalArgumentException("a");
            }
        
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    
    
    @Override
    public double CalcularArea() {
        return (Math.PI*radio*radio); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public double CalcularVolumen() {
        return Math.PI * Math.pow(radio, 2)*altura;
    }

    @Override
    public String toString() {
        return "Cilindro Radio: " + getRadio() + " Altura: " + getAltura();
    }
    
    
    
}
