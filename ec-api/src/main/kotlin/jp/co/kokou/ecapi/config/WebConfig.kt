package jp.co.kokou.ecapi.config

import org.springframework.context.annotation.Configuration
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer

@Configuration
class WebConfig : WebMvcConfigurer {
    private val apiControllerPackage =
        Regex("""jp\.co\.kokou\.ecapi\.features\.[^.]+\.controllers\.api(?:\..*)?""")

    override fun configurePathMatch(configurer: PathMatchConfigurer) {
        configurer.addPathPrefix("/api") { handlerType ->
            handlerType.packageName.matches(apiControllerPackage)
        }
    }
}
