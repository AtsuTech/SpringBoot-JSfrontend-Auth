package com.project.backend.domain;
import java.util.Optional;//null以外の値が含まれている場合も含まれていない場合もあるコンテナ・オブジェクト
import org.springframework.data.repository.CrudRepository;

public interface LoginUserRepository extends CrudRepository<LoginUser, Long>{
    Optional<LoginUser> findByUsername(String username);
    Optional<LoginUser> findByEmail(String email);
}
