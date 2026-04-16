# 🤖 Panic Kotlin Bot v2

Production Telegram bot written in Kotlin for structured panic support, medical checklists, and FDT-related informational modules.

---

## 🚀 Features

- 📋 Panic support checklist system
- 🧠 Structured decision-based responses
- 🏥 Medical/FDT informational modules
- 💬 Telegram interactive keyboard UI
- ⚙️ Lightweight server-side execution

---

## 🛠 Tech Stack

- Kotlin
- Gradle
- Telegram Bot API (`org.telegram.telegrambots`)
- Java 17+

---

## 📦 Project Structure


src/
└── main/
└── kotlin/
└── Main.kt


---

## ▶️ Local Run

### 1. Clone repository
```bash
git clone https://github.com/rolloerro/panic-kotlin-bot-v2.git
cd panic-kotlin-bot-v2
2. Add environment variables

Create .env file:

BOT_TOKEN=your_telegram_bot_token
3. Run bot
chmod +x gradlew
./gradlew run
☁️ Server Deployment (Linux VPS)
Install Java
sudo apt update
sudo apt install openjdk-17-jdk -y
Clone project
git clone https://github.com/rolloerro/panic-kotlin-bot-v2.git
cd panic-kotlin-bot-v2
Run
./gradlew run
⚠️ Notes
Make sure .env is configured before running
Requires stable internet connection for Telegram API
Recommended: run via systemd or nohup for 24/7 uptime
📡 Status

🟢 Active development / production-ready base

👨‍💻 Author

rolloerro
