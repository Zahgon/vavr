/*     / \____  _    _  ____   ______  / \ ____  __    _______
 *    /  /    \/ \  / \/    \ /  /\__\/  //    \/  \  //  /\__\   JΛVΛSLΛNG
 *  _/  /  /\  \  \/  /  /\  \\__\\  \  //  /\  \ /\\/ \ /__\ \   Copyright 2014-2017 Javaslang, http://javaslang.io
 * /___/\_/  \_/\____/\_/  \_/\__\/__/\__\_/  \_//  \__/\_____/   Licensed under the Apache License, Version 2.0
 */
package javaslang.collection;

import javaslang.Tuple2;
import javaslang.Tuple3;
import javaslang.control.Option;
import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntUnaryOperator;
import java.util.function.Predicate;

/**
 * Interface for immutable, indexed sequences.
 * <p>
 * Efficient random access is characteristic for indexed sequences.
 *
 * @param <T> component type
 * @author Daniel Dietrich
 * @since 2.0.0
 */
public interface IndexedSeq<T> extends Seq<T> {

    long serialVersionUID = 1L;

    @SuppressWarnings("unchecked")
    static <T> IndexedSeq<T> narrow(IndexedSeq<? extends T> indexedSeq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -- Adjusted return types of Seq methods
    @Override
    IndexedSeq<T> append(T element);

    @Override
    IndexedSeq<T> appendAll(Iterable<? extends T> elements);

    @Override
    IndexedSeq<? extends IndexedSeq<T>> combinations();

    @Override
    IndexedSeq<? extends IndexedSeq<T>> combinations(int k);

    @Override
    Iterator<? extends IndexedSeq<T>> crossProduct(int power);

    @Override
    IndexedSeq<T> distinct();

    @Override
    IndexedSeq<T> distinctBy(Comparator<? super T> comparator);

    @Override
    <U> IndexedSeq<T> distinctBy(Function<? super T, ? extends U> keyExtractor);

    @Override
    IndexedSeq<T> drop(long n);

    @Override
    IndexedSeq<T> dropRight(long n);

    @Override
    IndexedSeq<T> dropUntil(Predicate<? super T> predicate);

    @Override
    IndexedSeq<T> dropWhile(Predicate<? super T> predicate);

    @Override
    default boolean endsWith(Seq<? extends T> that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    IndexedSeq<T> filter(Predicate<? super T> predicate);

    @Override
    <U> IndexedSeq<U> flatMap(Function<? super T, ? extends Iterable<? extends U>> mapper);

    @Override
    <C> Map<C, ? extends IndexedSeq<T>> groupBy(Function<? super T, ? extends C> classifier);

    @Override
    default int indexWhere(Predicate<? super T> predicate, int from) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    Iterator<? extends IndexedSeq<T>> grouped(long size);

    @Override
    IndexedSeq<T> init();

    @Override
    Option<? extends IndexedSeq<T>> initOption();

    @Override
    IndexedSeq<T> insert(int index, T element);

    @Override
    IndexedSeq<T> insertAll(int index, Iterable<? extends T> elements);

    @Override
    IndexedSeq<T> intersperse(T element);

    @Override
    default T last() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default int lastIndexOfSlice(Iterable<? extends T> that, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default int lastIndexWhere(Predicate<? super T> predicate, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    <U> IndexedSeq<U> map(Function<? super T, ? extends U> mapper);

    @Override
    IndexedSeq<T> padTo(int length, T element);

    @Override
    IndexedSeq<T> patch(int from, Iterable<? extends T> that, int replaced);

    @Override
    Tuple2<? extends IndexedSeq<T>, ? extends IndexedSeq<T>> partition(Predicate<? super T> predicate);

    @Override
    IndexedSeq<T> peek(Consumer<? super T> action);

    @Override
    IndexedSeq<? extends IndexedSeq<T>> permutations();

    @Override
    IndexedSeq<T> prepend(T element);

    @Override
    IndexedSeq<T> prependAll(Iterable<? extends T> elements);

    @Override
    IndexedSeq<T> remove(T element);

    @Override
    IndexedSeq<T> removeFirst(Predicate<T> predicate);

    @Override
    IndexedSeq<T> removeLast(Predicate<T> predicate);

    @Override
    IndexedSeq<T> removeAt(int index);

    @Override
    IndexedSeq<T> removeAll(T element);

    @Override
    IndexedSeq<T> removeAll(Iterable<? extends T> elements);

    @Override
    IndexedSeq<T> replace(T currentElement, T newElement);

    @Override
    IndexedSeq<T> replaceAll(T currentElement, T newElement);

    @Override
    IndexedSeq<T> retainAll(Iterable<? extends T> elements);

    @Override
    IndexedSeq<T> reverse();

    @Override
    default Iterator<T> reverseIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    IndexedSeq<T> scan(T zero, BiFunction<? super T, ? super T, ? extends T> operation);

    @Override
    <U> IndexedSeq<U> scanLeft(U zero, BiFunction<? super U, ? super T, ? extends U> operation);

    @Override
    <U> IndexedSeq<U> scanRight(U zero, BiFunction<? super T, ? super U, ? extends U> operation);

    @Override
    default int segmentLength(Predicate<? super T> predicate, int from) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    IndexedSeq<T> slice(long beginIndex, long endIndex);

    @Override
    Iterator<? extends IndexedSeq<T>> sliding(long size);

    @Override
    Iterator<? extends IndexedSeq<T>> sliding(long size, long step);

    @Override
    IndexedSeq<T> sorted();

    @Override
    IndexedSeq<T> sorted(Comparator<? super T> comparator);

    @Override
    <U extends Comparable<? super U>> IndexedSeq<T> sortBy(Function<? super T, ? extends U> mapper);

    @Override
    <U> IndexedSeq<T> sortBy(Comparator<? super U> comparator, Function<? super T, ? extends U> mapper);

    @Override
    Tuple2<? extends IndexedSeq<T>, ? extends IndexedSeq<T>> span(Predicate<? super T> predicate);

    @Override
    default boolean startsWith(Iterable<? extends T> that, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    IndexedSeq<T> subSequence(int beginIndex);

    @Override
    IndexedSeq<T> subSequence(int beginIndex, int endIndex);

    @Override
    IndexedSeq<T> tail();

    @Override
    Option<? extends IndexedSeq<T>> tailOption();

    @Override
    IndexedSeq<T> take(long n);

    @Override
    IndexedSeq<T> takeRight(long n);

    @Override
    IndexedSeq<T> takeUntil(Predicate<? super T> predicate);

    @Override
    IndexedSeq<T> takeWhile(Predicate<? super T> predicate);

    @Override
    <U> IndexedSeq<U> unit(Iterable<? extends U> iterable);

    @Override
    <T1, T2> Tuple2<? extends IndexedSeq<T1>, ? extends IndexedSeq<T2>> unzip(Function<? super T, Tuple2<? extends T1, ? extends T2>> unzipper);

    @Override
    <T1, T2, T3> Tuple3<? extends IndexedSeq<T1>, ? extends IndexedSeq<T2>, ? extends IndexedSeq<T3>> unzip3(Function<? super T, Tuple3<? extends T1, ? extends T2, ? extends T3>> unzipper);

    @Override
    IndexedSeq<T> update(int index, T element);

    @Override
    <U> IndexedSeq<Tuple2<T, U>> zip(Iterable<? extends U> that);

    @Override
    <U> IndexedSeq<Tuple2<T, U>> zipAll(Iterable<? extends U> that, T thisElem, U thatElem);

    @Override
    IndexedSeq<Tuple2<T, Long>> zipWithIndex();

    @Override
    @SuppressWarnings("unchecked")
    default int search(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default int search(T element, Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

interface IndexedSeqModule {

    interface LastIndexOfSlice {

        static <T> int lastIndexOfSlice(IndexedSeq<T> t, IndexedSeq<T> slice, int end) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static <T> int findSlice(IndexedSeq<T> t, int p, int maxPtr, IndexedSeq<T> slice) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    interface Search {

        static <T> int binarySearch(IndexedSeq<T> seq, IntUnaryOperator comparison) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
