package util;

public class AccessValidator {

    public static void checkAdminAccess(String role)
            throws UnauthorizedAccessException {

        if (role == null || !role.equals("Admin")) {

            throw new UnauthorizedAccessException(
                    "Access Denied! Only Admin can perform this action."
            );
        }

        System.out.println("Access Granted! Welcome Admin.");
    }
}
