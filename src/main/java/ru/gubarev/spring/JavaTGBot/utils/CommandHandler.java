package ru.gubarev.spring.JavaTGBot.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.methods.send.SendVideo;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.DeleteMessage;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import ru.gubarev.spring.JavaTGBot.backend.models.Bet;
import ru.gubarev.spring.JavaTGBot.backend.models.Media;
import ru.gubarev.spring.JavaTGBot.backend.models.Person;
import ru.gubarev.spring.JavaTGBot.backend.models.Guest;
import ru.gubarev.spring.JavaTGBot.backend.services.BetService;
import ru.gubarev.spring.JavaTGBot.backend.services.GuestService;
import ru.gubarev.spring.JavaTGBot.backend.services.MediaService;
import ru.gubarev.spring.JavaTGBot.backend.services.PersonService;
import ru.gubarev.spring.JavaTGBot.service.TelegramBot;

import java.util.List;
import java.util.Optional;


@Component
public class CommandHandler {
    private static TelegramBot bot;
    private static GuestService guestService;
    private static BetService betService;
    private static BetInfoCreator creator;
    private static PersonService personService;
    private static MediaService mediaService;

    public CommandHandler() {

    }

    @Autowired
    public CommandHandler(TelegramBot bot, GuestService guestService, BetService betService, BetInfoCreator creator, PersonService personService, MediaService mediaService) {
        CommandHandler.bot = bot;
        CommandHandler.guestService = guestService;
        CommandHandler.betService = betService;
        CommandHandler.creator = creator;
        CommandHandler.personService = personService;
        CommandHandler.mediaService = mediaService;

    }

    public static void setDatas(Update update){
        String[] datas = update.getMessage().getText().split("::");
        mediaService.deleteById("conf_date");
        mediaService.deleteById("battle_date");

        Media data1 = new Media();
        Media data2 = new Media();
        data1.setId("conf_date");
        data1.setCode(datas[1]);
        data2.setId("battle_date");
        data2.setCode(datas[2]);

        mediaService.save(data1);
        mediaService.save(data2);

    }

    public static void setMainPhoto(Update update){
        String photoCode = update.getMessage().getPhoto().getFirst().getFileId();
        mediaService.deleteById("main_menu_photo");

        Media media = new Media();
        media.setId("main_menu_photo");
        media.setCode(photoCode);
        mediaService.save(media);
    }

    public static void setPromoVideo(Update update){
        String videoCode = update.getMessage().getVideo().getFileId();
        mediaService.deleteById("members_video");

        Media media = new Media();
        media.setId("members_video");
        media.setCode(videoCode);
        mediaService.save(media);

    }

    public static void postTextToAll(Update update) throws TelegramApiException {

        List<Person> allPeople = personService.findAll();

        for (Person p: allPeople){
            SendMessage sendMessage = new SendMessage();
            String text = update.getMessage().getText().split("::")[1];
            sendMessage.setChatId(p.getTgId());
            sendMessage.setText(text);
            bot.execute(sendMessage);

        }
    }

    public static void postVideoToAll(Update update) throws TelegramApiException {

        List<Person> allPeople = personService.findAll();

        for (Person p:allPeople) {
            SendVideo sendVideo = new SendVideo();
            String text = update.getMessage().getCaption().split("::")[1];
            String videoId = update.getMessage().getVideo().getFileId();
            sendVideo.setChatId(p.getTgId());
            sendVideo.setVideo(new InputFile(videoId));
            sendVideo.setCaption(text);
            bot.execute(sendVideo);
        }

    }

    public static void mainStartMenu(Update update) throws TelegramApiException {

        long chatId = update.getMessage().getChatId();
        String username = update.getMessage().getChat().getUserName();
        if (personService.findPersonByTgId(chatId).isEmpty()) {
            Person user = new Person();
            user.setUsername(username);
            user.setTgId(chatId);
            personService.save(user);
        }


        DeleteMessage deleteMessage = new DeleteMessage();
        deleteMessage.setChatId(chatId);
        deleteMessage.setMessageId(update.getMessage().getMessageId());
        String caption = creator.moneyTournamentInfo(username);

        SendPhoto sendPhoto = new SendPhoto();
        String photoId = mediaService.findById("main_menu_photo").getCode();
        sendPhoto.setPhoto(new InputFile(photoId));
        sendPhoto.setChatId(chatId);
        sendPhoto.setCaption(caption);
        if (TextStorage.admins.contains((int) chatId)) {
            sendPhoto.setReplyMarkup(Keyboards.hiddenButtonMenuKeyboard());

        }else {
            sendPhoto.setReplyMarkup(Keyboards.mainMenuKeyboard());
        }
        bot.execute(deleteMessage);
        bot.execute(sendPhoto);
    }

    public static void newGuestHandler(Update update) throws TelegramApiException {
        String messageText = update.getMessage().getText();
        String[] data = messageText.split("::");
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(update.getMessage().getChatId());

        if (guestService.findByUsername(data[2]).isPresent()){
            sendMessage.setText("Гость с таким username уже есть");
            sendMessage.setReplyMarkup(Keyboards.goToAdminMainPageKeyboard());
            bot.execute(sendMessage);

        } else {

            Guest guest = new Guest();
            guest.setName(data[1]);
            guest.setUsername(data[2]);
            guestService.save(guest);
            sendMessage.setText("Гость успешно добавлен!");
            sendMessage.setReplyMarkup(Keyboards.goToAdminMainPageKeyboard());
            bot.execute(sendMessage);
        }

    }

    public static void newBetHandler(Update update) throws TelegramApiException {
        String messageText = update.getMessage().getText();
        String[] data = messageText.split("::");
        Optional<Guest> guest = guestService.findByUsername(data[1]);
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(update.getMessage().getChatId());

        if (guest.isEmpty()){
            sendMessage.setText("Этот гость еще не приобрел билет");
            sendMessage.setReplyMarkup(Keyboards.goToAdminMainPageKeyboard());
            bot.execute(sendMessage);

        }else {
            Bet bet = new Bet();
            bet.setGuest(guestService.findByUsername(data[1]).get());
            bet.setAmount(Integer.parseInt(data[2]));
            bet.setTarget(data[3]);
            bet.setAction(data[4]);
            betService.save(bet);
            sendMessage.setText("Ставка успешно зарагистрирована!");
            sendMessage.setReplyMarkup(Keyboards.goToAdminMainPageKeyboard());
            bot.execute(sendMessage);
        }

    }

    public static void deleteGuestHandler(Update update) throws TelegramApiException {
        String messageText = update.getMessage().getText();
        String[] data = messageText.split("::");
        Optional<Guest> guest = guestService.findByUsername(data[1]);
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(update.getMessage().getChatId());
        if (guest.isPresent()){
            betService.deleteBetByGuest(guest.get());
            guestService.deleteGuestByUsername(data[1]);
            sendMessage.setText("Гость был успешно удалён!");
            sendMessage.setReplyMarkup(Keyboards.goToAdminMainPageKeyboard());
            bot.execute(sendMessage);
        }else{
            sendMessage.setText("Гость с этим именем отсутствует");
            sendMessage.setReplyMarkup(Keyboards.goToAdminMainPageKeyboard());
            bot.execute(sendMessage);

        }
    }
}
