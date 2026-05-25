package io.github.ricoapon.readableregex.internal;

import io.github.ricoapon.readableregex.PatternFlag;
import io.github.ricoapon.readableregex.ReadableRegex;
import io.github.ricoapon.readableregex.ReadableRegexPattern;
import static io.github.ricoapon.readableregex.internal.MethodOrderChecker.Method.*;

/**
 * Subclass of {@link ReadableRegexBuilder} to check whether methods are called in the right order using an instance
 * of {@link MethodOrderChecker}.
 */
public class ReadableRegexOrderChecker<T extends ReadableRegex<T>> extends ReadableRegexBuilder<T> {

    /**
     * Object for maintaining the status of calling methods.
     */
    private final MethodOrderChecker methodOrderChecker;

    /**
     * Constructor.
     * @param methodOrderChecker Object for checking that methods are called in the right order.
     */
    public ReadableRegexOrderChecker(MethodOrderChecker methodOrderChecker) {
        this.methodOrderChecker = methodOrderChecker;
    }

    @Override
    public ReadableRegexPattern buildWithFlags(PatternFlag... patternFlags) {
        throw new UnsupportedOperationException("STUB: not implemented");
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
