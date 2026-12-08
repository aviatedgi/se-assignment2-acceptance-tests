package projects.acceptance;

import org.junit.runner.Description;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

/**
 * Runs all the story tests and prints one line for each test.
 * Used by run-acceptance.sh and run-acceptance.bat.
 */
public class AcceptanceRunner {

    public static void main(String[] args) {
        System.out.println("Bridge: " + System.getProperty("bridge", "stub"));

        JUnitCore junit = new JUnitCore();
        junit.addListener(new RunListener() {
            private boolean failed;

            public void testStarted(Description test) {
                failed = false;
            }

            public void testFailure(Failure failure) {
                failed = true;
                System.out.println("FAILED  " + name(failure.getDescription()));
                System.out.println("        " + failure.getException());
            }

            public void testFinished(Description test) {
                if (!failed) {
                    System.out.println("PASSED  " + name(test));
                }
            }
        });

        Result result = junit.run(AddProjectStoryTest.class, RegisterToProjectStoryTest.class);
        int passed = result.getRunCount() - result.getFailureCount();
        System.out.println("Tests run: " + result.getRunCount()
                + ", passed: " + passed + ", failed: " + result.getFailureCount());
    }

    private static String name(Description test) {
        return test.getTestClass().getSimpleName() + "." + test.getMethodName();
    }
}
