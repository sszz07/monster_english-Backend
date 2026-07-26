package com.english.server;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AdminService {

    private final UserListRepository userListRepository = null;

    public List<UserListResponse> getAllUsers() {
        return userListRepository.findAll().stream()
                .map(UserListResponse::new)
                .collect(Collectors.toList());
    }
}