import org.telegram.telegrambots.bots.TelegramLongPollingBot
import org.telegram.telegrambots.meta.TelegramBotsApi
import org.telegram.telegrambots.meta.api.methods.send.SendMessage
import org.telegram.telegrambots.meta.api.objects.Update
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession
import io.github.cdimascio.dotenv.dotenv

class PanicHelperBot : TelegramLongPollingBot() {

    private val dotenv = dotenv()
    private val botTokenValue = dotenv["BOT_TOKEN"]
    private val botUsernameValue = dotenv["BOT_USERNAME"]

    override fun getBotToken(): String = botTokenValue
    override fun getBotUsername(): String = botUsernameValue

    override fun onUpdateReceived(update: Update) {
        if (update.hasMessage() && update.message.hasText()) {
            val chatId = update.message.chatId.toString()
            val messageText = update.message.text

            when (messageText) {
                "/start" -> sendMainMenu(chatId)
                "⚡ Паническая атака" -> sendPanicHelp(chatId)
                "😌 Дыхание" -> sendBreathingExercise(chatId)
                "🧘 Медитация" -> sendMeditation(chatId)
                "📖 Полезное" -> sendUsefulInfo(chatId)
                else -> sendText(chatId, "Выбери действие из меню 👇")
            }
        }
    }

    private fun sendMainMenu(chatId: String) {
        val keyboard = ReplyKeyboardMarkup().apply {
            keyboard = listOf(
                KeyboardRow().apply { add("⚡ Паническая атака") },
                KeyboardRow().apply { add("😌 Дыхание") },
                KeyboardRow().apply { add("🧘 Медитация") },
                KeyboardRow().apply { add("📖 Полезное") }
            )
            resizeKeyboard = true
        }

        val message = SendMessage(chatId, "🧠 Привет! Это *Panic Helper Bot*.\nВыбери раздел:")
        message.enableMarkdown(true)
        message.replyMarkup = keyboard
        execute(message)
    }

    private fun sendPanicHelp(chatId: String) {
        val text = """
            ⚡ *Помни: ты в безопасности.*
            • Паническая атака пройдёт.
            • Сосредоточься на дыхании.
            • Сделай 5 глубоких вдохов и выдохов.
            • Попробуй переключиться на окружающие звуки.
        """.trimIndent()
        sendText(chatId, text)
    }

    private fun sendBreathingExercise(chatId: String) {
        val text = """
            😌 *Дыхание по квадрату:*
            1️⃣ Вдох — 4 секунды  
            2️⃣ Задержка — 4 секунды  
            3️⃣ Выдох — 4 секунды  
            4️⃣ Пауза — 4 секунды  
            
            Повтори цикл 5 раз.
        """.trimIndent()
        sendText(chatId, text)
    }

    private fun sendMeditation(chatId: String) {
        val text = """
            🧘 *Короткая медитация:*
            Сядь удобно, закрой глаза.
            Почувствуй своё дыхание.
            Отпусти мысли. Просто наблюдай.
            2 минуты тишины — твой внутренний баланс.
        """.trimIndent()
        sendText(chatId, text)
    }

    private fun sendUsefulInfo(chatId: String) {
        val text = """
            📖 *Полезные ресурсы:*
            • "Дыши" — приложение для релаксации  
            • "Insight Timer" — медитации  
            • "Психолог рядом" — поиск помощи  
            
            Всё пройдёт. Ты сильнее, чем думаешь 💪
        """.trimIndent()
        sendText(chatId, text)
    }

    private fun sendText(chatId: String, text: String) {
        val message = SendMessage(chatId, text)
        message.enableMarkdown(true)
        execute(message)
    }
}

fun main() {
    val botsApi = TelegramBotsApi(DefaultBotSession::class.java)
    botsApi.registerBot(PanicHelperBot())
    println("🤖 PanicHelperBot запущен и готов помогать!")
}
