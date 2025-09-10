package asignacion01_datosabstractos;

import Implementaciones.BolsaImp;
import Implementaciones.CilindroImp;
import java.util.Arrays;

public class Asignacion01_DatosAbstractos {

    public static void main(String[] args) throws Exception {
        
            CilindroImp cilindro1 = new CilindroImp(12, 2);

            System.out.println("Area: " + cilindro1.CalcularArea());
            System.out.println("Volumen: " + cilindro1.CalcularVolumen());
            System.out.println(cilindro1.toString());
            
            System.out.println("--------------------------");
            
            BolsaImp bolsita = new BolsaImp(5);
            //Agregar objetos a la bolsa
            bolsita.agrega(1);
            bolsita.agrega(2);
            bolsita.agrega(2);
            bolsita.agrega(3);
            bolsita.agrega(4);
            
            
            System.out.println("numObjetos" + bolsita.obtenNumObjetos());
            System.out.println(bolsita.contiene(1));
            System.out.println(bolsita.cuenta(2));
            System.out.println(bolsita.vacia());
            System.out.println(bolsita.remueve(3));
            System.out.println(bolsita.remueve());
            System.out.println(bolsita.cuenta(4));
            System.out.println(Arrays.toString(bolsita.obtenObjetos()));
            System.out.println(bolsita.toString());
            bolsita.limpia();
            System.out.println(bolsita.toString());
            System.out.println(Arrays.toString(bolsita.obtenObjetos()));
            
            
    }
    
}
