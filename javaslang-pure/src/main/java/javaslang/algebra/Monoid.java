/*     / \____  _    _  ____   ______  / \ ____  __    _______
 *    /  /    \/ \  / \/    \ /  /\__\/  //    \/  \  //  /\__\   JΛVΛSLΛNG
 *  _/  /  /\  \  \/  /  /\  \\__\\  \  //  /\  \ /\\/ \ /__\ \   Copyright 2014-2017 Javaslang, http://javaslang.io
 * /___/\_/  \_/\____/\_/  \_/\__\/__/\__\_/  \_//  \__/\_____/   Licensed under the Apache License, Version 2.0
 */
package javaslang.algebra;

import javaslang.collection.Foldable;
import java.util.Objects;
import java.util.function.Function;

/**
 * <p>A Monoid is a {@linkplain javaslang.algebra.Semigroup} (types with an associative binary operation) that has an
 * identity element {@code zero}.</p>
 * <p>Given a type {@code A}, instances of Monoid should satisfy the following laws:</p>
 * <ul>
 * <li>Associativity: {@code combine(combine(x,y),z) == combine(x,combine(y,z))} for any {@code x,y,z} of type
 * {@code A}.</li>
 * <li>Identity: {@code combine(zero(), x) == x == combine(x, zero())} for any {@code x} of type {@code A}.</li>
 * </ul>
 * <p>Example: {@linkplain java.lang.String} is a Monoid with zero {@code ""} (empty String) and String concatenation
 * {@code +} as combine operation.</p>
 * <p>Please note that some types can be viewed as a monoid in more than one way, e.g. both addition and multiplication
 * on numbers.</p>
 *
 * Folding:
 *
 * <ul>
 * <li>{@link #fold(Monoid, Foldable)}</li>
 * <li>{@link #foldLeft(Monoid, Foldable)}</li>
 * <li>{@link #foldMap(Monoid, Foldable, Function)}</li>
 * <li>{@link #foldRight(Monoid, Foldable)}</li>
 * </ul>
 *
 * @param <A> A type.
 * @author Daniel Dietrich
 * @since 1.1.0
 */
public interface Monoid<A> extends Semigroup<A> {

    static <A> Monoid<A> of(A zero, Semigroup<A> semigroup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <A> Monoid<Function<A, A>> endoMonoid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The unique neutral element regarding {@linkplain #combine(Object, Object)}.
     *
     * @return The zero element of this Monoid
     */
    A zero();

    // -- Fold operations
    static <T> T fold(Monoid<T> monoid, Foldable<T> foldable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> T foldLeft(Monoid<T> monoid, Foldable<T> foldable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T, U> U foldMap(Monoid<U> monoid, Foldable<T> foldable, Function<? super T, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> T foldRight(Monoid<T> monoid, Foldable<T> foldable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
