package ru.gubarev.spring.JavaTGBot.utils;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.util.List;

public class Keyboards {

    public static InlineKeyboardMarkup getFirstKeyboard() {
        InlineKeyboardMarkup keyboard = new InlineKeyboardMarkup();
        var btn1  = new InlineKeyboardButton("start");
        btn1.setCallbackData("start");

        List<List<InlineKeyboardButton>>  rowsInline = List.of(List.of(btn1));
        keyboard.setKeyboard(rowsInline);
        return keyboard;
    }

    public static InlineKeyboardMarkup mainAdminMenuKeyboard() {
        InlineKeyboardMarkup keyboard = new InlineKeyboardMarkup();
        var btn1  = new InlineKeyboardButton("Новый гость");
        var btn2 = new InlineKeyboardButton("Новая ставка");
        var btn3 = new InlineKeyboardButton("Список участников");
        var btn4 = new InlineKeyboardButton("Удалить гостя");
        var btn5 = new InlineKeyboardButton("Гайд по командам");
        var btn6 = new InlineKeyboardButton("На главную");

        btn1.setCallbackData("new_guest");
        btn2.setCallbackData("new_bet");
        btn3.setCallbackData("members_list");
        btn4.setCallbackData("delete_guest");
        btn5.setCallbackData("commands");
        btn6.setCallbackData("main_page");

        List<InlineKeyboardButton> row1 = List.of(btn1,btn2);
        List<InlineKeyboardButton> row2 = List.of(btn3,btn4);
        List<InlineKeyboardButton> row3 = List.of(btn5,btn6);
        List<List<InlineKeyboardButton>> rowsInline = List.of(row1,row2,row3);

        keyboard.setKeyboard(rowsInline);
        return keyboard;
    }

    public static InlineKeyboardMarkup mainMenuKeyboard() {
        InlineKeyboardMarkup keyboard = new InlineKeyboardMarkup();
        var btn1  = new InlineKeyboardButton("О состязании");
        var btn2 = new InlineKeyboardButton("Купить билет");
        var btn3 = new InlineKeyboardButton("Сделать ставку");
        var btn4 = new InlineKeyboardButton("FAQ");

        btn1.setCallbackData("about_battle");
        btn2.setCallbackData("buy_ticket");
        btn3.setCallbackData("register_bet");
        btn4.setCallbackData("faq");

        List<InlineKeyboardButton> row1 = List.of(btn1,btn2);
        List<InlineKeyboardButton> row2 = List.of(btn3,btn4);
        List<List<InlineKeyboardButton>> rowsInline = List.of(row1,row2);

        keyboard.setKeyboard(rowsInline);
        return keyboard;

    }

    public static InlineKeyboardMarkup hiddenButtonMenuKeyboard() {
        InlineKeyboardMarkup keyboard = new InlineKeyboardMarkup();
        var btn1  = new InlineKeyboardButton("О состязании");
        var btn2 = new InlineKeyboardButton("Купить билет");
        var btn3 = new InlineKeyboardButton("Сделать ставку");
        var btn4 = new InlineKeyboardButton("FAQ");
        var btn5 = new InlineKeyboardButton("Администраторская");

        btn1.setCallbackData("about_battle");
        btn2.setCallbackData("buy_ticket");
        btn3.setCallbackData("register_bet");
        btn4.setCallbackData("faq");
        btn5.setCallbackData("admin_room");

        List<InlineKeyboardButton> row1 = List.of(btn1,btn2);
        List<InlineKeyboardButton> row2 = List.of(btn3,btn4);
        List<InlineKeyboardButton> row3 = List.of(btn5);
        List<List<InlineKeyboardButton>> rowsInline = List.of(row1,row2,row3);

        keyboard.setKeyboard(rowsInline);
        return keyboard;
    }

    public static InlineKeyboardMarkup aboutBattleKeyboard() {
        InlineKeyboardMarkup keyboard = new InlineKeyboardMarkup();
        var btn1  = new InlineKeyboardButton("Информация об участниках");
        var btn2 = new InlineKeyboardButton("Даты и места проведения");
        var btn3 = new InlineKeyboardButton("Правила состязания");
        var btn4 = new InlineKeyboardButton("На главную");

        btn1.setCallbackData("about_sportsmen");
        btn2.setCallbackData("date_place");
        btn3.setCallbackData("tournament_rules");
        btn4.setCallbackData("main_page");

        List<InlineKeyboardButton> row1 = List.of(btn1,btn2);
        List<InlineKeyboardButton> row2 = List.of(btn3,btn4);
        List<List<InlineKeyboardButton>> rowsInline = List.of(row1,row2);

        keyboard.setKeyboard(rowsInline);
        return keyboard;

    }

    public static InlineKeyboardMarkup goToMainPageKeyboard() {
        InlineKeyboardMarkup keyboard = new InlineKeyboardMarkup();
        var btn1 = new InlineKeyboardButton("На главную");

        btn1.setCallbackData("main_page");
        List<List<InlineKeyboardButton>> rowsInline = List.of(List.of(btn1));

        keyboard.setKeyboard(rowsInline);
        return keyboard;
    }

    public static InlineKeyboardMarkup goToAdminMainPageKeyboard() {
        InlineKeyboardMarkup keyboard = new InlineKeyboardMarkup();
        var btn1 = new InlineKeyboardButton("Администраторская");

        btn1.setCallbackData("admin_room");
        List<List<InlineKeyboardButton>> rowsInline = List.of(List.of(btn1));

        keyboard.setKeyboard(rowsInline);
        return keyboard;
    }

}
