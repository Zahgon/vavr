/*     / \____  _    _  ____   ______  / \ ____  __    _______
 *    /  /    \/ \  / \/    \ /  /\__\/  //    \/  \  //  /\__\   JΛVΛSLΛNG
 *  _/  /  /\  \  \/  /  /\  \\__\\  \  //  /\  \ /\\/ \ /__\ \   Copyright 2014-2017 Javaslang, http://javaslang.io
 * /___/\_/  \_/\____/\_/  \_/\__\/__/\__\_/  \_//  \__/\_____/   Licensed under the Apache License, Version 2.0
 */
package javaslang.collection;

import javaslang.Tuple;
import javaslang.Tuple2;
import javaslang.control.Option;
import java.util.Comparator;
import java.util.Objects;
import java.util.function.*;

/**
 * Implementations of common {@code Map} functions (not intended to be public).
 *
 * @author Ruslan Sennov, Daniel Dietrich
 * @since 2.0.0
 */
final class Maps {

    static <K, V, M extends Map<K, V>> M distinct(M map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M distinctBy(M map, OfEntries<K, V, M> ofEntries, Comparator<? super Tuple2<K, V>> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, U, M extends Map<K, V>> M distinctBy(M map, OfEntries<K, V, M> ofEntries, Function<? super Tuple2<K, V>, ? extends U> keyExtractor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M drop(M map, OfEntries<K, V, M> ofEntries, Supplier<M> emptySupplier, long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M dropRight(M map, OfEntries<K, V, M> ofEntries, Supplier<M> emptySupplier, long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M dropUntil(M map, OfEntries<K, V, M> ofEntries, Predicate<? super Tuple2<K, V>> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M dropWhile(M map, OfEntries<K, V, M> ofEntries, Predicate<? super Tuple2<K, V>> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M filter(M map, OfEntries<K, V, M> ofEntries, BiPredicate<? super K, ? super V> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M filter(M map, OfEntries<K, V, M> ofEntries, Predicate<? super Tuple2<K, V>> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M filterKeys(M map, OfEntries<K, V, M> ofEntries, Predicate<? super K> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M filterValues(M map, OfEntries<K, V, M> ofEntries, Predicate<? super V> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, C, M extends Map<K, V>> Map<C, M> groupBy(M map, OfEntries<K, V, M> ofEntries, Function<? super Tuple2<K, V>, ? extends C> classifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> Iterator<M> grouped(M map, OfEntries<K, V, M> ofEntries, long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <K, V, M extends Map<K, V>> Option<M> initOption(M map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M merge(M map, OfEntries<K, V, M> ofEntries, Map<? extends K, ? extends V> that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <K, V, U extends V, M extends Map<K, V>> M merge(M map, OfEntries<K, V, M> ofEntries, Map<? extends K, U> that, BiFunction<? super V, ? super U, ? extends V> collisionResolution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> Tuple2<M, M> partition(M map, OfEntries<K, V, M> ofEntries, Predicate<? super Tuple2<K, V>> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M peek(M map, Consumer<? super Tuple2<K, V>> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <K, V, U extends V, M extends Map<K, V>> M put(M map, K key, U value, BiFunction<? super V, ? super U, ? extends V> merge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <K, V, M extends Map<K, V>> M put(M map, Tuple2<? extends K, ? extends V> entry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, U extends V, M extends Map<K, V>> M put(M map, Tuple2<? extends K, U> entry, BiFunction<? super V, ? super U, ? extends V> merge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M removeAll(M map, OfEntries<K, V, M> ofEntries, BiPredicate<? super K, ? super V> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M removeKeys(M map, OfEntries<K, V, M> ofEntries, Predicate<? super K> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M removeValues(M map, OfEntries<K, V, M> ofEntries, Predicate<? super V> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <K, V, M extends Map<K, V>> M replace(M map, Tuple2<K, V> currentElement, Tuple2<K, V> newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M replaceAll(M map, Tuple2<K, V> currentElement, Tuple2<K, V> newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M scan(M map, Supplier<M> emptySupplier, Tuple2<K, V> zero, BiFunction<? super Tuple2<K, V>, ? super Tuple2<K, V>, ? extends Tuple2<K, V>> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> Iterator<M> sliding(M map, OfEntries<K, V, M> ofEntries, long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> Iterator<M> sliding(M map, OfEntries<K, V, M> ofEntries, long size, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> Tuple2<M, M> span(M map, OfEntries<K, V, M> ofEntries, Predicate<? super Tuple2<K, V>> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <K, V, M extends Map<K, V>> Option<M> tailOption(M map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M take(M map, OfEntries<K, V, M> ofEntries, long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M takeRight(M map, OfEntries<K, V, M> ofEntries, long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M takeUntil(M map, OfEntries<K, V, M> ofEntries, Predicate<? super Tuple2<K, V>> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <K, V, M extends Map<K, V>> M takeWhile(M map, OfEntries<K, V, M> ofEntries, Predicate<? super Tuple2<K, V>> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @FunctionalInterface
    interface OfEntries<K, V, M extends Map<K, V>> extends Function<Iterable<Tuple2<K, V>>, M> {
    }
}
