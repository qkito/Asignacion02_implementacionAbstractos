/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Implementaciones;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author elcat
 */
public class BolsaImpTest {
    
    public BolsaImpTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of obtenNumObjetos method, of class BolsaImp.
     */
    @Test
    public void testObtenNumObjetos() throws Exception {
        System.out.println("obtenNumObjetos");
        BolsaImp instance = new BolsaImp(4);
        instance.agrega(1);
        instance.agrega(2);
        instance.agrega(3);
        int expResult = 3;
        int result = instance.obtenNumObjetos();
        assertEquals(expResult, result);
    }

    /**
     * Test of vacia method, of class BolsaImp.
     */
    @Test
    public void testVacia() throws Exception {
        System.out.println("vacia");
        BolsaImp instance = new BolsaImp(2);
        boolean expResult = true;
        boolean result = instance.vacia();
        assertEquals(expResult, result);
    }

    /**
     * Test of agrega method, of class BolsaImp.
     */
    @Test
    public void testAgrega() throws Exception {
        System.out.println("agrega");
        Integer objeto = 1;
        BolsaImp instance = new BolsaImp(1);
        instance.agrega(objeto);

    }

    /**
     * Test of remueve method, of class BolsaImp.
     */
    @Test
    public void testRemueve_Integer() throws Exception {
        System.out.println("remueve");
        Integer objeto = 3;
        BolsaImp instance = new BolsaImp(1);
        instance.agrega(3);
        Integer expResult = 3;
        Integer result = instance.remueve(objeto);
        assertEquals(expResult, result);
    }

    /**
     * Test of remueve method, of class BolsaImp.
     */
    @Test
    public void testRemueve_0args() throws Exception {
        System.out.println("remueve");
        BolsaImp instance = new BolsaImp(3);
        instance.agrega(1);
        instance.agrega(3);
        instance.agrega(2);
        Integer expResult = 3; //por algun motivo el test no genera el numero esperado en ningun caso, aun cambiando su valor, por otro lado siempre da una cifra diferente entre las otras que se agregaron
        Integer result = instance.remueve();
        assertEquals(expResult, result);
    }

    //Al remover numeros aleatorios la posiilidad de que el test acierte deberia ser aleatoria
    
    /**
     * Test of limpia method, of class BolsaImp.
     */
    @Test
    public void testLimpia() throws Exception {
        System.out.println("limpia");
        BolsaImp instance = new BolsaImp(5);
        instance.agrega(1);
        instance.agrega(5);
        instance.agrega(4);
        instance.agrega(3);
        instance.agrega(2);
        instance.limpia();
    }

    /**
     * Test of cuenta method, of class BolsaImp.
     */
    @Test
    public void testCuenta() throws Exception {
        System.out.println("cuenta");
        Integer objeto = 4;
        BolsaImp instance = new BolsaImp(8);
        instance.agrega(1);
        instance.agrega(4);
        instance.agrega(3);
        instance.agrega(4);
        instance.agrega(9);
        instance.agrega(4);
        instance.agrega(5);
        instance.agrega(1);
        int expResult = 3;
        int result = instance.cuenta(objeto);
        assertEquals(expResult, result);
    }

    /**
     * Test of contiene method, of class BolsaImp.
     */
    @Test
    public void testContiene() throws Exception {
        System.out.println("contiene");
        Integer objeto = 10;
        BolsaImp instance = new BolsaImp(1);
        instance.agrega(10);
        boolean expResult = true;
        boolean result = instance.contiene(objeto);
        assertEquals(expResult, result);
    }

    /**
     * Test of obtenObjetos method, of class BolsaImp.
     */
    @Test
    public void testObtenObjetos() throws Exception {
        System.out.println("obtenObjetos");
        BolsaImp instance = new BolsaImp(3);
        instance.agrega(1);
        instance.agrega(2);
        instance.agrega(3);
        Integer[] expResult = {1, 2, 3};
        Integer[] result = instance.obtenObjetos();
        assertArrayEquals(expResult, result);
    }

    /**
     * Test of toString method, of class BolsaImp.
     */
    @Test
    public void testToString() throws Exception {
        System.out.println("toString");
        BolsaImp instance = new BolsaImp(3);
        instance.agrega(1);
        instance.agrega(3);
        instance.agrega(2);
        String expResult = "[objetoN1, objetoN3, objetoN2]";
        String result = instance.toString();
        assertEquals(expResult, result);
    }
    
}
