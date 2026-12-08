package projects.acceptance;

/**
 * The bridge to the real final-projects system.
 * The system has not been written yet, so every method stops with an exception.
 * When the system exists, each method will call the matching action in the system.
 */
public class RealProjectSystemBridge implements ProjectSystemBridge {

    private UnsupportedOperationException systemNotAvailable() {
        return new UnsupportedOperationException("The final-projects system has not been built yet");
    }

    public void resetSystem() {
        throw systemNotAvailable();
    }

    public void addStudent(String id, String fullName, int yearOfStudy) {
        throw systemNotAvailable();
    }

    public void addAdvisor(String username, String password, String fullName) {
        throw systemNotAvailable();
    }

    public String addProject(String name, String description, String estimatedHours,
                             String firstName, String lastName, String email, String phone,
                             String organization) {
        throw systemNotAvailable();
    }

    public String getFieldToFix() {
        throw systemNotAvailable();
    }

    public String getProjectStatus(String projectCode) {
        throw systemNotAvailable();
    }

    public int countProjectsProposedBy(String email) {
        throw systemNotAvailable();
    }

    public boolean approveProject(String projectCode) {
        throw systemNotAvailable();
    }

    public boolean markProjectToSupervise(String username, String password, String projectCode, int priority) {
        throw systemNotAvailable();
    }

    public String registerToProject(String projectCode, String[] partnerIds, String advisorName) {
        throw systemNotAvailable();
    }

    public String getRegistrationFailureReason() {
        throw systemNotAvailable();
    }

    public int countRegisteredStudents(String projectCode) {
        throw systemNotAvailable();
    }

    public boolean isRegisteredTo(String studentId, String projectCode) {
        throw systemNotAvailable();
    }

    public boolean isRegisteredToAnyProject(String studentId) {
        throw systemNotAvailable();
    }
}
