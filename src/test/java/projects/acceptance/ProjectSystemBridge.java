package projects.acceptance;

/**
 * The contract between the acceptance tests and the final-projects system
 * (the third method from class: Interface Bridge).
 * It lists the business actions the stories need and the information the tests need.
 * It says nothing about how the system is implemented.
 */
public interface ProjectSystemBridge {

    // ----- Test environment -----

    /** Returns the system to a known starting state. */
    void resetSystem();

    void addStudent(String id, String fullName, int yearOfStudy);

    void addAdvisor(String username, String password, String fullName);

    // ----- Story 1: add a project -----

    /** Fills in the "Add project" form and confirms it. Returns the project code, or null if rejected. */
    String addProject(String name, String description, String estimatedHours,
                      String firstName, String lastName, String email, String phone,
                      String organization);

    /** The field named in the last rejection message, for example "phone". */
    String getFieldToFix();

    /** The project status: "UNDER_REVIEW", "APPROVED", "REJECTED" or "IN_PROGRESS". */
    String getProjectStatus(String projectCode);

    int countProjectsProposedBy(String email);

    // ----- Actions from the system description -----

    /** The head of the projects division approves a project. */
    boolean approveProject(String projectCode);

    /** An advisor logs in and marks a project he or she wants to supervise. */
    boolean markProjectToSupervise(String username, String password, String projectCode, int priority);

    // ----- Story 2: register to a project -----

    /** Fills in the registration form and confirms it. Returns the access code, or null if it failed. */
    String registerToProject(String projectCode, String[] partnerIds, String advisorName);

    /** The reason for the last failed registration, for example "PROJECT_FULL". */
    String getRegistrationFailureReason();

    int countRegisteredStudents(String projectCode);

    boolean isRegisteredTo(String studentId, String projectCode);

    boolean isRegisteredToAnyProject(String studentId);
}
