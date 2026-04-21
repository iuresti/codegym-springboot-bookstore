package codegym.springboot.demo2.dto;

public record AuthRequest(
        String email,
        String password
) {
}
