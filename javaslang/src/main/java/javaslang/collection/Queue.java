/*     / \____  _    _  ____   ______  / \ ____  __    _______
 *    /  /    \/ \  / \/    \ /  /\__\/  //    \/  \  //  /\__\   JΛVΛSLΛNG
 *  _/  /  /\  \  \/  /  /\  \\__\\  \  //  /\  \ /\\/ \ /__\ \   Copyright 2014-2017 Javaslang, http://javaslang.io
 * /___/\_/  \_/\____/\_/  \_/\__\/__/\__\_/  \_//  \__/\_____/   Licensed under the Apache License, Version 2.0
 */
package javaslang.collection;

import javaslang.*;
import javaslang.control.Option;
import java.io.Serializable;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collector;

/**
 * An immutable {@code Queue} stores elements allowing a first-in-first-out (FIFO) retrieval.
 * <p>
 * Queue API:
 *
 * <ul>
 * <li>{@link #dequeue()}</li>
 * <li>{@link #dequeueOption()}</li>
 * <li>{@link #enqueue(Object)}</li>
 * <li>{@link #enqueue(Object[])}</li>
 * <li>{@link #enqueueAll(Iterable)}</li>
 * <li>{@link #peek()}</li>
 * <li>{@link #peekOption()}</li>
 * </ul>
 *
 * A Queue internally consists of a front List containing the front elements of the Queue in the correct order and a
 * rear List containing the rear elements of the Queue in reverse order.
 * <p>
 * When the front list is empty, front and rear are swapped and rear is reversed. This implies the following queue
 * invariant: {@code front.isEmpty() => rear.isEmpty()}.
 * <p>
 * See Okasaki, Chris: <em>Purely Functional Data Structures</em> (p. 42 ff.). Cambridge, 2003.
 *
 * @param <T> Component type of the Queue
 * @author Daniel Dietrich
 * @since 2.0.0
 */
public class Queue<T> implements Kind1<Queue<?>, T>, LinearSeq<T>, Serializable {

    private static final long serialVersionUID = 1L;

    private static final Queue<?> EMPTY = new Queue<>(List.empty(), List.empty());

    private final List<T> front;

    private final List<T> rear;

    /**
     * Creates a Queue consisting of a front List and a rear List.
     * <p>
     * For a {@code Queue(front, rear)} the following invariant holds: {@code Queue is empty <=> front is empty}.
     * In other words: If the Queue is not empty, the front List contains at least one element.
     *
     * @param front A List of front elements, in correct order.
     * @param rear  A List of rear elements, in reverse order.
     */
    private Queue(List<T> front, List<T> rear) {
        final boolean frontIsEmpty = front.isEmpty();
        this.front = frontIsEmpty ? rear.reverse() : front;
        this.rear = frontIsEmpty ? front : rear;
    }

    public static <T> Collector<T, ArrayList<T>, Queue<T>> collector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> Queue<T> empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> Queue<T> narrow(Queue<? extends T> queue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Queue<T> of(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("varargs")
    @SafeVarargs
    public static <T> Queue<T> of(T... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> Queue<T> ofAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Boolean> ofAll(boolean[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Byte> ofAll(byte[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Character> ofAll(char[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Double> ofAll(double[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Float> ofAll(float[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Integer> ofAll(int[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Long> ofAll(long[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Short> ofAll(short[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Queue<T> tabulate(int n, Function<? super Integer, ? extends T> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Queue<T> fill(int n, Supplier<? extends T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Character> range(char from, char toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Character> rangeBy(char from, char toExclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Double> rangeBy(double from, double toExclusive, double step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Integer> range(int from, int toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Integer> rangeBy(int from, int toExclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Long> range(long from, long toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Long> rangeBy(long from, long toExclusive, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Character> rangeClosed(char from, char toInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Character> rangeClosedBy(char from, char toInclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Double> rangeClosedBy(double from, double toInclusive, double step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Integer> rangeClosed(int from, int toInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Integer> rangeClosedBy(int from, int toInclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Long> rangeClosed(long from, long toInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Queue<Long> rangeClosedBy(long from, long toInclusive, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Tuple2<T, Queue<T>> dequeue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Option<Tuple2<T, Queue<T>>> dequeueOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Queue<T> enqueue(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public Queue<T> enqueue(T... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Queue<T> enqueueAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T peek() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Option<T> peekOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -- Adjusted return types of Seq methods
    @Override
    public Queue<T> append(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> appendAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<Queue<T>> combinations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<Queue<T>> combinations(int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<Queue<T>> crossProduct(int power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> distinct() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> distinctBy(Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Queue<T> distinctBy(Function<? super T, ? extends U> keyExtractor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> drop(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> dropRight(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> dropUntil(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> dropWhile(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> filter(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Queue<U> flatMap(Function<? super T, ? extends Iterable<? extends U>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <C> Map<C, Queue<T>> groupBy(Function<? super T, ? extends C> classifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<Queue<T>> grouped(long size) {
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
    public int indexOf(T element, int from) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Option<Queue<T>> initOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> insert(int index, T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> insertAll(int index, Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> intersperse(T element) {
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
    public int lastIndexOf(T element, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Queue<U> map(Function<? super T, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> padTo(int length, T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> patch(int from, Iterable<? extends T> that, int replaced) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple2<Queue<T>, Queue<T>> partition(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> peek(Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<Queue<T>> permutations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> prepend(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> prependAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> remove(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> removeFirst(Predicate<T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> removeLast(Predicate<T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> removeAt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> removeAll(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> removeAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> replace(T currentElement, T newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> replaceAll(T currentElement, T newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> retainAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> scan(T zero, BiFunction<? super T, ? super T, ? extends T> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Queue<U> scanLeft(U zero, BiFunction<? super U, ? super T, ? extends U> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Queue<U> scanRight(U zero, BiFunction<? super T, ? super U, ? extends U> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> slice(long beginIndex, long endIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<Queue<T>> sliding(long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<Queue<T>> sliding(long size, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> sorted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> sorted(Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U extends Comparable<? super U>> Queue<T> sortBy(Function<? super T, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Queue<T> sortBy(Comparator<? super U> comparator, Function<? super T, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple2<Queue<T>, Queue<T>> span(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple2<Queue<T>, Queue<T>> splitAt(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple2<Queue<T>, Queue<T>> splitAt(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple2<Queue<T>, Queue<T>> splitAtInclusive(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean startsWith(Iterable<? extends T> that, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spliterator<T> spliterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> subSequence(int beginIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> subSequence(int beginIndex, int endIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> tail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Option<Queue<T>> tailOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> take(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> takeRight(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> takeUntil(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> takeWhile(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <U> U transform(Function<? super Queue<T>, ? extends U> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Queue<U> unit(Iterable<? extends U> iterable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T1, T2> Tuple2<Queue<T1>, Queue<T2>> unzip(Function<? super T, Tuple2<? extends T1, ? extends T2>> unzipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T1, T2, T3> Tuple3<Queue<T1>, Queue<T2>, Queue<T3>> unzip3(Function<? super T, Tuple3<? extends T1, ? extends T2, ? extends T3>> unzipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<T> update(int index, T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <U> Queue<Tuple2<T, U>> zip(Iterable<? extends U> that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Queue<Tuple2<T, U>> zipAll(Iterable<? extends U> that, T thisElem, U thatElem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Queue<Tuple2<T, Long>> zipWithIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Object readResolve() {
        return isEmpty() ? EMPTY : this;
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
    public String stringPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
