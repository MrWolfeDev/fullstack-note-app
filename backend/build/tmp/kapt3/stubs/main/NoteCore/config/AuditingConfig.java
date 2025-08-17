package NoteCore.config;

@org.springframework.context.annotation.Configuration()
@org.springframework.data.jpa.repository.config.EnableJpaAuditing(auditorAwareRef = "auditorProvider")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0017\u00a8\u0006\u0006"}, d2 = {"LNoteCore/config/AuditingConfig;", "", "()V", "auditorProvider", "Lorg/springframework/data/domain/AuditorAware;", "", "NoteCore"})
public class AuditingConfig {
    
    public AuditingConfig() {
        super();
    }
    
    @org.springframework.context.annotation.Bean(value = {"auditorProvider"})
    @org.jetbrains.annotations.NotNull()
    public org.springframework.data.domain.AuditorAware<java.lang.String> auditorProvider() {
        return null;
    }
}