package com.english.server;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserListRepository extends JpaRepository<User, Long> {
}