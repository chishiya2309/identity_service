package vn.chishiya.identity_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import vn.chishiya.identity_service.dto.request.UserCreationRequest;
import vn.chishiya.identity_service.entity.User;
import vn.chishiya.identity_service.exception.AppException;
import vn.chishiya.identity_service.exception.ErrorCode;
import vn.chishiya.identity_service.repository.UserRepository;
import java.util.List;
import vn.chishiya.identity_service.dto.request.UserUpdateRequest;

@Service
@Slf4j(topic = "USER-SERVICE")
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User createUser(UserCreationRequest req) {
        User user = new User();

        if (userRepository.existsByUsername(req.getUsername())) {
            throw new AppException(ErrorCode.USER_EXISTED);
        }
        log.info("User existed");

        user.setUsername(req.getUsername());
        user.setPassword(req.getPassword());
        user.setFirstName(req.getFirstName());
        user.setLastName(req.getLastName());
        user.setDob(req.getDob());

        return userRepository.save(user);
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public User getUserById(String userId) {
        return userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
    }

    public User updateUser(String userId, UserUpdateRequest req) {
        User user = getUserById(userId);
        user.setPassword(req.getPassword());
        user.setFirstName(req.getFirstName());
        user.setLastName(req.getLastName());
        user.setDob(req.getDob());
        return userRepository.save(user);
    }

    public void deleteUser(String userId) {
        userRepository.deleteById(userId);
    }
}
