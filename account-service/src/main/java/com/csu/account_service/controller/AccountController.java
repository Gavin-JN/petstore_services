package com.csu.account_service.controller;


import com.csu.account_service.common.CommonResponse;
import com.csu.account_service.entity.Account;
import com.csu.account_service.entity.User;
import com.csu.account_service.service.AccountService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotBlank;
import me.zhyd.oauth.config.AuthConfig;
import me.zhyd.oauth.model.AuthCallback;
import me.zhyd.oauth.model.AuthResponse;
import me.zhyd.oauth.model.AuthUser;
import me.zhyd.oauth.request.AuthGithubRequest;
import me.zhyd.oauth.request.AuthRequest;
import me.zhyd.oauth.utils.AuthStateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@CrossOrigin(origins = "http://192.168.182.128:5173")
@RestController
@Validated
@RequestMapping("/api/accounts")

public class AccountController {

    private static final String SECRET_KEY = "12345678901234567890123456789012"; // 32 字符
    private final long EXPIRATION_TIME = 86400000; // 24小时
    private final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    @Autowired
    private AccountService accountService;

    @GetMapping()
    public CommonResponse<Object> login(@RequestBody @Validated Account account) throws NoSuchAlgorithmException {
        return accountService.login(account);
    }

    @PutMapping()
    public CommonResponse<Object> update(@RequestBody @Validated User user) {
        return accountService.update(user);
    }

    @PostMapping()
    public CommonResponse<Object> register(@RequestBody @Validated User user) throws NoSuchAlgorithmException {
        return accountService.register(user);
    }

    @DeleteMapping()
    public CommonResponse<Object> signOut() {
        return accountService.signOut();
    }

    @GetMapping("/status")
    public CommonResponse<Object> ifLogin() {
        return accountService.ifLogin();
    }

    @GetMapping("/users")
    public CommonResponse<Object> getUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return accountService.getUser(username);
    }

    @PostMapping("/sessions")
    public CommonResponse<Object> isNameExited(@RequestParam("username") @NotBlank(message = "用户名不能为空") String name) {
        return accountService.isNameExit(name);
    }

    @RequestMapping("/oauth/render")
    public void renderAuth(HttpServletResponse response) throws IOException {
        String state = AuthStateUtils.createState();
        String url = getAuthRequest().authorize(state) + "&prompt=consent";

        System.out.println("Redirecting to: " + url);
        response.sendRedirect(url);

    }

    @GetMapping("/oauth/callback")
    public Object login(AuthCallback callback) {
        AuthRequest authRequest = getAuthRequest();
        AuthResponse<AuthUser> response = authRequest.login(callback);
        if (response.ok()) {
            AuthUser user = response.getData();
            String token = Jwts.builder()
                    .setSubject(user.getUsername())
                    .setIssuedAt(new Date())
                    .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                    .signWith(key, SignatureAlgorithm.HS256)
                    .compact();

            Map<String, Object> result = new HashMap<>();
            result.put("token", token);
            result.put("user", user);
            accountService.changeIfLogin();
            if(accountService.ifFindUsername(user.getUsername())){
                System.out.println("nfnfnfnfnfnffnfn");
            }
            else{
                User user1=new User();
                user1.setUsername(user.getUsername());
                accountService.insertUserB(user1);
            }
            return result;
        } else {
            return Collections.singletonMap("error", response.getMsg());
        }
    }

    private AuthRequest getAuthRequest() {
        return new AuthGithubRequest(AuthConfig.builder()
                .clientId("Ov23liXmgTZoY1sGeum5")
                .clientSecret("3144004d9041a54397828a9e64f671b7b01189e5")
                .redirectUri("http://localhost:5173/oauth/callback")
                .build());
    }

}
