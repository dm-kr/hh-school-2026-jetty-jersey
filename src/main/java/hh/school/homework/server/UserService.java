package hh.school.homework.server;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

  private final UserRepository userRepository;

  public List<User> getAllUsers() {
    return userRepository.findAllUsers();
  }

  public User getUserById(Long id) {
    return userRepository.findUserById(id);
  }

  public User createUser(User user) {
    return userRepository.createUser(user);
  }
}