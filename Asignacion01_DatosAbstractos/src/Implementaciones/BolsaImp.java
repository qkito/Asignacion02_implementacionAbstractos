package Implementaciones;

import asignacion01_datosabstractos.BolsaAbstracta;
import java.util.Random;

public class BolsaImp extends BolsaAbstracta {

    public BolsaImp(int tamBolsa) throws Exception {
        super(tamBolsa);
 
         if(tamBolsa < 0) {
              throw new BolsaException("Ingrese un tamaño de bolsa valido");
            } 
    }
                
    @Override
    public int obtenNumObjetos() {
        return this.numObjetos;
    }

    @Override
    public boolean vacia() {
        return this.numObjetos == 0;
    }

    @Override
    public void agrega(Integer objeto) throws Exception {
        if (numObjetos >= tamBolsa) {
            throw new BolsaException("La bolsa esta llena.");
        }
            objetos[numObjetos] = objeto;
            numObjetos++;  
    }
    
    //remueve un objeto con un parametro
    @Override
    public Integer remueve(Integer objeto) throws Exception {
        if (vacia()) {
            throw new BolsaException("No hay objetos");
        }
        for(int i = 0; i < numObjetos; i++) {
            if (objetos[i].equals(objeto)) {
            Integer Eliminado = objetos[i];
            for (int x = i; x < numObjetos - 1;x++) {
                objetos[x] = objetos[x+1];
            }
            
            objetos[numObjetos - 1] = null;
            numObjetos--;
            return Eliminado;
            }
    } 
        return null;
    }
    
    //remueve un objeto Random
    @Override
    public Integer remueve() throws Exception{
        
        if (vacia()) {
            throw new BolsaException("No hay objetos");
        }
          int index = new Random().nextInt(numObjetos);
          Integer eliminado = objetos[index];
          
          for(int i = index; i < numObjetos -1; i++) {
              objetos[i] = objetos[i+1];
          }
          
          objetos[numObjetos -1] = null;
          numObjetos--;
          return eliminado;   
    }



    @Override
    public void limpia() {
        for (int i = 0; i < numObjetos; i++) {
            objetos[i] = null;
        }
    }

    //Cuenta el nuemero de objetos de un mismo tipo que se añadieron 
    @Override
    public int cuenta(Integer objeto) {
        int contador = 0;
        for(int i = 0; i < numObjetos; i++){
            if (objetos[i].equals(objeto)) {
                contador++;
            }
        }
        return contador;
    }

    @Override
    public boolean contiene(Integer objeto) {
        for(int i = 0; i < numObjetos; i++) {
            if(objetos[i].equals(objeto)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Integer[] obtenObjetos() {
        return objetos;
    }

    @Override
    public String toString() {
        StringBuilder stringB = new StringBuilder("[");      //Clase para construir las cadenas de texto
        for(int i = 0; i < numObjetos; i++) {
            stringB.append("objetoN" + objetos[i]);
            if (i <numObjetos - 1) {
                stringB.append(", ");
            }
        }
        stringB.append("]");
        return stringB.toString();
    } 
}
