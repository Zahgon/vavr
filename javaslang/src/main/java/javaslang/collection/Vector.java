/*     / \____  _    _  ____   ______  / \ ____  __    _______
 *    /  /    \/ \  / \/    \ /  /\__\/  //    \/  \  //  /\__\   JΛVΛSLΛNG
 *  _/  /  /\  \  \/  /  /\  \\__\\  \  //  /\  \ /\\/ \ /__\ \   Copyright 2014-2017 Javaslang, http://javaslang.io
 * /___/\_/  \_/\____/\_/  \_/\__\/__/\__\_/  \_//  \__/\_____/   Licensed under the Apache License, Version 2.0
 */
package javaslang.collection;

import javaslang.*;
import javaslang.collection.VectorModule.Combinations;
import javaslang.control.Option;
import java.io.Serializable;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collector;

/**
 * Vector is the default Seq implementation. It provides the best performance in between Array (with constant time element access)
 * and List (with constant time element addition).
 *
 * @param <T> Component type of the Vector.
 * @author Ruslan Sennov
 * @since 2.0.0
 */
public final class Vector<T> implements Kind1<Vector<?>, T>, IndexedSeq<T>, Serializable {

    private static final long serialVersionUID = 1L;

    private static final Vector<?> EMPTY = new Vector<>(HashArrayMappedTrie.empty());

    private final HashArrayMappedTrie<Integer, T> trie;

    private final int indexShift;

    private Vector(HashArrayMappedTrie<Integer, T> trie) {
        this(0, trie);
    }

    private Vector(int indexShift, HashArrayMappedTrie<Integer, T> trie) {
        this.trie = trie;
        this.indexShift = indexShift;
    }

    @SuppressWarnings("unchecked")
    public static <T> Vector<T> empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Collector<T, ArrayList<T>, Vector<T>> collector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> Vector<T> narrow(Vector<? extends T> vector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Vector<T> of(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Vector<T> of(T... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Vector<T> tabulate(int n, Function<? super Integer, ? extends T> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Vector<T> fill(int n, Supplier<? extends T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> Vector<T> ofAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Boolean> ofAll(boolean[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Byte> ofAll(byte[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Character> ofAll(char[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Double> ofAll(double[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Float> ofAll(float[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Integer> ofAll(int[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Long> ofAll(long[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Short> ofAll(short[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Character> range(char from, char toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Character> rangeBy(char from, char toExclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Double> rangeBy(double from, double toExclusive, double step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Integer> range(int from, int toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Integer> rangeBy(int from, int toExclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Long> range(long from, long toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Long> rangeBy(long from, long toExclusive, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Character> rangeClosed(char from, char toInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Character> rangeClosedBy(char from, char toInclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Double> rangeClosedBy(double from, double toInclusive, double step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Integer> rangeClosed(int from, int toInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Integer> rangeClosedBy(int from, int toInclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Long> rangeClosed(long from, long toInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector<Long> rangeClosedBy(long from, long toInclusive, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> append(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> appendAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<Vector<T>> combinations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<Vector<T>> combinations(int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<Vector<T>> crossProduct(int power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> distinct() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> distinctBy(Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Vector<T> distinctBy(Function<? super T, ? extends U> keyExtractor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> drop(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> dropRight(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> dropUntil(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> dropWhile(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> filter(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Vector<U> flatMap(Function<? super T, ? extends Iterable<? extends U>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T head() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <C> Map<C, Vector<T>> groupBy(Function<? super T, ? extends C> classifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<Vector<T>> grouped(long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasDefiniteSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int indexOf(T element, int from) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Option<? extends Vector<T>> initOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> insert(int index, T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> insertAll(int index, Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> intersperse(T element) {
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
    public int lastIndexOf(T element, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Vector<U> map(Function<? super T, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> padTo(int length, T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> patch(int from, Iterable<? extends T> that, int replaced) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple2<Vector<T>, Vector<T>> partition(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> peek(Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<Vector<T>> permutations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> prepend(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> prependAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> remove(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> removeFirst(Predicate<T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> removeLast(Predicate<T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> removeAt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> removeAll(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> removeAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> replace(T currentElement, T newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> replaceAll(T currentElement, T newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public Vector<T> retainAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> scan(T zero, BiFunction<? super T, ? super T, ? extends T> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Vector<U> scanLeft(U zero, BiFunction<? super U, ? super T, ? extends U> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Vector<U> scanRight(U zero, BiFunction<? super T, ? super U, ? extends U> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> slice(long beginIndex, long endIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<Vector<T>> sliding(long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<Vector<T>> sliding(long size, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> sorted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> sorted(Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U extends Comparable<? super U>> Vector<T> sortBy(Function<? super T, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Vector<T> sortBy(Comparator<? super U> comparator, Function<? super T, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple2<Vector<T>, Vector<T>> span(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple2<Vector<T>, Vector<T>> splitAt(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple2<Vector<T>, Vector<T>> splitAt(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple2<Vector<T>, Vector<T>> splitAtInclusive(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spliterator<T> spliterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> subSequence(int beginIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> subSequence(int beginIndex, int endIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> tail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Option<Vector<T>> tailOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> take(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> takeRight(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> takeUntil(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> takeWhile(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <U> U transform(Function<? super Vector<T>, ? extends U> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Vector<U> unit(Iterable<? extends U> iterable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T1, T2> Tuple2<Vector<T1>, Vector<T2>> unzip(Function<? super T, Tuple2<? extends T1, ? extends T2>> unzipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T1, T2, T3> Tuple3<Vector<T1>, Vector<T2>, Vector<T3>> unzip3(Function<? super T, Tuple3<? extends T1, ? extends T2, ? extends T3>> unzipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<T> update(int index, T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Vector<Tuple2<T, U>> zip(Iterable<? extends U> that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> Vector<Tuple2<T, U>> zipAll(Iterable<? extends U> that, T thisElem, U thatElem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Vector<Tuple2<T, Long>> zipWithIndex() {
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

    private static <T> Vector<T> wrap(HashArrayMappedTrie<Integer, T> trie) {
        return trie.isEmpty() ? empty() : new Vector<>(trie);
    }
}

interface VectorModule {

    final class Combinations {

        static <T> Vector<Vector<T>> apply(Vector<T> elements, int k) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
