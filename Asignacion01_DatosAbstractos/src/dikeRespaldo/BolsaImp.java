//package Implementaciones;
//
//import asignacion01_datosabstractos.BolsaAbstracta;
//import java.util.ArrayList;
//import java.util.Random;
//
//public class BolsaImp extends BolsaAbstracta {
//
//    public BolsaImp(int tamBolsa, int numObjetos) {
//        super(tamBolsa, numObjetos);
//    }
//                
//    @Override
//    public int obtenNumObjetos() {
//        return objetos.size();
//    }
//
//    @Override
//    public boolean vacia() {
//        return objetos.isEmpty();
//    }
//
//    @Override
//    public void agrega(String objeto) {
//        objetos.add(objeto);
//    }
//
//    //remueve un objeto Random
//    @Override
//    public String remueve() {
//        if (vacia()) return null; 
//        int index = new Random().nextInt(objetos.size());
//        return "objeto removido: " + objetos.remove(index);    }
//
//    //remueve un objeto con un parametro
//    @Override
//    public String remueve(String objeto) {
//        objetos.remove(objeto);
//        return "se removio un " + objeto + " con exito";
//    }
//
//    @Override
//    public String limpia() {
//        objetos.clear();
//        return "se limpio la bolsa con exito";
//    }
//
//    
//    //Cuenta el nuemero de objetos de un mismo tipo que se añadieron 
//    @Override
//    public int cuenta(String objeto) {
//        return (int) objetos.stream().filter(f -> f.equals(objeto)).count();
//    }
//
//    @Override
//    public boolean contiene(String objeto) {
//        return objetos.contains(objeto);
//        
//    }
//
//    @Override
//    public ArrayList<String> obtenObjetos() {
//        return objetos;
//    }
//   
//    
//}
