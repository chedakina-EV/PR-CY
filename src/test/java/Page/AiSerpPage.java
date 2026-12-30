package Page;

import enums.KeywordSelection;
import enums.PageUrl;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

public class AiSerpPage extends BasePage{
    private final By linkTelegram = By.xpath("//a[./*[contains(text(),'Мы в Telegram')]]");
    private final By logoTelegram = By.className("tgme_head_brand");
    private final By linkFoundError = By.xpath("//a[./*[contains(text(),'Нашли ошибку?')]]");
    private final By formName = By.xpath("//h1[contains(text(),'Служба')]");
    private final By buttonKeywordResearchWithAI = By.xpath(
            "//button[contains(text(),'Подбор запросов с AI')]");
    private final By areaModal = By.className("lgt-modal");
    private final By areaModalTitle = By.className("lgt-modal-title");
    private final By buttonGenerateWithAI = By.xpath(
            "//button[contains(text(),'Сгенерировать c ИИ')]");
    private final By textArea = By.xpath("//div[./*[contains(text(),'Сгенерированные запросы')]]");
    private final By buttonAdd = By.xpath("//button[contains(text(),'Добавить')]");
    private final By inputBrandName = By.xpath("//input[@placeholder='Например: Яндекс']");
    private final By textAreaTypesOfActivities =
            By.xpath("//textarea[@placeholder='Например: поисковая система, облачные сервисы, такси']");
    private final By keywordsField = By.id("keywords");
    private final By requestsAndLimits = By.cssSelector("form.lgt-form>div.prcy-1azpx8r");
    private final By domainField = By.id("domain");
    private final By errorDomain = By.className("lgt-form-item-explain-error");
    private final By brandsField = By.id("brandNames");
    private final By errorBrandsField = By.className("lgt-form-item-explain-error");
    private final By dropDownListGoogle = By.id("engine-1");
    private final By dropDownElementYandex = By.xpath("//div[text()='Яндекс']");
    private final By dropDownYandex = By.cssSelector("div.lgt-select-content-has-value>div.e1s2fw7j6");
    private final By dropDownList = By.className("lgt-select-dropdown-list-holder-inner");
    private final By dropDownListStartTypingARegion = By.id("region-1");
    private final By dropDownListRegion = By.className("lgt-select-dropdown-list-holder-inner");
    private final By regionName = By.cssSelector("div[data='[object Object]']>div");
    private final By dropDownListSelectLanguage = By.id("language-1");
    private final By dropDownListLanguage = By.cssSelector("div#language-1_list~div");
    private final By languageName = By.cssSelector(".lgt-select-dropdown-list-holder-inner>div[title]>div");
    private final By textDropDownListLanguage = By.className("lgt-empty-description");
    private final By dropDownLanguage = By.id("language-1_list");

    public AiSerpPage(WebDriver driver) {
       super(driver);
    }

    @Step("Открыть страницу https://pr-cy.ru/ai-serp/.")
    public void open(){
        driver.get(BASE_URL);
    }

    @Step("Нажать на ссылку Мы в Telegram.")
    public void clickLinkTelegram() {
       driver.findElement(linkTelegram).click();
    }

    public String getWindowUrl() {
        return driver.getCurrentUrl();
    }

    public boolean logoTelegramVisible() {
        return driver.findElement(logoTelegram).isDisplayed();
    }

    public Integer countWindow(){
        return driver.getWindowHandles().size();
    }

    public void switchToWindow() {
        String pr_cyWindow = driver.getWindowHandle();

        for (String windowHandle : driver.getWindowHandles()) {
            if (!pr_cyWindow.equals(windowHandle)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
    }

    @Step("Нажать на ссылку Нашли ошибку?.")
    public void clickLinkFoundError() {
        driver.findElement(linkFoundError).click();
    }

    public boolean formNameVisible() {
        return driver.findElement(formName).isDisplayed();
    }

    public String getTextFormName() {
        return driver.findElement(formName).getText();
    }

    @Step("Нажать на кнопку Подбор запросов с AI.")
    public void clickButtonKeywordResearchWithAI() {
        driver.findElement(buttonKeywordResearchWithAI).click();
    }

    public boolean areaModalVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(areaModal));
        return driver.findElement(areaModal).isDisplayed();
    }

    public String areaModalText() {
        return driver.findElement(areaModalTitle).getText();
    }

    @Step("Нажать на кнопку Сгенерировать с ИИ.")
    public void clickButtonGenerateWithAI() {
        driver.findElement(buttonGenerateWithAI).click();
    }

    public boolean textAreaVisible() {
        return driver.findElement(textArea).isDisplayed();
    }

    public boolean buttonAddVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(buttonAdd));
        return driver.findElement(buttonAdd).isDisplayed();
    }

    public String getTextButtonAdd() {
        return driver.findElement(buttonAdd).getText();
    }

    @Step("Ввести в поле Название бренда.")
    public void inputTextBrandName() {
        driver.findElement(inputBrandName).sendKeys(KeywordSelection.BRAND_NAME.getKeywordSelection());
    }

    @Step("Ввести в поле Виды деятельности.")
    public void inputTextAreaTypesOfActivities() {
        driver.findElement(textAreaTypesOfActivities)
                .sendKeys(KeywordSelection.TYPES_OF_ACTIVITIES.getKeywordSelection());
    }

    @Step("Ввести в поле Ключевые слова.")
    public void inputTextKeywordsField(String word) {
        driver.findElement(keywordsField).sendKeys(word);
    }

    public String getTextOfRequestsAndLimits() {
        return driver.findElement(requestsAndLimits).getText();
    }

    @Step("Ввести в поле Домен валидное значение.")
    public void inputValidDomain() {
        driver.findElement(domainField).sendKeys(PageUrl.VALID_DOMAIN.getPageUrl());
    }

    public boolean errorDomainEmpty() {
        return driver.findElements(errorDomain).isEmpty();
    }

    public String colorBorderDomain() {
        return driver.findElement(domainField).getCssValue("border-color");
    }

    @Step("Ввести в поле Домен не валидное значение.")
    public void inputInvalidDomain() {
        driver.findElement(domainField).sendKeys(PageUrl.INVALID_DOMAIN.getPageUrl());
    }

    public boolean errorVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(errorDomain));
        return driver.findElement(errorDomain).isDisplayed();
    }

    public String colorErrorBorderDomain() {
        return driver.findElement(domainField).getCssValue("border-color");
    }

    @Step("Ввести в поле Бренды.")
    public void inputBrandsField() {
        driver.findElement(brandsField).sendKeys(KeywordSelection.ANY_SYMBOLS.getKeywordSelection());
    }

    public boolean errorBrandsFieldEmpty() {
        return driver.findElements(errorBrandsField).isEmpty();
    }

    public String colorBorderBrandsField() {
        return driver.findElement(brandsField).getCssValue("border-color");
    }

    @Step("Кликнуть на чекбокс.")
    public void clickCheckbox(By locator) {
        driver.findElement(locator).click();
    }

    public boolean checkboxVisible(By locatorChecked) {
        return driver.findElement(locatorChecked).isDisplayed();
    }

    @Step("Нажать на выпадающий список Google.")
    public void clickDropDownListGoogle() {
        driver.findElement(dropDownListGoogle).click();
    }

    public String openDropDownList() {
        return driver.findElement(dropDownListGoogle).getAttribute("aria-expanded");
    }

    @Step("Нажать на Яндекс.")
    public void clickYandex() {
        actions.moveToElement(wait.until(ExpectedConditions.visibilityOfElementLocated(dropDownList)))
                .pause(Duration.ofMillis(200));
        actions.moveToElement(wait.until(ExpectedConditions.visibilityOfElementLocated(dropDownElementYandex)))
                .click().perform();
    }

    public String DropDownListYandex() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(dropDownYandex));
        return driver.findElement(dropDownYandex).getText();
    }

    @Step("Ввести в поле Начните вводить регион")
    public void inputDataDropDownListStartTypingARegion() {
        driver.findElement(dropDownListStartTypingARegion)
                .sendKeys(KeywordSelection.REGION.getKeywordSelection());
    }

    public boolean dropDownListRegionVisible() {
        return driver.findElement(dropDownListRegion).isDisplayed();
    }

    public boolean listRegions() {
        List<WebElement> regions = driver.findElements(regionName);

        List<String> regionsNames = regions.stream()
                .map(el->el.getText().trim())
                .filter(text -> !text.isEmpty())
                .toList();

        return regionsNames.stream()
                .allMatch(text -> text.toUpperCase().startsWith(KeywordSelection.REGION.getKeywordSelection()));
    }

    @Step("Ввести в поле Выберите язык")
    public void inputDropDownListSelectLanguage() {
        driver.findElement(dropDownListSelectLanguage).sendKeys(KeywordSelection.LANGUAGE.getKeywordSelection());
    }

    public boolean dropDownListLanguagesVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(dropDownListLanguage));
        return driver.findElement(dropDownListLanguage).isDisplayed();
    }

    public boolean listLanguages() {
        List<String> regionsNames = driver.findElements(languageName).stream()
                .map(el -> el.getText().trim())
                .filter(text -> !text.isEmpty())
                .toList();

        return regionsNames.getFirst().startsWith(KeywordSelection.LANGUAGE.getKeywordSelection());
    }

    @Step("Ввести в поле Выберите язык")
    public void inputDropDownListSelectLanguageInvalidData() {
        driver.findElement(dropDownListSelectLanguage).sendKeys(KeywordSelection.LANGUAGE_INVALID.getKeywordSelection());
    }

    public boolean dropDownLanguagesVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(dropDownLanguage));
        return driver.findElement(dropDownLanguage).isDisplayed();
    }

    public String getTextDropDownListLanguage() {
        return driver.findElement(textDropDownListLanguage).getText();
    }
}
