package ru.gubarev.spring.JavaTGBot.config;


import org.springframework.beans.factory.annotation.Value;


import org.springframework.context.annotation.Configuration;

import java.io.IOException;



@Configuration
public class BotConfig {

    @Value("${bot.name}")
    private String botName;

    @Value("${bot.token}")
    private String botToken;

    public BotConfig() throws IOException {

    }

    public String getBotName() {
        return botName;
    }

    public void setBotName(String botName) {
        this.botName = botName;
    }

    public String getBotToken() {
        return botToken;
    }

    public void setBotToken(String botToken) {
        this.botToken = botToken;
    }
}
