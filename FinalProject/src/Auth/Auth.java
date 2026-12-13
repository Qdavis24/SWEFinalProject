package Auth;

import User.*;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import javax.security.sasl.AuthenticationException;

public class Auth {

    private static final Log log = LogFactory.getLog(Auth.class);
    private static User loggedInUser;

    private static BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public static UserModel userModel = new UserModel();

    public static User createUser(String username, String password, User.Role role) {
        User.validatePassword(password);
        var user = new User(username, encoder.encode(password), role);
        user.setId(UserModel.addUser(user));
        loggedInUser = user;
        return user;
    }

    public static User loginUser(String username, String password) throws AuthenticationException {
        var user = userModel.getUserByUsername(username);
        if (user != null && encoder.matches(password, user.getHashedPassword())) {
            loggedInUser = user;
            return loggedInUser;
        } else {
            throw new AuthenticationException("Credentials are incorrect");
        }
    }

    public static void logout() {
        loggedInUser = null;
    }

    public static User getLoggedInUser() {
        return loggedInUser;
    }

}
