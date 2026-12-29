package Product.PRODUCTAPI.CONTROLLER;

import Product.PRODUCTAPI.MODEL.User;
import Product.PRODUCTAPI.SECURITYCONG.JwtUtil;
import Product.PRODUCTAPI.SERVICE.ProductService;
import Product.PRODUCTAPI.SERVICE.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.method.P;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class UserController {
    @Autowired
    private final UserService service;
    public UserController(UserService service){
        this.service=service;
    }
    @PostMapping("/register")
    public String register(@RequestBody User u) {
        service.register(u);
        return "Registered";
    }

    @PostMapping("/login")
    public String login(@RequestBody User u) {
        User db = service.find(u.getUsername());
        if (db!=null && service.match(u.getPassword(),db.getPassword()))
            return JwtUtil.generate(db.getUsername(),db.getRole());
        return "Invalid";
    }
}
