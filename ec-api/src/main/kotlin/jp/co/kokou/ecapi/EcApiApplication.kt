package jp.co.kokou.ecapi

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class EcApiApplication

fun main(args: Array<String>) {
    runApplication<EcApiApplication>(*args)
}
