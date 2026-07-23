/*     / \____  _    _  ____   ______  / \ ____  __    _______
 *    /  /    \/ \  / \/    \ /  /\__\/  //    \/  \  //  /\__\   JΛVΛSLΛNG
 *  _/  /  /\  \  \/  /  /\  \\__\\  \  //  /\  \ /\\/ \ /__\ \   Copyright 2014-2017 Javaslang, http://javaslang.io
 * /___/\_/  \_/\____/\_/  \_/\__\/__/\__\_/  \_//  \__/\_____/   Licensed under the Apache License, Version 2.0
 */
package javaslang.collection;

import javaslang.*;
import javaslang.collection.IteratorModule.*;
import javaslang.control.Option;
import java.math.BigDecimal;
import java.util.*;
import java.util.function.*;
import static java.lang.Double.*;
import static java.math.RoundingMode.HALF_UP;
import static javaslang.collection.IteratorModule.BigDecimalHelper.*;

/**
 * {@code javaslang.collection.Iterator} is a compositional replacement for {@code java.util.Iterator}
 * whose purpose is to iterate <em>once</em> over a sequence of elements.
 * <p>
 * It is recommended to create instances using {@link AbstractIterator} in favor of {@code Iterator}.
 * <p>
 * <strong>Note:</strong> Iterators encapsulate mutable state.
 * They are not meant to be used concurrently by different threads. Do not reuse Iterators, e.g. after passing to
 * {@linkplain List#ofAll(Iterable)}.
 * <p>
 * There are two abstract methods: {@code hasNext} for checking if there is a next element available,
 * and {@code next} which removes the next element from the iterator and returns it. They can be called
 * an arbitrary amount of times. If {@code hasNext} returns false, a call of {@code next} will throw
 * a {@code NoSuchElementException}.
 * <p>
 * <strong>Caution: Other methods than {@code hasNext} and {@code next} can be called only once (exclusively).
 * More specifically, after calling a method it cannot be guaranteed that the next call will succeed.</strong>
 *
 * An Iterator that can be only used once because it is a traversal pointer into a collection, and not a collection
 * itself.
 *
 * @param <T> Component type
 * @author Daniel Dietrich
 * @since 2.0.0
 */
public interface Iterator<T> extends java.util.Iterator<T>, Traversable<T> {

    // DEV-NOTE: we prefer returning empty() over this if !hasNext() == true in order to free memory.
    /**
     * The empty Iterator.
     *
     * @deprecated Will be removed because class loading may cause a deadlock under certain circumstances (see #1773 and https://bugs.openjdk.java.net/browse/JDK-8037567)
     */
    @Deprecated
    Iterator<Object> EMPTY = EmptyIterator.INSTANCE;

    @SuppressWarnings("varargs")
    @SafeVarargs
    static <T> Iterator<T> concat(Iterable<? extends T>... iterables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Iterator<T> concat(Iterable<? extends Iterable<? extends T>> iterables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <T> Iterator<T> empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <T> Iterator<T> narrow(Iterator<? extends T> iterator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Iterator<T> of(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    static <T> Iterator<T> of(T... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <T> Iterator<T> ofAll(Iterable<? extends T> iterable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <T> Iterator<T> ofAll(java.util.Iterator<? extends T> iterator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Boolean> ofAll(boolean[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Byte> ofAll(byte[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Character> ofAll(char[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Double> ofAll(double[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Float> ofAll(float[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Integer> ofAll(int[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Long> ofAll(long[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Short> ofAll(short[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Iterator<T> tabulate(int n, Function<? super Integer, ? extends T> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Iterator<T> fill(int n, Supplier<? extends T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Character> range(char from, char toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Character> rangeBy(char from, char toExclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Double> rangeBy(double from, double toExclusive, double step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<BigDecimal> rangeBy(BigDecimal from, BigDecimal toExclusive, BigDecimal step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Integer> range(int from, int toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Integer> rangeBy(int from, int toExclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Long> range(long from, long toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Long> rangeBy(long from, long toExclusive, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Character> rangeClosed(char from, char toInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Character> rangeClosedBy(char from, char toInclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Double> rangeClosedBy(double from, double toInclusive, double step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Integer> rangeClosed(int from, int toInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Integer> rangeClosedBy(int from, int toInclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Long> rangeClosed(long from, long toInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Long> rangeClosedBy(long from, long toInclusive, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Integer> from(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Integer> from(int value, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Long> from(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Iterator<Long> from(long value, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Iterator<T> continually(Supplier<? extends T> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Iterator<T> iterate(T seed, Function<? super T, ? extends T> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Iterator<T> continually(T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -- Additional methods of Iterator
    // DEV-NOTE: cannot use arg Iterable, it would be ambiguous
    default Iterator<T> concat(java.util.Iterator<? extends T> that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Iterator<T> intersperse(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <U> U transform(Function<? super Iterator<T>, ? extends U> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> Iterator<Tuple2<T, U>> zip(Iterable<? extends U> that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> Iterator<Tuple2<T, U>> zipAll(Iterable<? extends U> that, T thisElem, U thatElem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<Tuple2<T, Long>> zipWithIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <T1, T2> Tuple2<Iterator<T1>, Iterator<T2>> unzip(Function<? super T, Tuple2<? extends T1, ? extends T2>> unzipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <T1, T2, T3> Tuple3<Iterator<T1>, Iterator<T2>, Iterator<T3>> unzip3(Function<? super T, Tuple3<? extends T1, ? extends T2, ? extends T3>> unzipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -- Overridden methods of Traversable
    @Override
    default Iterator<T> distinct() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> distinctBy(Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> Iterator<T> distinctBy(Function<? super T, ? extends U> keyExtractor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> drop(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> dropRight(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> dropUntil(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> dropWhile(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> filter(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Option<T> findLast(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> Iterator<U> flatMap(Function<? super T, ? extends Iterable<? extends U>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> U foldRight(U zero, BiFunction<? super T, ? super U, ? extends U> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default T get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <C> Map<C, Iterator<T>> groupBy(Function<? super T, ? extends C> classifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<Seq<T>> grouped(long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default boolean hasDefiniteSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default T head() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Option<Iterator<T>> initOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default boolean isTraversableAgain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default int length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> Iterator<U> map(Function<? super T, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Tuple2<Iterator<T>, Iterator<T>> partition(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> peek(Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default T reduceLeft(BiFunction<? super T, ? super T, ? extends T> op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default T reduceRight(BiFunction<? super T, ? super T, ? extends T> op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> replace(T currentElement, T newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> replaceAll(T currentElement, T newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    default Iterator<T> retainAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Traversable<T> scan(T zero, BiFunction<? super T, ? super T, ? extends T> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> Iterator<U> scanLeft(U zero, BiFunction<? super U, ? super T, ? extends U> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // not lazy!
    @Override
    default <U> Iterator<U> scanRight(U zero, BiFunction<? super T, ? super U, ? extends U> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<Seq<T>> sliding(long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<Seq<T>> sliding(long size, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Tuple2<Iterator<T>, Iterator<T>> span(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Spliterator<T> spliterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default String stringPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> tail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Option<Iterator<T>> tailOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> take(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> takeRight(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> takeUntil(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> takeWhile(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

interface IteratorModule {

    final class ConcatIterator<T> extends AbstractIterator<T> {

        private final Iterator<? extends Iterator<? extends T>> iterators;

        private Iterator<? extends T> current;

        ConcatIterator(Iterator<? extends Iterator<? extends T>> iterators) {
            this.current = Iterator.empty();
            this.iterators = iterators;
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T getNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    final class DistinctIterator<T, U> extends AbstractIterator<T> {

        private final Iterator<? extends T> that;

        private Set<U> known;

        private final Function<? super T, ? extends U> keyExtractor;

        private T next = null;

        DistinctIterator(Iterator<? extends T> that, Set<U> set, Function<? super T, ? extends U> keyExtractor) {
            this.that = that;
            this.known = set;
            this.keyExtractor = keyExtractor;
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T getNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    final class EmptyIterator implements Iterator<Object> {

        static final EmptyIterator INSTANCE = new EmptyIterator();

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String stringPrefix() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    final class GroupedIterator<T> implements Iterator<Seq<T>> {

        private final Iterator<T> that;

        private final int size;

        private final int step;

        private final int gap;

        private final int preserve;

        private Object[] buffer;

        GroupedIterator(Iterator<T> that, int size, int step) {
            if (size < 1 || step < 1) {
                throw new IllegalArgumentException("size (" + size + ") and step (" + step + ") must both be positive");
            }
            this.that = that;
            this.size = size;
            this.step = step;
            this.gap = Math.max(step - size, 0);
            this.preserve = Math.max(size - step, 0);
            this.buffer = take(that, new Object[size], 0, size);
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Seq<T> next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static void drop(Iterator<?> source, int count) {
            for (int i = 0; i < count && source.hasNext(); i++) {
                source.next();
            }
        }

        private static Object[] take(Iterator<?> source, Object[] target, int offset, int count) {
            int i = offset;
            while (i < count + offset && source.hasNext()) {
                target[i] = source.next();
                i++;
            }
            if (i < target.length) {
                final Object[] result = new Object[i];
                System.arraycopy(target, 0, result, 0, i);
                return result;
            } else {
                return target;
            }
        }
    }

    final class BigDecimalHelper {

        private static final Lazy<BigDecimal> INFINITY_DISTANCE = Lazy.of(() -> {
            final BigDecimal two = BigDecimal.valueOf(2);
            final BigDecimal supremum = BigDecimal.valueOf(Math.nextDown(Double.POSITIVE_INFINITY));
            BigDecimal lowerBound = supremum;
            BigDecimal upperBound = two.pow(Double.MAX_EXPONENT + 1);
            while (true) {
                final BigDecimal magicValue = lowerBound.add(upperBound).divide(two, HALF_UP);
                if (Double.isInfinite(magicValue.doubleValue())) {
                    if (areEqual(magicValue, upperBound)) {
                        return magicValue.subtract(supremum);
                    }
                    upperBound = magicValue;
                } else {
                    lowerBound = magicValue;
                }
            }
        });

        /* scale-independent equality */
        static boolean areEqual(BigDecimal from, BigDecimal toExclusive) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /* parse infinite values also */
        static BigDecimal asDecimal(double number) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
