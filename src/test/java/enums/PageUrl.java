package enums;

import lombok.Getter;

@Getter
public enum PageUrl {
    TELEGRAM_URL("https://t.me/prcynews"),
    SUPPORT_URL("https://pr-cy.ru/support/new/"),
    VALID_DOMAIN("https://bbschool.ru/"),
    INVALID_DOMAIN("ббскул.ru");

    private final String pageUrl;

    PageUrl(String pageUrl){
        this.pageUrl = pageUrl;
    }
}
