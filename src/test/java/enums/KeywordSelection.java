package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum KeywordSelection {
    BRAND_NAME("black box school"),
    TYPES_OF_ACTIVITIES("IT школа"),
    ANY_SYMBOLS("{[»@%/!_-<>()=$&~`LDz"),
    WORDS_SEPARATED_BY_COMMAS("школа, тестирования"),
    REGION("М"),
    LANGUAGE("Т"),
    LANGUAGE_INVALID("%");

    private final String keywordSelection;
}
