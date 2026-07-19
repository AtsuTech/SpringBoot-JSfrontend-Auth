package com.project.backend.service;

import java.util.Optional;
import org.springframework.security.core.userdetails.User.UserBuilder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.project.backend.domain.LoginUser;
import com.project.backend.domain.LoginUserRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService{

    private final LoginUserRepository repository;

    public UserDetailsServiceImpl(LoginUserRepository repository){
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
        //Optional<LoginUser> user = repository.findByUsername(username);

        //メールアドレしでログインできるように改変
        Optional<LoginUser> user = repository.findByEmail(username);
        UserBuilder builder = null;
        if(user.isPresent()){
            LoginUser currentUser = user.get();
            builder = org.springframework.security.core.userdetails.User.withUsername(currentUser.getUsername());
            //builder = org.springframework.security.core.userdetails.User.withUsername(username);
            builder.password(currentUser.getPassword());
            builder.roles(currentUser.getRole());
        } else{
            throw new UsernameNotFoundException("ユーザーが見つかりません");
        }
        return builder.build();
    }

}








