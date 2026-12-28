package Tests;

import enums.AssertText;
import enums.KeywordSelection;
import enums.PageUrl;
import io.qameta.allure.Epic;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.By;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Страница Мониторинг бренда в Google AI & ChatGPT.")
public class AiSerpTest extends BaseTest {

    @Test
    @DisplayName("Проверка работы кнопки Мы в Telegram")
    public void linkTelegram() {
        aiSerpPage.clickLinkTelegram();
        aiSerpPage.switchToWindow();

        assertEquals(2, aiSerpPage.countWindow());
        assertTrue(aiSerpPage.logoTelegramVisible());
        assertEquals(PageUrl.TELEGRAM_URL.getPageUrl(), aiSerpPage.getWindowUrl());
    }

    @Test
    @DisplayName("Проверка работы кнопки Нашли ошибку?")
    public void linkFoundError() {
        aiSerpPage.clickLinkFoundError();
        aiSerpPage.switchToWindow();

        assertEquals(2, aiSerpPage.countWindow());
        assertTrue(aiSerpPage.formNameVisible());
        assertEquals(AssertText.PAGE_TITLE.getAssertText(), aiSerpPage.getTextFormName());
        assertEquals(PageUrl.SUPPORT_URL.getPageUrl(), aiSerpPage.getWindowUrl());
    }

    @Test
    @DisplayName("Проверка работы кнопки Подбор запросов с AI")
    public void buttonKeywordResearchWithAI() {
        aiSerpPage.clickButtonKeywordResearchWithAI();

        assertTrue(aiSerpPage.areaModalVisible());
        assertEquals(AssertText.FORM_TITLE.getAssertText(), aiSerpPage.areaModalText());
    }

    @Test
    @DisplayName("Проверка работы формы Подбор запросов")
    public void formKeywordSelection() {
        aiSerpPage.clickButtonKeywordResearchWithAI();
        aiSerpPage.inputTextBrandName();
        aiSerpPage.inputTextAreaTypesOfActivities();
        aiSerpPage.clickButtonGenerateWithAI();

        assertTrue(aiSerpPage.buttonAddVisible());
        assertTrue(aiSerpPage.textAreaVisible());
        assertEquals(AssertText.BUTTON_NAME_ADD.getAssertText(), aiSerpPage.getTextButtonAdd());
    }

    @ParameterizedTest
    @MethodSource("provideWordsForField")
    @DisplayName("Проверка работы поля Ключевые слова на ввод любых символов.")
    public void KeywordsField(String Keywords, String requestAndLimit) {
        aiSerpPage.inputTextKeywordsField(Keywords);

        assertEquals(requestAndLimit, aiSerpPage.getTextOfRequestsAndLimits());
    }

    @Test
    @DisplayName("Проверка работы поля Домен на ввод валидного домена")
    public void validDomain() {
        aiSerpPage.inputValidDomain();

        assertTrue(aiSerpPage.errorDomainEmpty());
        assertEquals(AssertText.COLOR_NOT_ERROR.getAssertText(), aiSerpPage.colorBorderDomain());
    }

    @Test
    @DisplayName("Проверка работы поля Домен на ввод невалидного домена")
    public void invalidDomain() {
        aiSerpPage.inputInvalidDomain();

        assertTrue(aiSerpPage.errorVisible());
        assertEquals(AssertText.COLOR_ERROR.getAssertText(), aiSerpPage.colorErrorBorderDomain());
    }

    @Test
    @DisplayName("Проверка работы поля Бренды на ввод любых символов")
    public void brandsField() {
        aiSerpPage.inputBrandsField();

        assertTrue(aiSerpPage.errorBrandsFieldEmpty());
        assertEquals(AssertText.COLOR_NOT_ERROR.getAssertText(), aiSerpPage.colorBorderBrandsField());
    }

    @ParameterizedTest
    @MethodSource("provideCheckboxLocator")
    @DisplayName("Проверка работы чекбоксов.")
    public void checkbox(By locator, By locatorChecked) {
        aiSerpPage.clickCheckbox(locator);

        assertTrue(aiSerpPage.checkboxVisible(locatorChecked));
    }

    @Test
    @DisplayName("Проверка работы выпадающего списка Google")
    public void dropDownListGoogle() {
       aiSerpPage.clickDropDownListGoogle();

       assertEquals(AssertText.OPEN_DROP_DOWN_LIST.getAssertText(), aiSerpPage.openDropDownList());
    }

    @Test
    @DisplayName("Проверка переключения выпадающего списка Google")
    public void togglingDropDownListGoogle() {
        aiSerpPage.clickDropDownListGoogle();
        aiSerpPage.clickYandex();

        assertEquals(AssertText.DROP_DOWN_LIST_YANDEX.getAssertText(), aiSerpPage.DropDownListYandex());
    }

    @Test
    @DisplayName("Проверка работы выпадающего списка Начните вводить регион на ввод валидных данных")
    public void dropDownListStartTypingARegionEnterValidData() {
        aiSerpPage.inputDataDropDownListStartTypingARegion();

        assertTrue(aiSerpPage.dropDownListRegionVisible());
        assertTrue(aiSerpPage.listRegions());
    }

    @Test
    @DisplayName("Проверка работы выпадающего списка Выберите язык при вводе валидных данных")
    public void dropDownListSelectLanguageValidData() {
        aiSerpPage.inputDropDownListSelectLanguage();

        assertTrue(aiSerpPage.dropDownListLanguagesVisible());
        assertTrue(aiSerpPage.ListLanguages());
    }

    @Test
    @DisplayName("Проверка работы сортировки в выпадающем списке Выберете язык при вводе не валидных данных")
    public void dropDownListSelectLanguageInvalidData() {
    aiSerpPage.inputDropDownListSelectLanguageInvalidData();

    assertTrue(aiSerpPage.dropDownLanguagesVisible());
    assertEquals(AssertText.DROP_DOWN_LIST_LANGUAGE.getAssertText(), aiSerpPage.getTextDropDownListLanguage());
    }

    private static Stream<Arguments> provideWordsForField() {
        return Stream.of(
                Arguments.of(
                        KeywordSelection.ANY_SYMBOLS.getKeywordSelection(),
                        AssertText.ANY_SYMBOLS_TEXT_OF_REQUESTS_AND_LIMITS.getAssertText()
                ),
                Arguments.of(
                        KeywordSelection.WORDS_SEPARATED_BY_COMMAS.getKeywordSelection(),
                        AssertText.WORDS_SEPARATED_BY_COMMAS_TEXT_OF_REQUESTS_AND_LIMITS.getAssertText()
                )
        );
    }

    private static Stream<Arguments> provideCheckboxLocator() {
        return Stream.of(
                Arguments.of(
                        By.id("allowSubdomains"),
                        By.cssSelector("span.lgt-checkbox-checked")
                ),
                Arguments.of(
                        By.cssSelector("input[value=\"chatgpt\"]"),
                        By.cssSelector("#aiModels>label>span.lgt-checkbox-checked")
                ),
                Arguments.of(
                        By.cssSelector("input[value=\"deepseek\"]"),
                        By.cssSelector("#aiModels>label>span.lgt-checkbox-checked")
                )
        );
    }
}
