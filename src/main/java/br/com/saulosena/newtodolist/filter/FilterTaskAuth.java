package br.com.saulosena.newtodolist.filter;

import at.favre.lib.crypto.bcrypt.BCrypt;
import br.com.saulosena.newtodolist.user.IUserRepository;
import br.com.saulosena.newtodolist.user.UserModel;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Base64;


@Component
public class FilterTaskAuth extends OncePerRequestFilter {

    @Autowired
    private IUserRepository userRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        var servletPath = request.getServletPath();
        if(servletPath.equals("/tasks/")) {

                //Get Auth (User and Password)
                String authorization = request.getHeader("Authorization");

                // If the client does not send a valid header
                if (authorization != null && authorization.startsWith("Basic")) {

                    // And get only the encrypted code
                    String userCredentialsEncrypted = authorization.substring("Basic".length()).trim();

                    //Decode the encrypted code
                    byte[] userCredentialsDecoded = Base64.getDecoder().decode(userCredentialsEncrypted);

                    //And this is for get the credentials of user
                    String userCredentials = new String(userCredentialsDecoded);

                    //Move the user credentials to a vector and get the username and the password
                    String[] vectorCredentials = userCredentials.split(":");
                    String userName = vectorCredentials[0];
                    String userPassword = vectorCredentials[1];

                    //Validate user
                    UserModel user = this.userRepository.findByUsername(userName);
                    if (user == null) {
                        response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
                    } else {
                        //Validate password
                        BCrypt.Result passwordVerify = BCrypt.verifyer().verify(userPassword.toCharArray(), user.getPassword());
                        if (passwordVerify.verified) {
                            request.setAttribute("userID", user.getId());
                            filterChain.doFilter(request, response);
                        } else {
                            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
                        }

                    }
                }
        } else{
            filterChain.doFilter(request, response);
        }
    }
}
