package projects.acceptance;

/**
 * Temporary implementation of the bridge (stub).
 * It does not implement the system. It returns predefined answers for the
 * scenarios of tests T1-T4, so the tests can compile and run before the system exists.
 * Any other call throws an exception: the behavior is not implemented yet.
 */
public class StubProjectSystemBridge implements ProjectSystemBridge {

    private String fieldToFix;
    private String failureReason;

    public void resetSystem() {
        fieldToFix = null;
        failureReason = null;
    }

    public void addStudent(String id, String fullName, int yearOfStudy) {
    }

    public void addAdvisor(String username, String password, String fullName) {
    }

    public String addProject(String name, String description, String estimatedHours,
                             String firstName, String lastName, String email, String phone,
                             String organization) {
        if (name.equals("Campus parking coordination system")) {     // T1
            return "P-1001";
        }
        if (name.equals("Course summaries sharing app")) {           // T2
            fieldToFix = "phone";
            return null;
        }
        if (name.equals("Lab queue management system")) {            // T3, T4
            return "P-2001";
        }
        throw notImplemented();
    }

    public String getFieldToFix() {
        return fieldToFix;
    }

    public String getProjectStatus(String projectCode) {
        if (projectCode.equals("P-1001")) {
            return "UNDER_REVIEW";
        }
        throw notImplemented();
    }

    public int countProjectsProposedBy(String email) {
        if (email.equals("dana.levi@example.ac.il")) {
            return 1;
        }
        if (email.equals("noam.peretz@example.ac.il")) {
            return 0;
        }
        throw notImplemented();
    }

    public boolean approveProject(String projectCode) {
        return projectCode.equals("P-2001");
    }

    public boolean markProjectToSupervise(String username, String password, String projectCode, int priority) {
        return username.equals("rina.cohen") && projectCode.equals("P-2001");
    }

    public String registerToProject(String projectCode, String[] partnerIds, String advisorName) {
        if (partnerIds.length == 2 && partnerIds[0].equals("000000018")
                && partnerIds[1].equals("000000026")) {                // T3, and the first pair in T4
            return "AC-2001";
        }
        if (partnerIds.length == 1 && partnerIds[0].equals("000000034")) {   // T4
            failureReason = "PROJECT_FULL";
            return null;
        }
        throw notImplemented();
    }

    public String getRegistrationFailureReason() {
        return failureReason;
    }

    public int countRegisteredStudents(String projectCode) {
        if (projectCode.equals("P-2001")) {
            return 2;
        }
        throw notImplemented();
    }

    public boolean isRegisteredTo(String studentId, String projectCode) {
        return projectCode.equals("P-2001")
                && (studentId.equals("000000018") || studentId.equals("000000026"));
    }

    public boolean isRegisteredToAnyProject(String studentId) {
        return studentId.equals("000000018") || studentId.equals("000000026");
    }

    private UnsupportedOperationException notImplemented() {
        return new UnsupportedOperationException("Stub: not implemented yet");
    }
}
