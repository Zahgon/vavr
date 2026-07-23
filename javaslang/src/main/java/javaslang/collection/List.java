/*     / \____  _    _  ____   ______  / \ ____  __    _______
 *    /  /    \/ \  / \/    \ /  /\__\/  //    \/  \  //  /\__\   JΛVΛSLΛNG
 *  _/  /  /\  \  \/  /  /\  \\__\\  \  //  /\  \ /\\/ \ /__\ \   Copyright 2014-2017 Javaslang, http://javaslang.io
 * /___/\_/  \_/\____/\_/  \_/\__\/__/\__\_/  \_//  \__/\_____/   Licensed under the Apache License, Version 2.0
 */
package javaslang.collection;

import javaslang.*;
import javaslang.collection.List.Nil;
import javaslang.collection.ListModule.Combinations;
import javaslang.collection.ListModule.SplitAt;
import javaslang.control.Option;
import java.io.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collector;

/**
 * An immutable {@code List} is an eager sequence of elements. Its immutability makes it suitable for concurrent programming.
 * <p>
 * A {@code List} is composed of a {@code head} element and a {@code tail} {@code List}.
 * <p>
 * There are two implementations of the {@code List} interface:
 * <ul>
 * <li>{@link Nil}, which represents the empty {@code List}.</li>
 * <li>{@link Cons}, which represents a {@code List} containing one or more elements.</li>
 * </ul>
 * Methods to obtain a {@code List}:
 * <pre>
 * <code>
 * // factory methods
 * List.empty()                        // = List.of() = Nil.instance()
 * List.of(x)                          // = new Cons&lt;&gt;(x, Nil.instance())
 * List.of(Object...)                  // e.g. List.of(1, 2, 3)
 * List.ofAll(Iterable)                // e.g. List.ofAll(Stream.of(1, 2, 3)) = 1, 2, 3
 * List.ofAll(&lt;primitive array&gt;) // e.g. List.of(new int[] {1, 2, 3}) = 1, 2, 3
 *
 * // int sequences
 * List.range(0, 3)              // = 0, 1, 2
 * List.rangeClosed(0, 3)        // = 0, 1, 2, 3
 * </code>
 * </pre>
 *
 * Note: A {@code List} is primary a {@code Seq} and extends {@code Stack} for technical reasons (so {@code Stack} does not need to wrap {@code List}).
 * <p>
 * If operating on a {@code List}, please prefer
 * <ul>
 * <li>{@link #prepend(Object)} over {@link #push(Object)}</li>
 * <li>{@link #prependAll(Iterable)} over {@link #pushAll(Iterable)}</li>
 * <li>{@link #tail()} over {@link #pop()}</li>
 * <li>{@link #tailOption()} over {@link #popOption()}</li>
 * </ul>
 *
 * Factory method applications:
 *
 * <pre>
 * <code>
 * List&lt;Integer&gt;       s1 = List.of(1);
 * List&lt;Integer&gt;       s2 = List.of(1, 2, 3);
 *                           // = List.of(new Integer[] {1, 2, 3});
 *
 * List&lt;int[]&gt;         s3 = List.ofAll(new int[] {1, 2, 3});
 * List&lt;List&lt;Integer&gt;&gt; s4 = List.ofAll(List.of(1, 2, 3));
 *
 * List&lt;Integer&gt;       s5 = List.ofAll(new int[] {1, 2, 3});
 * List&lt;Integer&gt;       s6 = List.ofAll(List.of(1, 2, 3));
 *
 * // cuckoo's egg
 * List&lt;Integer[]&gt;     s7 = List.&lt;Integer[]&gt; of(new Integer[] {1, 2, 3});
 * </code>
 * </pre>
 *
 * Example: Converting a String to digits
 *
 * <pre>
 * <code>
 * // = List(1, 2, 3)
 * List.of("123".toCharArray()).map(c -&gt; Character.digit(c, 10))
 * </code>
 * </pre>
 *
 * See Okasaki, Chris: <em>Purely Functional Data Structures</em> (p. 7 ff.). Cambridge, 2003.
 *
 * @param <T> Component type of the List
 * @author Daniel Dietrich
 * @since 1.1.0
 */
public interface List<T> extends Kind1<List<?>, T>, LinearSeq<T>, Stack<T> {

    long serialVersionUID = 1L;

    static <T> Collector<T, ArrayList<T>, List<T>> collector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> List<T> empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    boolean isEmpty();

    @SuppressWarnings("unchecked")
    static <T> List<T> narrow(List<? extends T> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> List<T> of(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    static <T> List<T> of(T... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <T> List<T> ofAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Boolean> ofAll(boolean[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Byte> ofAll(byte[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Character> ofAll(char[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Double> ofAll(double[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Float> ofAll(float[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Integer> ofAll(int[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Long> ofAll(long[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Short> ofAll(short[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> List<T> tabulate(int n, Function<? super Integer, ? extends T> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> List<T> fill(int n, Supplier<? extends T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Character> range(char from, char toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Character> rangeBy(char from, char toExclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Double> rangeBy(double from, double toExclusive, double step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Integer> range(int from, int toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Integer> rangeBy(int from, int toExclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Long> range(long from, long toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Long> rangeBy(long from, long toExclusive, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Character> rangeClosed(char from, char toInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Character> rangeClosedBy(char from, char toInclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Double> rangeClosedBy(double from, double toInclusive, double step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Integer> rangeClosed(int from, int toInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Integer> rangeClosedBy(int from, int toInclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Long> rangeClosed(long from, long toInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Long> rangeClosedBy(long from, long toInclusive, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> append(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> appendAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<List<T>> combinations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<List<T>> combinations(int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<List<T>> crossProduct(int power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> distinct() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> distinctBy(Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> List<T> distinctBy(Function<? super T, ? extends U> keyExtractor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> drop(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> dropRight(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> dropUntil(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> dropWhile(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> filter(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> List<U> flatMap(Function<? super T, ? extends Iterable<? extends U>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default T get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <C> Map<C, List<T>> groupBy(Function<? super T, ? extends C> classifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<List<T>> grouped(long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default boolean hasDefiniteSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default int indexOf(T element, int from) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Option<List<T>> initOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    int length();

    @Override
    default List<T> insert(int index, T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> insertAll(int index, Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> intersperse(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default boolean isTraversableAgain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default int lastIndexOf(T element, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> List<U> map(Function<? super T, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> padTo(int length, T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> patch(int from, Iterable<? extends T> that, int replaced) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Tuple2<List<T>, List<T>> partition(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default T peek() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Option<T> peekOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> peek(Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<List<T>> permutations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> pop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Option<List<T>> popOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Tuple2<T, List<T>> pop2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Option<Tuple2<T, List<T>>> pop2Option() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> prepend(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> prependAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> push(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    default List<T> push(T... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> pushAll(Iterable<T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> remove(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> removeFirst(Predicate<T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> removeLast(Predicate<T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> removeAt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> removeAll(T removed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> removeAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> replace(T currentElement, T newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> replaceAll(T currentElement, T newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> retainAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> scan(T zero, BiFunction<? super T, ? super T, ? extends T> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> List<U> scanLeft(U zero, BiFunction<? super U, ? super T, ? extends U> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> List<U> scanRight(U zero, BiFunction<? super T, ? super U, ? extends U> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> slice(long beginIndex, long endIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<List<T>> sliding(long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<List<T>> sliding(long size, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> sorted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> sorted(Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U extends Comparable<? super U>> List<T> sortBy(Function<? super T, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> List<T> sortBy(Comparator<? super U> comparator, Function<? super T, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Tuple2<List<T>, List<T>> span(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Tuple2<List<T>, List<T>> splitAt(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Tuple2<List<T>, List<T>> splitAt(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Tuple2<List<T>, List<T>> splitAtInclusive(Predicate<? super T> predicate) {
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
    default List<T> subSequence(int beginIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> subSequence(int beginIndex, int endIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    List<T> tail();

    @Override
    default Option<List<T>> tailOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> take(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> takeRight(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> takeUntil(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> takeWhile(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <U> U transform(Function<? super List<T>, ? extends U> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> List<U> unit(Iterable<? extends U> iterable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <T1, T2> Tuple2<List<T1>, List<T2>> unzip(Function<? super T, Tuple2<? extends T1, ? extends T2>> unzipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <T1, T2, T3> Tuple3<List<T1>, List<T2>, List<T3>> unzip3(Function<? super T, Tuple3<? extends T1, ? extends T2, ? extends T3>> unzipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<T> update(int index, T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> List<Tuple2<T, U>> zip(Iterable<? extends U> that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> List<Tuple2<T, U>> zipAll(Iterable<? extends U> that, T thisElem, U thatElem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default List<Tuple2<T, Long>> zipWithIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Representation of the singleton empty {@code List}.
     *
     * @param <T> Component type of the List.
     * @since 1.1.0
     */
    final class Nil<T> implements List<T>, Serializable {

        private static final long serialVersionUID = 1L;

        private static final Nil<?> INSTANCE = new Nil<>();

        // hidden
        private Nil() {
        }

        @SuppressWarnings("unchecked")
        public static <T> Nil<T> instance() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T head() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int length() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<T> tail() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Instance control for object serialization.
         *
         * @return The singleton instance of Nil.
         * @see java.io.Serializable
         */
        private Object readResolve() {
            return INSTANCE;
        }
    }

    /**
     * Non-empty {@code List}, consisting of a {@code head} and a {@code tail}.
     *
     * @param <T> Component type of the List.
     * @since 1.1.0
     */
    // DEV NOTE: class declared final because of serialization proxy pattern (see Effective Java, 2nd ed., p. 315)
    final class Cons<T> implements List<T>, Serializable {

        private static final long serialVersionUID = 1L;

        private final T head;

        private final List<T> tail;

        private final int length;

        /**
         * Creates a List consisting of a head value and a trailing List.
         *
         * @param head The head
         * @param tail The tail
         */
        private Cons(T head, List<T> tail) {
            this.head = head;
            this.tail = tail;
            this.length = 1 + tail.length();
        }

        @Override
        public T head() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int length() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<T> tail() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@code writeReplace} method for the serialization proxy pattern.
         * <p>
         * The presence of this method causes the serialization system to emit a SerializationProxy instance instead of
         * an instance of the enclosing class.
         *
         * @return A SerialiationProxy for this enclosing class.
         */
        private Object writeReplace() {
            return new SerializationProxy<>(this);
        }

        /**
         * {@code readObject} method for the serialization proxy pattern.
         * <p>
         * Guarantees that the serialization system will never generate a serialized instance of the enclosing class.
         *
         * @param stream An object serialization stream.
         * @throws java.io.InvalidObjectException This method will throw with the message "Proxy required".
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
            private transient Cons<T> list;

            /**
             * Constructor for the case of serialization, called by {@link Cons#writeReplace()}.
             * <p/>
             * The constructor of a SerializationProxy takes an argument that concisely represents the logical state of
             * an instance of the enclosing class.
             *
             * @param list a Cons
             */
            SerializationProxy(Cons<T> list) {
                this.list = list;
            }

            /**
             * Write an object to a serialization stream.
             *
             * @param s An object serialization stream.
             * @throws java.io.IOException If an error occurs writing to the stream.
             */
            private void writeObject(ObjectOutputStream s) throws IOException {
                s.defaultWriteObject();
                s.writeInt(list.length());
                for (List<T> l = list; !l.isEmpty(); l = l.tail()) {
                    s.writeObject(l.head());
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
                if (size <= 0) {
                    throw new InvalidObjectException("No elements");
                }
                List<T> temp = Nil.instance();
                for (int i = 0; i < size; i++) {
                    @SuppressWarnings("unchecked")
                    final T element = (T) s.readObject();
                    temp = temp.prepend(element);
                }
                list = (Cons<T>) temp.reverse();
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
                return list;
            }
        }
    }
}

interface ListModule {

    interface Combinations {

        static <T> List<List<T>> apply(List<T> elements, int k) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    interface SplitAt {

        static <T> Tuple2<List<T>, List<T>> splitByPredicateReversed(List<T> source, Predicate<? super T> predicate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
