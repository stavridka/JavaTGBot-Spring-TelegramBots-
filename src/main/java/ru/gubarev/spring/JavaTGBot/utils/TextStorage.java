package ru.gubarev.spring.JavaTGBot.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.gubarev.spring.JavaTGBot.backend.services.MediaService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class TextStorage {

    public static List<Integer> admins = new ArrayList<>(Arrays.asList(1185602840, 1600149910));

    public static MediaService mediaService;

    public static String newGuest = """
Введите данные в формате '/new_guest::name::username'
            """;

    public static String newBet = """
Введите данные в формате '/new_bet::username::amount::target::action'
target: илья/арсений
action: win/вырвет
            """;

    public static String note = """
/post::text с видео - рассылка text с видео всем
/post::text - рассылка сообщения text всем
/set_video с видео - задать видео в описании бойцов
/set_photo с фото - задать фото в главном меню
/date::d1::d2 - задать даты проведения

            """;

    public static String faq = """
FAQ
1. При покупке билета, галочка✅ напротив "Входной билет"
может появиться не сразу. Покупка будет обработана
с 10:00 до 23:00 в течении часа после оплаты.
2. Перед покупкой билета, внимательно ознакомьтесь
с Регламентом, там Вы найдете более подробные правила
проведения.
3. Если у Вас возникли вопросы или проблемы с ботом,
обращайтесь к администратору - @stavridka_9

Поддержать организаторов: +79167359710 ТБанк
            """;

    public static String delete_data_text = """ 
Введите данные в формате '/delete_guest::username'
ВНИМАНИЕ: при удалении гостя, зарегистрированные
им ставки также будут удалены""";

    static String members_description = """
Илюха 'Сырная угроза' -
Пусть вас не обманывает его безобидный вид,
на самом деле под этой оболочкой скрывается настоящий голодный зверь,
готовый в любую минуту сожрать всё: от простой слойки с сыром до целого Белаза,
наполненного картошкой, приправленной сотнями литров сырного соуса.
И 8 бургеров, съеденных меньше чем за час, тому подтверждение.

Арсений 'Повелитель пиццы' -
Это тот самый случай, когда однозначно не скажешь, на что он способен.
Наверное, вы подумали, что человек довольно-таки приличных размеров,
и на легком съедающий две самых больших пиццы из додо, должен уверенно
занимать лидерскую позицию. Но у него есть некоторые временные трудности,
которые мешают ему полностью раскрыться, и поэтому мы называем его темная лошадка.
""";

    static String date_place = """
XX.XX.2025 - Пресс конференция
Место проведения: Проспект Вернадского 78,
корпус И, 3 этаж

XX.XX.2025 - Бой
Место проведения: Проспект Вернадского,
тц Avenue, фудкорт
""";

    static String purchase_ticket = """

Для покупки билета переведите
300р по номеру +79167359710 ТБанк
В описании укажите ФИО, ник в telegram
и фразу 'входной билет на бой'
""";

    static String register_bet = """
Чтобы зарегистрировать ставку,
необходимо перевести от 100 до
2000 рублей по номеру +79167359710 ТБанк
В описании укажите ФИО, ник в telegram
и фразу 'Илья/Арсений победит/вырвет'
Ставка принимается, если у Вас есть входной билет
""";

    @Autowired
    public TextStorage(MediaService mediaService){
        TextStorage.mediaService = mediaService;

    }

    public static String datePlace(){
        String conf = mediaService.findById("conf_date").getCode();
        String battle = mediaService.findById("battle_date").getCode();
        return String.format("""
%s - Пресс конференция
Место проведения: Проспект Вернадского 78,
корпус И, 3 этаж

%s - Бой
Место проведения: Проспект Вернадского,
тц Avenue, фудкорт
""", conf, battle);
    }
}
