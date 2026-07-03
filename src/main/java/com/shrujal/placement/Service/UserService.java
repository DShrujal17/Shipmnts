package com.shrujal.placement.Service;

import com.shrujal.placement.Dto.*;
import com.shrujal.placement.Entity.Connection;
import com.shrujal.placement.Entity.StatusType;
import com.shrujal.placement.Entity.Users;
import com.shrujal.placement.Repository.ConnectionRepository;
import com.shrujal.placement.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ConnectionRepository connectionRepository;

    public ResponseEntity<ApiResponse<UserResponse>> create(UserRequest userRequest)
    {
        Optional<Users> userOptional = userRepository.findByEmail(userRequest.getEmail());

        if(userOptional.isPresent())
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(
                            "EMAIL_ALREADY_EXISTS",
                            "A user with this email already exists",
                            null
                    )
            );

        Users user = new Users();
        user.setName(userRequest.getName());
        user.setEmail(userRequest.getEmail());

        userRepository.save(user);

        UserResponse userResponse = new UserResponse();
        userResponse.setId("U" + user.getId());
        userResponse.setEmail(user.getEmail());
        userResponse.setName(user.getName());

        return ResponseEntity.ok().body(
                new ApiResponse<UserResponse>(
                        "No error",
                        "User created succesfully",
                        userResponse
                )
        );
    }

    public ResponseEntity<ApiResponse<ConnectionResponse>> connect(String userId , ConnectionRequest connectionRequest)
    {
        String u1 = userId.substring(1);
        Long id1 = Long.parseLong(u1);

        Optional<Users> usersOptional1 = userRepository.findById(id1);

        String u2 = connectionRequest.getToUserId().substring(1);
        Long id2 = Long.parseLong(u2);

        Optional<Users> usersOptional2 = userRepository.findById(id2);

        if(usersOptional1.isEmpty())
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(
                            "User NOT FOUND",
                            "User doesn't exists",
                            null
                    )
            );

        if(usersOptional2.isEmpty())
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(
                            "User NOT FOUND",
                            "User doesn't exists with id " + connectionRequest.getToUserId(),
                            null
                    )
            );

        if(id1.equals(id2))
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(
                            "VALIDATION_ERROR",
                            "A user cannot connect with themselves",
                            null
                    )
            );

        Optional<Connection> connectionOptional = connectionRepository.
                findByFromUserIdAndToUserId(usersOptional1.get().getId() , usersOptional2.get().getId());

        if(connectionOptional.isPresent())
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(
                            "ALREADY_CONNECTED",
                            "These users are already connected",
                            null
                    )
            );

        Connection connection = new Connection();
        connection.setFromUserId(usersOptional1.get().getId());
        connection.setToUserId(usersOptional2.get().getId());

        connectionRepository.save(connection);

        ConnectionResponse connectionResponse = new ConnectionResponse();
        connectionResponse.setId("C" + connection.getId());
        connectionResponse.setFromUserId("U" + connection.getFromUserId());
        connectionResponse.setToUserId("U" + connection.getToUserId());

        return ResponseEntity.ok().body(
                new ApiResponse<ConnectionResponse>(
                        "No error",
                        "Connection Request Sent Succussfully",
                        connectionResponse
                )
        );
    }

    public ResponseEntity<ApiResponse<StatusResponse>> respond(String userId, StatusRequest statusRequest)
    {
        String u1 = userId.substring(1);
        Long id1 = Long.parseLong(u1);

        String c1 = statusRequest.getConnectionId().substring(1);
        Long cid1 = Long.parseLong(c1);

        Optional<Connection> c = connectionRepository.findById(cid1);

        if(c.isEmpty())
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(
                            "CONNECTION_NOT_FOUND",
                            "No connection request found with id c1 " + u1,
                            null
                    )
            );

        Optional<Connection> connectionOptional = connectionRepository.findByIdAndFromUserId(cid1 , id1);

        if(connectionOptional.isEmpty())
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(
                            "CONNECTION_NOT_FOUND",
                            "There is no Connection Request",
                            null
                    )
            );

        if(connectionOptional.get().getStatus() != StatusType.PENDING)
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(
                            "INVALID_STATUS",
                            "Only pending connection requests can be responded to",
                            null
                    )
            );

        Connection connection = connectionOptional.get();

        if(statusRequest.getAction() == StatusType.ACCEPT)
            connection.setStatus(StatusType.ACCEPT);
        else if(statusRequest.getAction() == StatusType.REJECT)
            connection.setStatus(StatusType.REJECT);
        else
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(
                            "VALIDATION_ERROR",
                            "action must be either ACCEPT or REJECT",
                            null
                    )
            );

        connectionRepository.save(connection);

        StatusResponse statusResponse = new StatusResponse();
        statusResponse.setId("C" + connection.getId());
        statusResponse.setFromUserId("U" + connection.getFromUserId());
        statusResponse.setToUserId("U" + connection.getToUserId());
        statusResponse.setStatus(connection.getStatus());
        statusResponse.setCreatedAt(connection.getCreatedAt());

        if(statusResponse.getStatus() == StatusType.ACCEPT)
            statusResponse.setAcceptedAt(LocalDateTime.now());
        else if(statusResponse.getStatus() == StatusType.REJECT)
            statusResponse.setRejectedAt(LocalDateTime.now());

        return ResponseEntity.ok().body(
                new ApiResponse<StatusResponse>(
                        "No error",
                        "Response Sent Succussfully",
                        statusResponse
                )
        );
    }
}
