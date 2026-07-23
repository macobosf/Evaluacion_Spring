package ec.edu.ups.icc.labevaluation.users.dtos;
public record UserResponseDto(Long id, String name, String email) {

 public record UserResponseDto(
       Long id,
       String fullName,
       String email,
       Integer age,
       boolean active,
       java.util.List<String> roles
   ) {}

   
}
