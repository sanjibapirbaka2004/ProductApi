package Product.PRODUCTAPI.SERVICE;

import Product.PRODUCTAPI.MODEL.User;
import Product.PRODUCTAPI.REPOSITORY.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private   UserRepository repo;
    private BCryptPasswordEncoder encoder;
    public UserService(UserRepository repo,BCryptPasswordEncoder encoder){
        this.repo=repo;
        this.encoder=encoder;
    }
    public User register(User user) {

        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }

    public User find(String username) {

        return repo.findByUsername(username);
    }

    public boolean match(String raw, String encoded) {
        return encoder.matches(raw, encoded);
    }


}
