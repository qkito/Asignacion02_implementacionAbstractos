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
public class CilindroImpTest {
    
    public CilindroImpTest() {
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
     * Test of getRadio method, of class CilindroImp.
     */
    
    @Test
    public void testCalcularArea() {
        System.out.println("CalcularArea");
        CilindroImp instance = new CilindroImp(10, 10);
        double expResult = 314.15;
        double result = instance.CalcularArea();
        assertEquals(expResult, result, 0.1);
        // TODO review the generated test code and remove the default call to fail.

    }

    /**
     * Test of CalcularVolumen method, of class CilindroImp.
     */
    @Test
    public void testCalcularVolumen() {
        System.out.println("CalcularVolumen");
        CilindroImp instance = new CilindroImp(10, 10);
        double expResult = 3141.59;
        double result = instance.CalcularVolumen();
        assertEquals(expResult, result, 0.01);
        // TODO review the generated test code and remove the default call to fail.
    }

    /**
     * Test of toString method, of class CilindroImp.
     */
    @Test
    public void testToString() {
        System.out.println("toString");
        CilindroImp instance = new CilindroImp(10, 10);
        String expResult = "Cilindro Radio: 10.0 Altura: 10.0";
        String result = instance.toString();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
    }
    
    
    
}
