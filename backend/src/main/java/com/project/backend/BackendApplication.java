package com.project.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;



//
import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
// import org.springframework.boot.SpringApplication;
// import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.project.backend.domain.LoginUser;
import com.project.backend.domain.LoginUserRepository;
//import com.project.backend.database.PostdatabaseApplication;
import com.project.backend.domain.Post;
import com.project.backend.domain.PostRepository;

//

@SpringBootApplication
public class BackendApplication implements CommandLineRunner{

	private static final Logger logger = LoggerFactory.getLogger(BackendApplication.class);
    private final PostRepository repository;
    private final LoginUserRepository userRepository;
    public BackendApplication(PostRepository repository,LoginUserRepository userRepository){
        this.repository = repository;
        this.userRepository = userRepository;
    }

	//ここは元からあった記述
	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}

	//CommandLineRunnerのメソッドをオーバーライド
	@Override
    public void run(String ...args) throws Exception{
        repository.save(new Post("Hello World","これはテストの投稿。CommandLineRunnerのサブクラスより。","",LocalDateTime.now(), LocalDateTime.now()));
        // for (Post post:repository.findAll(){
        //     logger.info
        // });

        userRepository.save(new LoginUser("user","use@user.com","$2a$10$NVM0n8ElaRgg7zWO1CxUdei7vWoPg91Lz2aYavh9.f9q0e4bRadue", "USER"));
    }

}








