package com.shrujal.placement.Controller;

import com.shrujal.placement.Dto.*;
import com.shrujal.placement.Entity.Users;
import com.shrujal.placement.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/users")
    public ResponseEntity<ApiResponse<UserResponse>> create(@RequestBody UserRequest userRequest)
    {
        return userService.create(userRequest);
    }

    @PostMapping("connect")
    public ResponseEntity<ApiResponse<ConnectionResponse>> connect
            (@RequestHeader("current_user_id") String user_id , @RequestBody ConnectionRequest connectionRequest)
    {
        return userService.connect(user_id , connectionRequest);
    }

    @PatchMapping("/connect/respond")
    public ResponseEntity<ApiResponse<StatusResponse>> respond
            (@RequestHeader("current_user_id") String user_id , @RequestBody StatusRequest statusRequest)
    {
        return userService.respond(user_id , statusRequest);
    }
}
