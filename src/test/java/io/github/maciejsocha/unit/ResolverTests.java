package io.github.maciejsocha.unit;

import io.github.maciejsocha.locator.Resolver;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ResolverTests {
    private static final String VALID_PATTERN = "input#{0}";
    private static final String INVALID_PATTERN = "input#name";
    private static final String PARAM_NAME = "username";

    @Test
    public void validPatternResolvedTest() {
        String resolvedLocator = Resolver.resolveLocator(VALID_PATTERN, PARAM_NAME);

        Assertions.assertTrue(resolvedLocator.contains(PARAM_NAME));
        Assertions.assertEquals(VALID_PATTERN.split("\\{0}")[0] + PARAM_NAME, resolvedLocator);
    }

    @Test
    public void invalidPatternResolveTest() {
        String resolvedLocator = Resolver.resolveLocator(INVALID_PATTERN, PARAM_NAME);

        Assertions.assertFalse(resolvedLocator.contains(PARAM_NAME));
        Assertions.assertEquals(INVALID_PATTERN, resolvedLocator);
    }
}
