1.- Dependencias de jjwt : api, impl, jackson
2.- Clase JWtConfig: para generar clave secreta.
3.- Generar el Token JWT; Crea un servicio para manejar la generación de tokens: JwtService
    a) generar token
    b) validar token
4.- Configuración de Seguridad con Spring Security 6: Integra la autenticación y autorización basadas en JWT. 
	a) Filtro para validar JWT: @Component public class JwtAuthenticationFilter extends OncePerRequestFilter  
	b) En SecurityConfig: //añadido al metew jwtoken
		- @Bean    AuthenticationManager
5.- RestController  - AuthController

El user implementa UserDetails
hemos redefinido los métodos y puesto @JsonIgnore sobre los getExpired y compañia de userdetails
Estructura sin configurar nada de security: El Management tira de la base de datos de forma automática
User implements UserDetails
Role : enum
public enum Role {
	USER,
	ADMIN

}

UserRepository: public Optional<User> findByUsername(String username);
UserServiceImpl implements UserDetailsService : 
@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		return urepo.findByUsername(username)
				.orElseThrow(()-> new UsernameNotFoundException("User not found"));
		
		
		
	}
