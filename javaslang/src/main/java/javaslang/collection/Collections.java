/*     / \____  _    _  ____   ______  / \ ____  __    _______
 *    /  /    \/ \  / \/    \ /  /\__\/  //    \/  \  //  /\__\   JΛVΛSLΛNG
 *  _/  /  /\  \  \/  /  /\  \\__\\  \  //  /\  \ /\\/ \ /__\ \   Copyright 2014-2017 Javaslang, http://javaslang.io
 * /___/\_/  \_/\____/\_/  \_/\__\/__/\__\_/  \_//  \__/\_____/   Licensed under the Apache License, Version 2.0
 */
package javaslang.collection;

import javaslang.control.Option;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.function.*;

/**
 * Internal class, containing helpers.
 *
 * @author Daniel Dietrich
 * @since 2.0.0
 */
final class Collections {

    @SuppressWarnings("unchecked")
    static <C extends Traversable<T>, T> C removeAll(C collection, T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <C extends Traversable<T>, T> C removeAll(C collection, Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <C extends Traversable<T>, T> C retainAll(C collection, Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, C, R extends Iterable<T>> Map<C, R> groupBy(Traversable<T> collection, Function<? super T, ? extends C> classifier, Function<? super Iterable<T>, R> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Option<Integer> indexOption(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // checks, if the *elements* of the given iterables are equal
    static boolean equals(Iterable<?> iterable1, Iterable<?> iterable2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // hashes the elements of an iterable
    static int hash(Iterable<?> iterable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T, U, C extends Iterable<U>, R extends Traversable<U>> R scanLeft(Iterable<? extends T> elements, U zero, BiFunction<? super U, ? super T, ? extends U> operation, C cumulativeResult, BiFunction<C, U, C> combiner, Function<C, R> finisher) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T, U, C extends Iterable<U>, R extends Traversable<U>> R scanRight(Iterable<? extends T> elements, U zero, BiFunction<? super T, ? super U, ? extends U> operation, C cumulativeResult, BiFunction<C, U, C> combiner, Function<C, R> finisher) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <T, S extends Seq<T>> Iterator<S> crossProduct(S empty, S seq, int power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <C extends Traversable<T>, T> C tabulate(int n, Function<? super Integer, ? extends T> f, C empty, Function<T[], C> of) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <C extends Traversable<T>, T> C fill(int n, Supplier<? extends T> s, C empty, Function<T[], C> of) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Iterator<T> tabulate(int n, Function<? super Integer, ? extends T> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Iterator<T> fill(int n, Supplier<? extends T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private static <T> Seq<T> seq(Iterable<? extends T> iterable) {
        if (iterable instanceof Seq) {
            return (Seq<T>) iterable;
        } else {
            return List.ofAll(iterable);
        }
    }
}
