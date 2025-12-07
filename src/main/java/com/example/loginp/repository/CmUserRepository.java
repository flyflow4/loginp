package com.example.loginp.repository;

import com.example.loginp.entity.sign.CmUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CmUserRepository extends JpaRepository<CmUserEntity, String> {

    CmUserEntity findByOid(String oid);

    CmUserEntity findByUserId(String userId);
}
