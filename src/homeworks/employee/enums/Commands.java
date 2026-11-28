package homeworks.employee.enums;

public enum Commands {
    EXIT("0", "EXIT"),
    ADD_EMPLOYEE("1", "ADD EMPLOYEE"),
    PRINT_EMPLOYEES("2", "PRINT ALL EMPLOYEES"),
    SEARCH_BY_ID("3", "SEARCH EMPLOYEE BY ID"),
    SEARCH_BY_COMPANY("4", "SEARCH EMPLOYEES BY COMPANY NAME"),
    ADD_COMPANY("5", "ADD COMPANY"),
    PRINT_COMPANIES("6", "PRINT ALL COMPANIES"),
    SEARCH_COMPANY_BY_ID("7", "SEARCH COMPANY BY ID"),
    PRINT_EMPLOYEES_BY_COMPANY_ID("8", "PRINT EMPLOYEES BY COMPANY ID"),
    CHANGE_EMPLOYEE_COMPANY("9", "CHANGE EMPLOYEE COMPANY"),
    PRINT_EMPLOYEE_COMPANY("10", "PRINT EMPLOYEE COMPANY"),
    CHANGE_EMPLOYEE_STATUS("11", "CHANGE EMPLOYEE STATUS"),
    SEARCH_EMPLOYEES_BY_STATUS("12", "SEARCH EMPLOYEES BY STATUS"),
    SEARCH_EMPLOYEES_BY_DEPARTMENT("13", "SEARCH EMPLOYEES BY DEPARTMENT"),
    CHANGE_EMPLOYEE_SALARY("14", "CHANGE EMPLOYEE SALARY"),
    PRINT_AVAILABLE_STATUSES("15", "PRINT AVAILABLE STATUSES"),
    PRINT_AVAILABLE_DEPARTMENTS("16", "PRINT AVAILABLE DEPARTMENTS");

    private final String code;
    private final String label;

    Commands(String code, String label) {
        this.code = code;
        this.label = label;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public static Commands fromCode(String input) {
        if (input == null) {
            return null;
        }
        String trimmed = input.trim();
        for (Commands command : values()) {
            if (command.code.equals(trimmed)) {
                return command;
            }
        }
        return null;
    }
}