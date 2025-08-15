package NoteCore

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class NoteCoreApplication

fun main(args: Array<String>) {
	runApplication<NoteCoreApplication>(*args)
}
