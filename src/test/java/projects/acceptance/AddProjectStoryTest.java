package projects.acceptance;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;

/** Story 1: add a project. Tests T1 and T2. */
public class AddProjectStoryTest extends ProjectSystemTest {

    // T1: all the required fields are filled in, and the proposer confirms
    @Test
    public void testAddProjectWithAllDetails() {
        String code = addProject("Campus parking coordination system",
                "An app that shows free parking spots on campus", "300",
                "Dana", "Levi", "dana.levi@example.ac.il", "052-1234567",
                "The College - Computer Science Department");

        assertNotNull("A project code should be issued", code);
        assertEquals("UNDER_REVIEW", getProjectStatus(code));
        assertEquals(1, countProjectsProposedBy("dana.levi@example.ac.il"));
    }

    // T2: the phone (a required field) is empty
    @Test
    public void testAddProjectWithoutPhone() {
        String code = addProject("Course summaries sharing app",
                "A repository of course summaries", "250",
                "Noam", "Peretz", "noam.peretz@example.ac.il", "",
                "The College - Computer Science Department");

        assertNull("No project code should be issued", code);
        assertEquals("phone", getFieldToFix());
        assertEquals(0, countProjectsProposedBy("noam.peretz@example.ac.il"));
    }
}
