package homeworks.employee;

public enum Command {
    EXIT("0", "EXIT"),
    ADD_EMPLOYEE("1", "ADD EMPLOYEE"),
    PRINT_EMPLOYEES("2", "PRINT ALL EMPLOYEE"),
    SEARCH_BY_ID("3", "SEARCH EMPLOYEE BY ID"),
    SEARCH_BY_COMPANY("4", "SEARCH EMPLOYEE BY COMPANY NAME"),
    SEARCH_BY_MIN_SALARY("5", "SEARCH EMPLOYEES BY MINIMUM SALARY"),
    DELETE_BY_ID("6", "DELETE EMPLOYEE BY ID"),
    ADD_COMPANY("7", "ADD COMPANY"),
    PRINT_COMPANIES("8", "PRINT ALL COMPANIES"),
    SEARCH_COMPANY_BY_ID("9", "SEARCH COMPANY BY ID"),
    PRINT_EMPLOYEES_BY_COMPANY_ID("10", "PRINT EMPLOYEES BY COMPANY ID"),
    CHANGE_EMPLOYEE_COMPANY("11", "CHANGE EMPLOYEE COMPANY"),
    PRINT_EMPLOYEE_COMPANY("12", "PRINT EMPLOYEE COMPANY"),
    COUNT_EMPLOYEES_BY_COMPANY("13", "COUNT EMPLOYEES BY COMPANY"),
    TOTAL_SALARY_BY_COMPANY("14", "CALCULATE TOTAL SALARY BY COMPANY"),
    HIGHEST_PAID_EMPLOYEE("15", "FIND HIGHEST PAID EMPLOYEE"),
    DELETE_COMPANY("16", "DELETE COMPANY");

    private final String code;
    private final String description;

    Command(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static Command fromCode(String input) {
        if (input == null) {
            return null;
        }
        String trimmed = input.trim();
        for (Command command : values()) {
            if (command.code.equals(trimmed)) {
                return command;
            }
        }
        return null;
    }
}