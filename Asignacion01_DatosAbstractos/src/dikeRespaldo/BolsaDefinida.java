//package asignacion01_datosabstractos;
//
//import java.util.ArrayList;
//import java.util.Random;
//
//public class BolsaDefinida extends BolsaAbstracta{
//
//    public BolsaDefinida(int tamBolsa, int numObjetos, ArrayList<String> objetos) {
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
//   @Override
//    public void agrega(String objeto) {
//        objetos.add(objeto);
//    }
//    
//    @Override
//    public String remueve() {
//        if (vacia()) return null; 
//        int index = new Random().nextInt(objetos.size());
//        return objetos.remove(index);
//        
//    }
//
//    @Override
//    public void remueve(String objeto) {
//        objetos.remove(objeto);
//    }
//
//    @Override
//    public void limpia() {
//        objetos.clear();
//    }
//
//    @Override
//    public int cuenta(String objeto) {
//        return (int) objetos.stream().filter(f -> f.equals(objeto)).count();
//    }
//
//    @Override
//    public void contiene(String objeto) {
//        objetos.contains(objeto);
//        
//    }
//
//    @Override
//    public ArrayList<String> obtenObjetos() {
//        return objetos;
//        
//    }
//    
//    
//    
//}
