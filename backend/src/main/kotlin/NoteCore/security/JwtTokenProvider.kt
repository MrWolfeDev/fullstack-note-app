package NoteCore.security

import NoteCore.config.AppProperties
import io.jsonwebtoken.*
import io.jsonwebtoken.security.Keys
import mu.KotlinLogging
import org.springframework.security.core.Authentication
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.stereotype.Component
import java.security.Key
import java.util.*

@Component
class JwtTokenProvider(private val appProperties: AppProperties) {

    private val logger = KotlinLogging.logger {}
    private val jwtSecret: Key = Keys.hmacShaKeyFor(appProperties.security.jwt.secret.toByteArray())

    fun generateToken(authentication: Authentication): String {
        val userPrincipal = authentication.principal as UserDetails
        val expiryDate = Date(Date().time + appProperties.security.jwt.expiration)

        return Jwts.builder()
            .setSubject(userPrincipal.username)
            .setIssuedAt(Date())
            .setExpiration(expiryDate)
            .signWith(jwtSecret, SignatureAlgorithm.HS512)
            .compact()
    }

    fun getUsernameFromToken(token: String): String {
        val claims = Jwts.parserBuilder()//Unresolved reference 'parserBuilder'.
            .setSigningKey(jwtSecret)
            .build()
            .parseClaimsJws(token)

        return claims.body.subject
    }

    fun validateToken(authToken: String): Boolean {
        try {
            Jwts.parserBuilder()//Unresolved reference 'parserBuilder'.
                .setSigningKey(jwtSecret)
                .build()
                .parseClaimsJws(authToken)
            return true
        } catch (ex: SecurityException) {
            logger.error { "Invalid JWT signature" }
        } catch (ex: MalformedJwtException) {
            logger.error { "Invalid JWT token" }
        } catch (ex: ExpiredJwtException) {
            logger.error { "Expired JWT token" }
        } catch (ex: UnsupportedJwtException) {
            logger.error { "Unsupported JWT token" }
        } catch (ex: IllegalArgumentException) {
            logger.error { "JWT claims string is empty" }
        }
        return false
    }
}