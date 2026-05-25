/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.registrationandlogin;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author User
 */
public class RegistrationAndLoginIT {
    
    public RegistrationAndLoginIT() {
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
     * Test of main method, of class RegistrationAndLogin.
     */
    @org.junit.Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        RegistrationAndLogin.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of validUsername method, of class RegistrationAndLogin.
     */
    @org.junit.Test
    public void testValidUsername() {
        System.out.println("validUsername");
        String username = "";
        boolean expResult = false;
        boolean result = RegistrationAndLogin.validUsername(username);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of validPassword method, of class RegistrationAndLogin.
     */
    @org.junit.Test
    public void testValidPassword() {
        System.out.println("validPassword");
        String password = "";
        boolean expResult = false;
        boolean result = RegistrationAndLogin.validPassword(password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of validCellphoneNumber method, of class RegistrationAndLogin.
     */
    @org.junit.Test
    public void testValidCellphoneNumber() {
        System.out.println("validCellphoneNumber");
        String cellphoneNumber = "";
        boolean expResult = false;
        boolean result = RegistrationAndLogin.validCellphoneNumber(cellphoneNumber);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of loginUser method, of class RegistrationAndLogin.
     */
    @org.junit.Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String loginUsername = "";
        String loginPassword = "";
        String registeredUsername = "";
        String registeredPassword = "";
        boolean expResult = false;
        boolean result = RegistrationAndLogin.loginUser(loginUsername, loginPassword, registeredUsername, registeredPassword);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
