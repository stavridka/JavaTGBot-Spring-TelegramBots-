package ru.gubarev.spring.JavaTGBot.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendDocument;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.methods.send.SendVideo;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.DeleteMessage;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import ru.gubarev.spring.JavaTGBot.backend.models.Guest;
import ru.gubarev.spring.JavaTGBot.backend.services.GuestService;
import ru.gubarev.spring.JavaTGBot.backend.services.MediaService;
import ru.gubarev.spring.JavaTGBot.service.TelegramBot;

import java.util.List;


@Component
public class CallbackHandler {

    private static TelegramBot bot;
    private static GuestService guestService;
    private static BetInfoCreator creator;
    public static MediaService mediaService;

    public CallbackHandler(GuestService guestService) {
    }

    @Autowired
    public CallbackHandler(TelegramBot bot, GuestService guestService, BetInfoCreator creator,MediaService mediaService) {
        CallbackHandler.bot = bot;
        CallbackHandler.guestService = guestService;
        CallbackHandler.creator = creator;
        CallbackHandler.mediaService = mediaService;

    }



    public static void nextMessage(Update update) throws TelegramApiException {
        String callbackData = update.getCallbackQuery().getData();
        long chatId = update.getCallbackQuery().getMessage().getChatId();
        String username = update.getCallbackQuery().getMessage().getChat().getUserName();

        DeleteMessage deleteMessage = new DeleteMessage();
        deleteMessage.setChatId(chatId);
        deleteMessage.setMessageId(update.getCallbackQuery().getMessage().getMessageId());
        bot.execute(deleteMessage);

        switch (callbackData) {
            case "main_page":
                mainPage(chatId, username);
                break;

            case "about_battle":
                aboutBattle(chatId);
                break;

            case "about_sportsmen":
                aboutSportsmen(chatId);
                break;

            case "date_place":
                datePlace(chatId);
                break;

            case "tournament_rules":
                tournamentRules(chatId);
                break;

            case "faq"    :
                faq(chatId);
                break;

            case "buy_ticket" :
                buyTicket(chatId);
                break;

            case "register_bet" :
                registerBet(chatId);
                break;

            case "admin_room" :
                adminRoom(chatId);
                break;

            case "new_guest":
                newGuest(chatId);
                break;

            case "new_bet"    :
                newBet(chatId);
                break;

            case "members_list":
                membersList(chatId);
                break;

            case "delete_guest"    :
                deleteGuest(chatId);
                break;

            case "commands"  :
                commandsTip(chatId);
                break;
        }

    }

    public static void commandsTip(long chatId) throws TelegramApiException {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText(TextStorage.note);
        sendMessage.setReplyMarkup(Keyboards.goToAdminMainPageKeyboard());
        bot.execute(sendMessage);
    }

    public static void adminRoom(long chatId) throws TelegramApiException {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Приветствую, Админ!");
        sendMessage.setReplyMarkup(Keyboards.mainAdminMenuKeyboard());
        bot.execute(sendMessage);

    }

    public static void mainPage(long chatId, String username) throws TelegramApiException {

        SendPhoto sendPhoto = new SendPhoto();
        String photoId = mediaService.findById("main_menu_photo").getCode();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile(photoId));
        String caption = creator.moneyTournamentInfo(username);
        sendPhoto.setCaption(caption);
        if (TextStorage.admins.contains((int) chatId)) {
            sendPhoto.setReplyMarkup(Keyboards.hiddenButtonMenuKeyboard());

        }else {
            sendPhoto.setReplyMarkup(Keyboards.mainMenuKeyboard());
        }
        bot.execute(sendPhoto);
    }

    public static void aboutBattle(long chatId) throws TelegramApiException {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Какой раздел Вас интересует?");
        sendMessage.setReplyMarkup(Keyboards.aboutBattleKeyboard());
        bot.execute(sendMessage);

    }

    public static void aboutSportsmen(long chatId) throws TelegramApiException {
        SendVideo sendVideo = new SendVideo();
        String videoId = mediaService.findById("members_video").getCode();
        sendVideo.setChatId(chatId);
        sendVideo.setVideo(new InputFile(videoId));
        sendVideo.setCaption(TextStorage.members_description);
        sendVideo.setReplyMarkup(Keyboards.goToMainPageKeyboard());
        bot.execute(sendVideo);
    }

    /*
    Подумать, мб нужна картинка
     */
    public static void datePlace(long chatId) throws TelegramApiException {
        SendPhoto sendPhoto = new SendPhoto();
        String photoId = mediaService.findById("battle_location_photo").getCode();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile(photoId));
        sendPhoto.setCaption(TextStorage.datePlace());
        sendPhoto.setReplyMarkup(Keyboards.goToMainPageKeyboard());
        bot.execute(sendPhoto);
    }

    /*
    Тут нужен документ
     */
    public static void tournamentRules(long chatId) throws TelegramApiException {
        SendDocument sendDoc = new SendDocument();
        String docId = mediaService.findById("rules_document").getCode();
        sendDoc.setChatId(chatId);
        sendDoc.setDocument(new InputFile(docId));
        sendDoc.setCaption("Регламент боя");
        sendDoc.setReplyMarkup(Keyboards.goToMainPageKeyboard());
        bot.execute(sendDoc);
    }

    public static void faq(long chatId) throws TelegramApiException {
        SendPhoto sendPhoto = new SendPhoto();
        String faqId = mediaService.findById("faq_photo").getCode();
        sendPhoto.setChatId(chatId);
        sendPhoto.setCaption(TextStorage.faq);
        sendPhoto.setPhoto(new InputFile(faqId));
        sendPhoto.setReplyMarkup(Keyboards.goToMainPageKeyboard());
        bot.execute(sendPhoto);
    }

    public static void buyTicket(long chatId) throws TelegramApiException {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText(TextStorage.purchase_ticket);
        sendMessage.setReplyMarkup(Keyboards.goToMainPageKeyboard());
        bot.execute(sendMessage);
    }

    public static void registerBet(long chatId) throws TelegramApiException {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText(TextStorage.register_bet);
        sendMessage.setReplyMarkup(Keyboards.goToMainPageKeyboard());
        bot.execute(sendMessage);
    }

    public static void newGuest(long chatId) throws TelegramApiException {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setReplyMarkup(Keyboards.goToAdminMainPageKeyboard());
        sendMessage.setText(TextStorage.newGuest);
        bot.execute(sendMessage);
    }

    public static void newBet(long chatId) throws TelegramApiException {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setReplyMarkup(Keyboards.goToAdminMainPageKeyboard());
        sendMessage.setText(TextStorage.newBet);
        bot.execute(sendMessage);
    }

    public static void membersList(Long chatId) throws TelegramApiException {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        List<Guest> allGuests = guestService.findAll();
        StringBuilder messageText = new StringBuilder();
        for (Guest guest : allGuests) {
            messageText.append(guest.getName()).append(" ").append(guest.getUsername()).append("\n");
        }
        sendMessage.setText(messageText.toString());
        sendMessage.setReplyMarkup(Keyboards.goToAdminMainPageKeyboard());
        bot.execute(sendMessage);
    }

    public static void deleteGuest(Long chatId) throws TelegramApiException {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText(TextStorage.delete_data_text);
        sendMessage.setReplyMarkup(Keyboards.goToAdminMainPageKeyboard());
        bot.execute(sendMessage);
    }


}
