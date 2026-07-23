package ec.edu.ups.icc.labevaluation.users.mappers;
import ec.edu.ups.icc.labevaluation.users.dtos.UserResponseDto;
import ec.edu.ups.icc.labevaluation.users.entities.UserEntity;
public final class UserMapper {
    private UserMapper() {}
    public static UserResponseDto toResponse(UserEntity entity){
        return new UserResponseDto(entity.getId(), entity.getFullName(), entity.getEmail());
    }

    public static UserResponseDto toResponse(UserEntity entity){
       List<String> roleNames = entity.getRoles().stream()
           .map(RoleEntity::getName)   // ajusta según tu RoleEntity
           .toList();
       return new UserResponseDto(
           entity.getId(), entity.getFullName(), entity.getEmail(),
           entity.getAge(), entity.isActive(), roleNames
       );
   }
}
