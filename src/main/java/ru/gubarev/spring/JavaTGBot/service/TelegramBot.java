package ru.gubarev.spring.JavaTGBot.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import ru.gubarev.spring.JavaTGBot.config.BotConfig;
import ru.gubarev.spring.JavaTGBot.utils.CallbackHandler;
import ru.gubarev.spring.JavaTGBot.utils.CommandHandler;
import ru.gubarev.spring.JavaTGBot.utils.TextStorage;

@Slf4j
@Component
public class TelegramBot extends TelegramLongPollingBot {

    private final BotConfig config;


    @Autowired
    public TelegramBot(BotConfig config) {
        this.config = config;
    }

    @Override
    public String getBotUsername() {
        return config.getBotName();
    }


    @Override
    public String getBotToken() {
        return config.getBotToken();
    }



    @Override
    public void onUpdateReceived(Update update) {

        if (update.hasMessage()) {
            long chatId = update.getMessage().getChatId();
            if (update.getMessage().hasPhoto()) {
                if ((TextStorage.admins.contains((int) chatId))) {
                    if (update.getMessage().getCaption().equals("/set_photo")) {
                        CommandHandler.setMainPhoto(update);
                    }
                }
            }

            if (update.getMessage().hasVideo()) {

                if ((TextStorage.admins.contains((int) chatId))) {
                    if (update.getMessage().getCaption().contains("/post::")) {
                        try {
                            CommandHandler.postVideoToAll(update);
                        } catch (TelegramApiException e) {
                            throw new RuntimeException(e);
                        }
                    } else if (update.getMessage().getCaption().equals("/set_video")) {
                        CommandHandler.setPromoVideo(update);
                    }
                }


            } else if (update.getMessage().hasDocument()) {
                String docInfo = update.getMessage().getDocument().toString();
                SendMessage sendMessage = new SendMessage();
                sendMessage.setText(docInfo);
                sendMessage.setChatId(chatId);
                try {
                    execute(sendMessage);
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            } else if (update.getMessage().hasText()) {
                if ((TextStorage.admins.contains((int) chatId))) {
                    if (update.getMessage().getText().contains("/post::")) {
                        try {
                            CommandHandler.postTextToAll(update);
                        } catch (TelegramApiException e) {
                            throw new RuntimeException(e);
                        }

                    } else if (update.getMessage().getText().contains("/date::")){
                        CommandHandler.setDatas(update);
                    }
                }

                    String messageText = update.getMessage().getText();


                    if (messageText.equals("/start")) {
                        try {
                            CommandHandler.mainStartMenu(update);
                        } catch (TelegramApiException e) {
                            throw new RuntimeException(e);
                        }
                    } else if (TextStorage.admins.contains((int) chatId)) {

                        if (messageText.contains("/new_guest::")) {
                            try {
                                CommandHandler.newGuestHandler(update);
                            } catch (TelegramApiException e) {
                                throw new RuntimeException(e);
                            }
                        } else if (messageText.contains("/new_bet::")) {
                            try {
                                CommandHandler.newBetHandler(update);
                            } catch (TelegramApiException e) {
                                throw new RuntimeException(e);
                            }

                        } else if (messageText.contains(("/delete_guest::"))) {
                            try {
                                CommandHandler.deleteGuestHandler(update);
                            } catch (TelegramApiException e) {
                                throw new RuntimeException(e);
                            }
                        }

                    }
                }


            } else if (update.hasCallbackQuery()) {

                try {
                    CallbackHandler.nextMessage(update);
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }

            }


        }



}