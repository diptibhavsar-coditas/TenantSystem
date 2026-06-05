package com.example.TenantSystem.repository;

import com.example.TenantSystem.Entity.master.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {

}
