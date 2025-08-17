package NoteCore.config;

@org.springframework.context.annotation.Configuration()
@org.springframework.security.config.annotation.web.configuration.EnableWebSecurity()
@org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity(prePostEnabled = true)
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0017J\b\u0010\r\u001a\u00020\u000eH\u0017J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0017J\b\u0010\u0013\u001a\u00020\u0014H\u0017R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"LNoteCore/config/SecurityConfig;", "", "jwtAuthenticationEntryPoint", "LNoteCore/security/JwtAuthenticationEntryPoint;", "jwtAuthenticationFilter", "LNoteCore/security/JwtAuthenticationFilter;", "appProperties", "LNoteCore/config/AppProperties;", "(LNoteCore/security/JwtAuthenticationEntryPoint;LNoteCore/security/JwtAuthenticationFilter;LNoteCore/config/AppProperties;)V", "authenticationManager", "Lorg/springframework/security/authentication/AuthenticationManager;", "config", "Lorg/springframework/security/config/annotation/authentication/configuration/AuthenticationConfiguration;", "corsConfigurationSource", "Lorg/springframework/web/cors/CorsConfigurationSource;", "filterChain", "Lorg/springframework/security/web/SecurityFilterChain;", "http", "Lorg/springframework/security/config/annotation/web/builders/HttpSecurity;", "passwordEncoder", "Lorg/springframework/security/crypto/password/PasswordEncoder;", "NoteCore"})
public class SecurityConfig {
    @org.jetbrains.annotations.NotNull()
    private final NoteCore.security.JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint = null;
    @org.jetbrains.annotations.NotNull()
    private final NoteCore.security.JwtAuthenticationFilter jwtAuthenticationFilter = null;
    @org.jetbrains.annotations.NotNull()
    private final NoteCore.config.AppProperties appProperties = null;
    
    public SecurityConfig(@org.jetbrains.annotations.NotNull()
    NoteCore.security.JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint, @org.jetbrains.annotations.NotNull()
    NoteCore.security.JwtAuthenticationFilter jwtAuthenticationFilter, @org.jetbrains.annotations.NotNull()
    NoteCore.config.AppProperties appProperties) {
        super();
    }
    
    @org.springframework.context.annotation.Bean()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.security.crypto.password.PasswordEncoder passwordEncoder() {
        return null;
    }
    
    @org.springframework.context.annotation.Bean()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.security.authentication.AuthenticationManager authenticationManager(@org.jetbrains.annotations.NotNull()
    org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration config) {
        return null;
    }
    
    @org.springframework.context.annotation.Bean()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.web.cors.CorsConfigurationSource corsConfigurationSource() {
        return null;
    }
    
    @org.springframework.context.annotation.Bean()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.security.web.SecurityFilterChain filterChain(@org.jetbrains.annotations.NotNull()
    org.springframework.security.config.annotation.web.builders.HttpSecurity http) {
        return null;
    }
}