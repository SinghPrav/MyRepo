package Prepration.JAVA.basic;

public class CTest {
    public static void main(String[] args) {

      /*  BTest bTest = new BTest();
        bTest.overrideThisMethod();
        System.out.println("**********common******"+ bTest.common);

        BTest bTest1 = new BTest(4);
        bTest1.overrideThisMethodSecond();

        System.out.println("******BTest reference BTest's object check**********"+ bTest1.common);*/

        ATest aTest = new BTest();
        aTest.overrideThisMethod();

       /* System.out.println("******ATest reference and BTest's Objectcheck for common**********"+ aTest.common);

        ATest aTest1 = new ATest();
        aTest1.overrideThisMethod();
        System.out.println("******ATest reference and ATest's Objectcheck**********"+ aTest1.common);
*/
    }
}
