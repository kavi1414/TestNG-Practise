package testNG;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionTest {

    SoftAssert softAssert = new SoftAssert();

    String actualValue = "Nethmi";

    @Test(priority = 0)
    public void valuesEqualCheck(){
//        if (name.equals("Nethmi")){
//            System.out.println("Name is equal");
//        }else{
//            System.out.println("Name is not Equal");
//        }

        String expectedValue = "Nethmi1";
        System.out.println("Prior to valuesEqualCheck assertion");
        //Assert.assertEquals(actualValue,expectedValue,"Value miss matched" );
        softAssert.assertEquals(actualValue,expectedValue,"Value miss matched" );
        System.out.println("After valuesEqualCheck assertion");
        softAssert.assertAll();//fail unm exception ekak ennanm meka aniwaren dann ona
    }

    @Test(priority = 1)
    public void valuesNotEqualCheck(){
        String expectedValue = "Learn Well";
        System.out.println("Prior to valuesNotEqualCheck assertion");
        //Assert.assertNotEquals(actualValue,expectedValue,"Value matched" );
        softAssert.assertNotEquals(actualValue,expectedValue,"Value matched" );
        System.out.println("After valuesEqualCheck assertion");
    }

    @Test(priority = 2)
    public void trueConditionCheck(){
        System.out.println("Prior to trueConditionCheck assertion");
        //Assert.assertTrue(actualValue.startsWith("N"),"Condition Return a False");
        softAssert.assertTrue(actualValue.startsWith("N"),"Condition Return a False");
        System.out.println("After to trueConditionCheck assertion");
    }

    @Test(priority = 3)
    public void falseConditionCheck(){
        System.out.println("Prior to falseConditionCheck assertion");
        //Assert.assertFalse(actualValue.isBlank(),"Condition Return a True");
        softAssert.assertFalse(actualValue.isBlank(),"Condition Return a True");
        System.out.println("After to falseConditionCheck assertion");
    }
}
