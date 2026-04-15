package hh.school.homework.server;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class UserRepository {

  private final Map<Long, User> data = new ConcurrentHashMap<>();
  private final AtomicLong idGenerator = new AtomicLong(1);

  public List<User> findAllUsers() {
    return new ArrayList<>(data.values());
  }

  public User findUserById(Long id) {
    User user = data.get(id);
    if (user == null) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found: " + id);
    }
    return user;
  }

  public User createUser(User user) {
    Long id = idGenerator.getAndIncrement();
    user.setId(id);
    data.put(id, user);
    return user;
  }
}
