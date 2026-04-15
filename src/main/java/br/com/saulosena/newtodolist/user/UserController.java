package br.com.saulosena.newtodolist.user;


import at.favre.lib.crypto.bcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private IUserRepository userRepository;

    /**
     * Body
     */

    //Creating a new user
    @PostMapping("/")
    public ResponseEntity create(@RequestBody UserModel userModel){
        UserModel user = this.userRepository.findByUsername(userModel.getUsername());
        if(user != null){

            // Return error mensager and HTTP Status Code
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("This user already exists");
        }

        //Encrypting the password
       String passwordHashred = BCrypt.withDefaults()
               .hashToString(12, userModel.getPassword().toCharArray());

        userModel.setPassword(passwordHashred);

        UserModel userCreated = this.userRepository.save(userModel);
        //HTTP Status Code created
        return ResponseEntity.status(HttpStatus.CREATED).body(userCreated);
    }

}
