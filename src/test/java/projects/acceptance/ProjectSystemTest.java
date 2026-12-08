package projects.acceptance;

import org.junit.Before;

/**
 * Parent class of the story tests.
 * It holds an object that implements ProjectSystemBridge and passes every action to it.
 * The story tests call only these methods, so they do not change when the bridge changes.
 */
public abstract class ProjectSystemTest {

    private ProjectSystemBridge bridge;

    @Before
    public void setUp() {
        // The bridge is chosen in the run configuration: -Dbridge=stub (default) or -Dbridge=real
        setBridge(System.getProperty("bridge", "stub"));
        bridge.resetSystem();
    }

    public void setBridge(String type) {
        if ("stub".equals(type)) {
            bridge = new StubProjectSystemBridge();
        } else if ("real".equals(type)) {
            bridge = new RealProjectSystemBridge();
        } else {
            throw new IllegalArgumentException("Unknown bridge: " + type);
        }
    }

    // ----- Delegating methods -----

    public void addStudent(String id, String fullName, int yearOfStudy) {
        bridge.addStudent(id, fullName, yearOfStudy);
    }

    public void addAdvisor(String username, String password, String fullName) {
        bridge.addAdvisor(username, password, fullName);
    }

    public String addProject(String name, String description, String estimatedHours,
                             String firstName, String lastName, String email, String phone,
                             String organization) {
        return bridge.addProject(name, description, estimatedHours,
                firstName, lastName, email, phone, organization);
    }

    public String getFieldToFix() {
        return bridge.getFieldToFix();
    }

    public String getProjectStatus(String projectCode) {
        return bridge.getProjectStatus(projectCode);
    }

    public int countProjectsProposedBy(String email) {
        return bridge.countProjectsProposedBy(email);
    }

    public boolean approveProject(String projectCode) {
        return bridge.approveProject(projectCode);
    }

    public boolean markProjectToSupervise(String username, String password, String projectCode, int priority) {
        return bridge.markProjectToSupervise(username, password, projectCode, priority);
    }

    public String registerToProject(String projectCode, String[] partnerIds, String advisorName) {
        return bridge.registerToProject(projectCode, partnerIds, advisorName);
    }

    public String getRegistrationFailureReason() {
        return bridge.getRegistrationFailureReason();
    }

    public int countRegisteredStudents(String projectCode) {
        return bridge.countRegisteredStudents(projectCode);
    }

    public boolean isRegisteredTo(String studentId, String projectCode) {
        return bridge.isRegisteredTo(studentId, projectCode);
    }

    public boolean isRegisteredToAnyProject(String studentId) {
        return bridge.isRegisteredToAnyProject(studentId);
    }
}
