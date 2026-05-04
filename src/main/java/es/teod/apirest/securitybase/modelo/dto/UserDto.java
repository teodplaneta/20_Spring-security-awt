package es.teod.apirest.securitybase.modelo.dto;

import es.teod.apirest.securitybase.modelo.entities.Role;
import es.teod.apirest.securitybase.modelo.entities.User;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(of = "idUser")
@Builder
public class UserDto {
	
	private Integer idUser;
	private String firstName;
	private String lastName;
	private String username;
	private String password;
	private Role rol;
	
	public static  UserDto transform(User user) {
		UserDto udto = UserDto.builder()
				.firstName(user.getFirstName())
				.lastName(user.getLastName())
				.idUser(user.getIdUser())
				.username(user.getUsername())
				.password(null)
				.rol(user.getRol())
				.build();
	
	return udto;
	}

}
