import kotlinx.browser.window
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.await
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

private const val FALLBACK = "https://eknath.dev"

fun main() {
    val slug = window.location.pathname.removePrefix("/").trimEnd('/')

    if (slug.isEmpty()) {
        window.location.replace(FALLBACK)
        return
    }

    @OptIn(DelicateCoroutinesApi::class)
    GlobalScope.launch {
        try {
            val response = window.fetch("/redirects.json").await()
            val text = response.text().await()
            val redirects = Json.parseToJsonElement(text).jsonObject
            val target = redirects[slug]?.jsonPrimitive?.contentOrNull
            window.location.replace(target ?: FALLBACK)
        } catch (e: Throwable) {
            window.location.replace(FALLBACK)
        }
    }
}
