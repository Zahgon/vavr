/*     / \____  _    _  ____   ______  / \ ____  __    _______
 *    /  /    \/ \  / \/    \ /  /\__\/  //    \/  \  //  /\__\   JΛVΛSLΛNG
 *  _/  /  /\  \  \/  /  /\  \\__\\  \  //  /\  \ /\\/ \ /__\ \   Copyright 2014-2017 Javaslang, http://javaslang.io
 * /___/\_/  \_/\____/\_/  \_/\__\/__/\__\_/  \_//  \__/\_____/   Licensed under the Apache License, Version 2.0
 */
package javaslang.collection;

import javaslang.*;
import javaslang.control.Option;
import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.*;
import java.util.stream.Collector;

/**
 * An immutable {@code HashSet} implementation.
 *
 * @param <T> Component type
 * @author Ruslan Sennov, Patryk Najda, Daniel Dietrich
 * @since 2.0.0
 */
public final class LinkedHashSet<T> implements Kind1<LinkedHashSet<?>, T>, Set<T>, Serializable {

    private static final long serialVersionUID = 1L;

    private static final LinkedHashSet<?> EMPTY = new LinkedHashSet<>(LinkedHashMap.empty());

    private final LinkedHashMap<T, Object> map;

    private LinkedHashSet(LinkedHashMap<T, Object> map) {
        this.map = map;
    }

    @SuppressWarnings("unchecked")
    public static <T> LinkedHashSet<T> empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> LinkedHashSet<T> wrap(LinkedHashMap<T, Object> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Collector<T, ArrayList<T>, LinkedHashSet<T>> collector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> LinkedHashSet<T> narrow(LinkedHashSet<? extends T> linkedHashSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> LinkedHashSet<T> of(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> LinkedHashSet<T> of(T... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> LinkedHashSet<T> tabulate(int n, Function<? super Integer, ? extends T> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> LinkedHashSet<T> fill(int n, Supplier<? extends T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> LinkedHashSet<T> ofAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Boolean> ofAll(boolean[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Byte> ofAll(byte[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Character> ofAll(char[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Double> ofAll(double[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Float> ofAll(float[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Integer> ofAll(int[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Long> ofAll(long[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Short> ofAll(short[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Integer> range(int from, int toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Character> range(char from, char toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Integer> rangeBy(int from, int toExclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Character> rangeBy(char from, char toExclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Double> rangeBy(double from, double toExclusive, double step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Long> range(long from, long toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Long> rangeBy(long from, long toExclusive, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Integer> rangeClosed(int from, int toInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Character> rangeClosed(char from, char toInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Integer> rangeClosedBy(int from, int toInclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Character> rangeClosedBy(char from, char toInclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Double> rangeClosedBy(double from, double toInclusive, double step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Long> rangeClosed(long from, long toInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Long> rangeClosedBy(long from, long toInclusive, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> add(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> addAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> diff(Set<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> distinct() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> distinctBy(Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> LinkedHashSet<T> distinctBy(Function<? super T, ? extends U> keyExtractor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> drop(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> dropRight(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> dropUntil(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> dropWhile(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> filter(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> LinkedHashSet<U> flatMap(Function<? super T, ? extends Iterable<? extends U>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> U foldRight(U zero, BiFunction<? super T, ? super U, ? extends U> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <C> Map<C, LinkedHashSet<T>> groupBy(Function<? super T, ? extends C> classifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<LinkedHashSet<T>> grouped(long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasDefiniteSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T head() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Option<T> headOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Option<LinkedHashSet<T>> initOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> intersect(Set<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isTraversableAgain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> LinkedHashSet<U> map(Function<? super T, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String mkString(CharSequence prefix, CharSequence delimiter, CharSequence suffix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple2<LinkedHashSet<T>, LinkedHashSet<T>> partition(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> peek(Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> remove(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> removeAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> replace(T currentElement, T newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> replaceAll(T currentElement, T newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> retainAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> scan(T zero, BiFunction<? super T, ? super T, ? extends T> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> LinkedHashSet<U> scanLeft(U zero, BiFunction<? super U, ? super T, ? extends U> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> LinkedHashSet<U> scanRight(U zero, BiFunction<? super T, ? super U, ? extends U> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<LinkedHashSet<T>> sliding(long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<LinkedHashSet<T>> sliding(long size, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple2<LinkedHashSet<T>, LinkedHashSet<T>> span(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> tail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Option<LinkedHashSet<T>> tailOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> take(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> takeRight(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> takeUntil(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<T> takeWhile(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <U> U transform(Function<? super LinkedHashSet<T>, ? extends U> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public java.util.LinkedHashSet<T> toJavaSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public LinkedHashSet<T> union(Set<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T1, T2> Tuple2<LinkedHashSet<T1>, LinkedHashSet<T2>> unzip(Function<? super T, Tuple2<? extends T1, ? extends T2>> unzipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T1, T2, T3> Tuple3<LinkedHashSet<T1>, LinkedHashSet<T2>, LinkedHashSet<T3>> unzip3(Function<? super T, Tuple3<? extends T1, ? extends T2, ? extends T3>> unzipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> LinkedHashSet<Tuple2<T, U>> zip(Iterable<? extends U> that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> LinkedHashSet<Tuple2<T, U>> zipAll(Iterable<? extends U> that, T thisElem, U thatElem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LinkedHashSet<Tuple2<T, Long>> zipWithIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -- Object
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public boolean equals(Object o) {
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

    private static <T> LinkedHashMap<T, Object> addAll(LinkedHashMap<T, Object> initial, Iterable<? extends T> additional) {
        LinkedHashMap<T, Object> that = initial;
        for (T t : additional) {
            that = that.put(t, t);
        }
        return that;
    }

    // -- Serialization
    /**
     * {@code writeReplace} method for the serialization proxy pattern.
     * <p>
     * The presence of this method causes the serialization system to emit a SerializationProxy instance instead of
     * an instance of the enclosing class.
     *
     * @return A SerialiationProxy for this enclosing class.
     */
    private Object writeReplace() {
        return new SerializationProxy<>(this.map);
    }

    /**
     * {@code readObject} method for the serialization proxy pattern.
     * <p>
     * Guarantees that the serialization system will never generate a serialized instance of the enclosing class.
     *
     * @param stream An object serialization stream.
     * @throws InvalidObjectException This method will throw with the message "Proxy required".
     */
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Proxy required");
    }

    /**
     * A serialization proxy which, in this context, is used to deserialize immutable, linked Lists with final
     * instance fields.
     *
     * @param <T> The component type of the underlying list.
     */
    // DEV NOTE: The serialization proxy pattern is not compatible with non-final, i.e. extendable,
    // classes. Also, it may not be compatible with circular object graphs.
    private static final class SerializationProxy<T> implements Serializable {

        private static final long serialVersionUID = 1L;

        // the instance to be serialized/deserialized
        private transient LinkedHashMap<T, Object> map;

        /**
         * Constructor for the case of serialization, called by {@link LinkedHashSet#writeReplace()}.
         * <p/>
         * The constructor of a SerializationProxy takes an argument that concisely represents the logical state of
         * an instance of the enclosing class.
         *
         * @param map a Cons
         */
        SerializationProxy(LinkedHashMap<T, Object> map) {
            this.map = map;
        }

        /**
         * Write an object to a serialization stream.
         *
         * @param s An object serialization stream.
         * @throws IOException If an error occurs writing to the stream.
         */
        private void writeObject(ObjectOutputStream s) throws IOException {
            s.defaultWriteObject();
            s.writeInt(map.size());
            for (Tuple2<T, Object> e : map) {
                s.writeObject(e._1);
            }
        }

        /**
         * Read an object from a deserialization stream.
         *
         * @param s An object deserialization stream.
         * @throws ClassNotFoundException If the object's class read from the stream cannot be found.
         * @throws InvalidObjectException If the stream contains no list elements.
         * @throws IOException            If an error occurs reading from the stream.
         */
        private void readObject(ObjectInputStream s) throws ClassNotFoundException, IOException {
            s.defaultReadObject();
            final int size = s.readInt();
            if (size < 0) {
                throw new InvalidObjectException("No elements");
            }
            LinkedHashMap<T, Object> temp = LinkedHashMap.empty();
            for (int i = 0; i < size; i++) {
                @SuppressWarnings("unchecked")
                final T element = (T) s.readObject();
                temp = temp.put(element, element);
            }
            map = temp;
        }

        /**
         * {@code readResolve} method for the serialization proxy pattern.
         * <p>
         * Returns a logically equivalent instance of the enclosing class. The presence of this method causes the
         * serialization system to translate the serialization proxy back into an instance of the enclosing class
         * upon deserialization.
         *
         * @return A deserialized instance of the enclosing class.
         */
        private Object readResolve() {
            return map.isEmpty() ? LinkedHashSet.empty() : new LinkedHashSet<>(map);
        }
    }
}
