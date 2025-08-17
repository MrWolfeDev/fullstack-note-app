package NoteCore.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.context.properties.bind.ConstructorBinding

@ConfigurationProperties(prefix = "app")
data class AppProperties @ConstructorBinding constructor(
    val name : String,
    val version : String,
    val description : String,
    val contact: Contact,
    val security : Security,
    val notes : Notes,


    ){
    data class Contact(
        val name: String,
        val email: String
    )
    data class Security(
        val jwt : Jwt,
        val cors : Cors
    ){
        data class Jwt(
            val secret: String,
            val expiration: Long
        )
        data class Cors(
            val allowedOrigins: List<String>,
            val allowedMethods: List<String>,
            val allowedHeaders: List<String>
        )
    }

    data class Notes(
        val maxContentLength: Int,
        val maxTitleLength: Int,
        val defaultPageSize: Int,
        val maxPageSize: Int
    )

}