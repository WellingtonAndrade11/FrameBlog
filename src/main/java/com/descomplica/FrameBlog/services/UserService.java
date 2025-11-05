package com.descomplica.FrameBlog.services;

import com.descomplica.FrameBlog.models.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    User save(User user);

    List<User> getAll();

    List<User> getALL();

    User get(Long id);

    User update(Long id, User user);

    void delete(Long id);
}
