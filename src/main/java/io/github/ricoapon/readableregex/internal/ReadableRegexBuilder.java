package io.github.ricoapon.readableregex.internal;

import io.github.ricoapon.readableregex.PatternFlag;
import io.github.ricoapon.readableregex.ReadableRegex;
import io.github.ricoapon.readableregex.ReadableRegexPattern;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Implementation that builds the regular expressions.
 */
public abstract class ReadableRegexBuilder<T extends ReadableRegex<T>> implements ReadableRegex<T> {

    /**
     * The internal regular expression. This field should only be modified using the {@link #_addRegex(String)} method.
     */
    private final StringBuilder regexBuilder = new StringBuilder();

    /**
     * Indicates whether the flag {@link PatternFlag#MULTILINE} should be enabled when building the pattern object.
     */
    private boolean enableMultilineFlag = false;

    /**
     * List of group names in order. If the name is {@code null}, it means it is an unnamed group.
     */
    private final List<String> groups = new ArrayList<>();

    @SuppressWarnings("MagicConstant")
    @Override
    public ReadableRegexPattern buildWithFlags(PatternFlag... patternFlags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return {@code this} casted to {@code T}.
     */
    private T thisT() {
        //noinspection unchecked
        return (T) this;
    }

    /**
     * Adds the regular expression to {@link #regexBuilder}.
     * @param regex The regular expression.
     * @return This builder.
     */
    private T _addRegex(String regex) {
        Objects.requireNonNull(regex);
        regexBuilder.append(regex);
        return thisT();
    }

    @Override
    public T regexFromString(String regex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T add(ReadableRegexPattern pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T literal(String literalValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T digit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T whitespace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T tab() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T oneOf(ReadableRegex<?>... regexBuilders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T range(char... boundaries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T notInRange(char... boundaries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T anyCharacterOf(String characters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T anyCharacterExcept(String characters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T wordCharacter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T nonWordCharacter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T wordBoundary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T nonWordBoundary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T anyCharacter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T startOfLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T startOfInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T endOfLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T endOfInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T oneOrMore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T optional() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T zeroOrMore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private T _countRange(int n, Integer m) {
        if (n < 0 || m <= 0) {
            throw new IllegalArgumentException("The number of times the block should repeat must be larger than zero.");
        } else if (n > m) {
            throw new IllegalArgumentException("The ranges of the repeating block must be valid. Please make n smaller than m.");
        }
        if (Integer.MAX_VALUE == m) {
            return _addRegex("{" + n + ",}");
        }
        return _addRegex("{" + n + "," + m + "}");
    }

    @Override
    public T exactlyNTimes(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T atLeastNTimes(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T betweenNAndMTimes(int n, int m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T reluctant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T possessive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T startGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T startGroup(String groupName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T startUnnamedGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T startPositiveLookbehind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T startNegativeLookbehind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T startPositiveLookahead() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T startNegativeLookahead() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T endGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
