package Prepration.JAVA.basic;

public class ATest {
   public int common=10;
    ATest(){
        System.out.println("I am in ATest");
    }
    ATest(int i){
        System.out.println("I am in ATest with value:"+i);
    }
    public void overrideThisMethod(){
        testThisMethod();
        System.out.println("overrideThisMethod of ATest");
    }

    public void testThisMethod(){
        System.out.println("testThisMethod of ATest");
    }
}
