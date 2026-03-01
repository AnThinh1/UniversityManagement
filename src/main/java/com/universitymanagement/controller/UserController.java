    package com.universitymanagement.controller;

    import com.universitymanagement.dto.request.CreateUserRequest;
    import com.universitymanagement.dto.request.UpdateUserRequest;
    import com.universitymanagement.model.User;
    import com.universitymanagement.service.UserService;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;
    import java.util.Set;

    @RestController
    @RequestMapping("/api/users")
    public class UserController {

        private final UserService userService;

        public UserController(UserService userService) {
            this.userService = userService;
        }

        // =====================================================
        // ADMIN ONLY
        // =====================================================

        @GetMapping
        public List<User> getAll() {
            return userService.findAll();
        }

        @PostMapping("/admin")
        public ResponseEntity<User> createAdmin(@RequestBody CreateUserRequest req) {
            req.roles = Set.of("ADMIN");
            return ResponseEntity.ok(userService.create(req));
        }

        @PostMapping("/staff")
        public ResponseEntity<User> createStaff(@RequestBody CreateUserRequest req) {
            req.roles = Set.of("STAFF");
            return ResponseEntity.ok(userService.create(req));
        }

        @PutMapping("/{username}")
        public ResponseEntity<User> updateAny(
                @PathVariable String username,
                @RequestBody UpdateUserRequest req
        ) {
            return ResponseEntity.ok(userService.update(username, req));
        }
        @GetMapping("/{username}")
        public User getUser(@PathVariable String username) {
            return userService.findByUsername(username);
        }
        @DeleteMapping("/{username}")
        public ResponseEntity<Void> deleteAny(@PathVariable String username) {
            userService.delete(username);
            return ResponseEntity.noContent().build();
        }

        // =====================================================
        // ADMIN + STAFF – STUDENT
        // =====================================================
        @GetMapping("/students/{username}")
        public User getStudentUser(
                @PathVariable String username
        ) {
            return userService.findByUsername(username);
        }
        @GetMapping("/students")
        public List<User> getStudentUsers() {
            return userService.findStudentUsers();
        }

        @PostMapping("/students")
        public ResponseEntity<User> createStudent(@RequestBody CreateUserRequest req) {
            req.roles = Set.of("STUDENT");
            return ResponseEntity.ok(userService.create(req));
        }

        @PutMapping("/students/{username}")
        public ResponseEntity<User> updateStudent(
                @PathVariable String username,
                @RequestBody UpdateUserRequest req
        ) {
            return ResponseEntity.ok(userService.update(username, req));
        }

        @DeleteMapping("/students/{username}")
        public ResponseEntity<Void> deleteStudent(@PathVariable String username) {
            userService.delete(username);
            return ResponseEntity.noContent().build();
        }

        // =====================================================
        // ADMIN + STAFF – LECTURER
        // =====================================================
        @GetMapping("/lecturers/{username}")
        public User getLecturerUser(
                @PathVariable String username
        ) {
            return userService.findByUsername(username);
        }
        @GetMapping("/lecturers")
        public List<User> getLecturerUsers() {
            return userService.findLecturerUsers();
        }

        @PostMapping("/lecturers")
        public ResponseEntity<User> createLecturer(@RequestBody CreateUserRequest req) {
            req.roles = Set.of("LECTURER");
            return ResponseEntity.ok(userService.create(req));
        }

        @PutMapping("/lecturers/{username}")
        public ResponseEntity<User> updateLecturer(
                @PathVariable String username,
                @RequestBody UpdateUserRequest req
        ) {
            return ResponseEntity.ok(userService.update(username, req));
        }

        @DeleteMapping("/lecturers/{username}")
        public ResponseEntity<Void> deleteLecturer(@PathVariable String username) {
            userService.delete(username);
            return ResponseEntity.noContent().build();
        }

        // =====================================================
        // SELF
        // =====================================================

        @GetMapping("/me")
        public User me() {
            return userService.getCurrentUser();
        }

        @PutMapping("/me")
        public ResponseEntity<User> updateMe(@RequestBody UpdateUserRequest req) {
            return ResponseEntity.ok(userService.updateCurrentUser(req));
        }
    }

