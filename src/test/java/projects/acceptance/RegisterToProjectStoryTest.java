package projects.acceptance;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

/** Story 2: register to a project. Tests T3 and T4. */
public class RegisterToProjectStoryTest extends ProjectSystemTest {

    private String projectCode;

    // Starting state: three third-year students, an advisor,
    // and an approved project that the advisor marked
    @Before
    public void prepareProject() {
        addStudent("000000018", "Noa Avraham", 3);
        addStudent("000000026", "Yossi Mizrahi", 3);
        addStudent("000000034", "Tamar Ben David", 3);
        addAdvisor("rina.cohen", "Rina2026", "Rina Cohen");

        projectCode = addProject("Lab queue management system",
                "Booking turns at the lab stations", "280",
                "Ori", "Shalev", "ori.shalev@example.ac.il", "054-1112233",
                "A private software company");
        assertNotNull("Test setup failed: the project was not added", projectCode);
        assertTrue("Test setup failed: the project was not approved",
                approveProject(projectCode));
        assertTrue("Test setup failed: the advisor could not mark the project",
                markProjectToSupervise("rina.cohen", "Rina2026", projectCode, 1));
    }

    // T3: two eligible students and an advisor who agreed
    @Test
    public void testRegisterPairSuccessfully() {
        String accessCode = registerToProject(projectCode,
                new String[] {"000000018", "000000026"}, "Rina Cohen");

        assertNotNull("An access code should be issued", accessCode);
        assertEquals(2, countRegisteredStudents(projectCode));
        assertTrue(isRegisteredTo("000000018", projectCode));
        assertTrue(isRegisteredTo("000000026", projectCode));
    }

    // T4: the project already has two students
    @Test
    public void testRegisterToFullProject() {
        String firstPair = registerToProject(projectCode,
                new String[] {"000000018", "000000026"}, "Rina Cohen");
        assertNotNull("Test setup failed: the first pair could not register", firstPair);

        String accessCode = registerToProject(projectCode,
                new String[] {"000000034"}, "Rina Cohen");

        assertNull("No access code should be issued", accessCode);
        assertEquals("PROJECT_FULL", getRegistrationFailureReason());
        assertEquals(2, countRegisteredStudents(projectCode));
        assertFalse(isRegisteredToAnyProject("000000034"));
    }
}
