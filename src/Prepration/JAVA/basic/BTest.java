package Prepration.JAVA.basic;

public class BTest extends ATest {
    public int common=20;
    BTest(){
        System.out.println("I am in BTest");
    }
    BTest(int i){
      //  super(i);
        System.out.println("I am in BTest :"+i);
    }
    @Override
    public void overrideThisMethod(){
        System.out.println("overrideThisMethod of BTest : "+common);
    }

    public void overrideThisMethodSecond(){
        System.out.println("overrideThisMethodSecond of BTest");
    }

}
