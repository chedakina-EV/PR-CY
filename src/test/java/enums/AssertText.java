package enums;

import lombok.Getter;

@Getter
public enum AssertText {
    PAGE_TITLE("Служба поддержки сайта PR-CY.ru"),
    FORM_TITLE("Подбор запросов"),
    BUTTON_NAME_ADD("Добавить"),
    ANY_SYMBOLS_TEXT_OF_REQUESTS_AND_LIMITS("Запросов: 1, спишется лимитов: 2"),
    WORDS_SEPARATED_BY_COMMAS_TEXT_OF_REQUESTS_AND_LIMITS("Запросов: 2, спишется лимитов: 4"),
    COLOR_ERROR("rgb(199, 72, 43)"),
    COLOR_NOT_ERROR("rgb(53, 66, 81)"),
    OPEN_DROP_DOWN_LIST("true"),
    DROP_DOWN_LIST_YANDEX("Яндекс"),
    DROP_DOWN_LIST_LANGUAGE("Нет данных");

    private final String assertText;

    AssertText(String assertText) {
        this.assertText = assertText;
    }
}
