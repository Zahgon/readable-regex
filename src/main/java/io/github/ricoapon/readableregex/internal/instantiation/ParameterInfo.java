package io.github.ricoapon.readableregex.internal.instantiation;

/**
 * Container for information needed about parameters of a constructor.
 */
public class ParameterInfo {

    private final String name;

    private final Class<?> type;

    public ParameterInfo(String name, Class<?> type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
