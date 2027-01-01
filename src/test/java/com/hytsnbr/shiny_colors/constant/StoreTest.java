package com.hytsnbr.shiny_colors.constant;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StoreTest {

    @Test
    void success_getByDomain() {
        final var targetHtmlName1 = "ソフマップ";
        final var excepted1 = Store.SOFMAP;
        final var actual1 = Store.getByHtmlName(targetHtmlName1);

        assertEquals(excepted1, actual1);

        final var targetHtmlName2 = "Sofmap";
        final var excepted2 = Store.SOFMAP;
        final var actual2 = Store.getByHtmlName(targetHtmlName2);

        assertEquals(excepted2, actual2);
    }

    @Test
    void throwException_getByDomain() {
        final var targetHtmlName = "TEST";

        assertThrows(IllegalArgumentException.class, () -> Store.getByHtmlName(targetHtmlName));
    }
}
