package NoteCore.security;

@org.springframework.stereotype.Component()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0014J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000b\u001a\u00020\fH\u0012R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"LNoteCore/security/JwtAuthenticationFilter;", "Lorg/springframework/web/filter/OncePerRequestFilter;", "tokenProvider", "LNoteCore/security/JwtTokenProvider;", "userDetailsService", "Lorg/springframework/security/core/userdetails/UserDetailsService;", "(LNoteCore/security/JwtTokenProvider;Lorg/springframework/security/core/userdetails/UserDetailsService;)V", "logger", "Lmu/KLogger;", "doFilterInternal", "", "request", "Ljakarta/servlet/http/HttpServletRequest;", "response", "Ljakarta/servlet/http/HttpServletResponse;", "filterChain", "Ljakarta/servlet/FilterChain;", "getJwtFromRequest", "", "NoteCore"})
public class JwtAuthenticationFilter extends org.springframework.web.filter.OncePerRequestFilter {
    @org.jetbrains.annotations.NotNull()
    private final NoteCore.security.JwtTokenProvider tokenProvider = null;
    @org.jetbrains.annotations.NotNull()
    private final org.springframework.security.core.userdetails.UserDetailsService userDetailsService = null;
    @org.jetbrains.annotations.NotNull()
    private final mu.KLogger logger = null;
    
    public JwtAuthenticationFilter(@org.jetbrains.annotations.NotNull()
    NoteCore.security.JwtTokenProvider tokenProvider, @org.jetbrains.annotations.NotNull()
    org.springframework.security.core.userdetails.UserDetailsService userDetailsService) {
        super();
    }
    
    @java.lang.Override()
    protected void doFilterInternal(@org.jetbrains.annotations.NotNull()
    jakarta.servlet.http.HttpServletRequest request, @org.jetbrains.annotations.NotNull()
    jakarta.servlet.http.HttpServletResponse response, @org.jetbrains.annotations.NotNull()
    jakarta.servlet.FilterChain filterChain) {
    }
    
    private java.lang.String getJwtFromRequest(jakarta.servlet.http.HttpServletRequest request) {
        return null;
    }
}