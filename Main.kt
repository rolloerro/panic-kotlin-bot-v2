import org.telegram.telegrambots.bots.TelegramLongPollingBot
import org.telegram.telegrambots.meta.TelegramBotsApi
import org.telegram.telegrambots.meta.api.methods.send.SendMessage
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto
import org.telegram.telegrambots.meta.api.objects.InputFile
import org.telegram.telegrambots.meta.api.objects.Update
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow
import io.github.cdimascio.dotenv.dotenv

class PanicHelperBot : TelegramLongPollingBot() {

    private val dotenv = dotenv()
    private val botTokenValue = dotenv["BOT_TOKEN"]
    private val botUsernameValue = dotenv["BOT_USERNAME"]

    private val rules = mapOf(
        "Правила 1-5" to mapOf(
            "1️⃣ Наладь питание для нервов" to "https://mensby.com/wp-content/uploads/2021/01/zheleznye-nervy-15-sposobov-obresti-stalnye-nervy-03.jpg",
            "2️⃣ Не бойся поражений" to "https://mensby.com/wp-content/uploads/2021/01/zheleznye-nervy-15-sposobov-obresti-stalnye-nervy-04.jpg"
        ),
        "Правила 6-10" to mapOf(
            "6️⃣ Находи время на себя" to "https://via.placeholder.com/800x600.png?text=Me+Time"
        ),
        "Правила 11-15" to mapOf(
            "🔟 Контакты" to ""
        )
    )

    override fun getBotUsername(): String = botUsernameValue
    override fun getBotToken(): String = botTokenValue

    override fun onUpdateReceived(update: Update) {
        val message = update.message ?: return
        val chatId = message.chatId.toString()
        val text = message.text ?: return

        when (text) {
            "/start" -> {
                val keyboard = ReplyKeyboardMarkup()
                keyboard.keyboard = listOf(
                    KeyboardRow().apply { add(KeyboardButton("Правила 1-5")) },
                    KeyboardRow().apply { add(KeyboardButton("Правила 6-10")) },
                    KeyboardRow().apply { add(KeyboardButton("Правила 11-15")) }
                )
                keyboard.resizeKeyboard = true

                execute(SendMessage(chatId, "🧠 Привет! Это *Iron Nerves Bot*.\nВыбери раздел:").apply {
                    enableMarkdown(true)
                    replyMarkup = keyboard
                })
            }

            in rules.keys -> {
                val buttons = rules[text]!!.keys.joinToString("\n") { it }
                execute(SendMessage(chatId, "Выбери пункт из раздела *${text}*:\n\n$buttons").apply {
                    enableMarkdown(true)
                })
            }

            else -> {
                for ((_, group) in rules) {
                    if (text in group.keys) {
                        val photoUrl = group[text]!!
                        if (photoUrl.isNotEmpty()) {
                            execute(SendPhoto().apply {
                                this.chatId = chatId
                                this.photo = InputFile(photoUrl)
                                this.caption = text
                            })
                        } else {
                            execute(SendMessage(chatId, "Информация по пункту \"$text\" скоро появится 💬"))
                        }
                        return
                    }
                }

                execute(SendMessage(chatId, "Не понял команду 🤔. Напиши /start, чтобы начать заново."))
            }
        }
    }
}

fun main() {
    val botsApi = TelegramBotsApi(DefaultBotSession::class.java)
    botsApi.registerBot(PanicHelperBot())
    println("✅ Bot started successfully!")
}
