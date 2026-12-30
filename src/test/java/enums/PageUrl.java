package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum PageUrl {
    TELEGRAM_URL("https://t.me/prcynews"),
    SUPPORT_URL("https://pr-cy.ru/support/new/"),
    VALID_DOMAIN("https://bbschool.ru/"),
    INVALID_DOMAIN("ббскул.ru");

    private final String pageUrl;
}
