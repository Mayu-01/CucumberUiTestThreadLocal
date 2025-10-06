import org.junit.runner.JUnitCore;

public class ParallelTestRunner{
        public static void main(String[] args) {
                //sequential run//
//                JUnitCore.runClasses(TestRunner.class);
//                JUnitCore.runClasses(TestRunner1.class);
                //parallel execution
                Thread loginThread=new Thread(()-> JUnitCore.runClasses(TestRunner.class));
                Thread loginThread1=new Thread(()->JUnitCore.runClasses(TestRunner1.class));
                loginThread.start();
                loginThread1.start();
                       }
}
