package h08;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.callObject;

// ai cannot replace this brainrot
@FunctionalInterface
public interface silly<T, R> {
    R fn(final T t) throws Throwable;

    // lob der lüge - antilopen gang
    default R apply(final T t) {
        return callObject(() -> {
            try {
                return this.fn(t);
            } catch (java.lang.reflect.InvocationTargetException targetException) { // i don't like you.
                throw targetException.getCause(); // please leave.
            }
        });
    }
}
