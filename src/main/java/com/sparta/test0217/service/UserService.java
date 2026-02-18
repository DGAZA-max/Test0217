package com.sparta.test0217.service;

import com.sparta.test0217.dto.*;
import com.sparta.test0217.entity.User;
import com.sparta.test0217.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // 저장
    @Transactional
    public CreateUserResponse save(CreateUserRequest request) {
        User user = new User(
                request.getName(),
                request.getEmail(),
                request.getAddress()
        );

        User savedUser = userRepository.save(user);
        return new CreateUserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getAddress(),
                savedUser.getCreatedAt(),
                savedUser.getModifiedAt()
        );
    }

    @Transactional(readOnly = true)
    public GetOneUserResponse getOne(Long userId) {
//        User user = userRepository.findById(userId).orElseThrow(
//                () -> new IllegalStateException("해당 유저는 없는 유저입니다.")
//        );
//
//        return new GetOneUserResponse(
//                user.getId(),
//                user.getName(),
//                user.getEmail(),
//                user.getAddress()
//        );
        return userRepository.findById(userId)
                .map(user -> new GetOneUserResponse(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getAddress()
                )).orElseThrow(
                        () -> new IllegalStateException("해당 유저는 없는 유저입니다.")
                );
    }

    @Transactional(readOnly = true)
    public List<GetOneUserResponse> getAll(){
        List<User> users = userRepository.findAll();

        List<GetOneUserResponse> dtos = new ArrayList<>();
        for (User user : users) {
            GetOneUserResponse dto = new GetOneUserResponse(
                    user.getId(),
                    user.getName(),
                    user.getEmail(),
                    user.getAddress()
            );
            dtos.add(dto);
        }
        return dtos;
    }

    @Transactional
    public UpdateUserResponse update(Long userId, @RequestBody UpdateUserRequest request){
        User user = userRepository.findById(userId).orElseThrow(
                () -> new IllegalStateException("해당 유저는 없는 유저입니다.")
        );

        user.update(
                request.getName(),
                request.getEmail(),
                request.getAddress()
        );

        return new UpdateUserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getAddress(),
                user.getCreatedAt(),
                user.getModifiedAt()
        );
    }

    @Transactional
    public void delete(Long userId){
        boolean existence = userRepository.existsById(userId);

        if (!existence){
            throw new IllegalStateException(("없는 유저입니다."));
        }
        userRepository.deleteById(userId);
    }
}
