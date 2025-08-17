package NoteCore.security;

@org.springframework.stereotype.Component()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"LNoteCore/security/JwtTokenProvider;", "", "appProperties", "LNoteCore/config/AppProperties;", "(LNoteCore/config/AppProperties;)V", "jwtSecret", "Ljava/security/Key;", "logger", "Lmu/KLogger;", "generateToken", "", "authentication", "Lorg/springframework/security/core/Authentication;", "getUsernameFromToken", "token", "validateToken", "", "authToken", "NoteCore"})
public class JwtTokenProvider {
    @org.jetbrains.annotations.NotNull()
    private final NoteCore.config.AppProperties appProperties = null;
    @org.jetbrains.annotations.NotNull()
    private final mu.KLogger logger = null;
    @org.jetbrains.annotations.NotNull()
    private final java.security.Key jwtSecret = null;
    
    public JwtTokenProvider(@org.jetbrains.annotations.NotNull()
    NoteCore.config.AppProperties appProperties) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String generateToken(@org.jetbrains.annotations.NotNull()
    org.springframework.security.core.Authentication authentication) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getUsernameFromToken(@org.jetbrains.annotations.NotNull()
    java.lang.String token) {
        return null;
    }
    
    public boolean validateToken(@org.jetbrains.annotations.NotNull()
    java.lang.String authToken) {
        return false;
    }
}