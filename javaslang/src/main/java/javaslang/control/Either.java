/*     / \____  _    _  ____   ______  / \ ____  __    _______
 *    /  /    \/ \  / \/    \ /  /\__\/  //    \/  \  //  /\__\   JΛVΛSLΛNG
 *  _/  /  /\  \  \/  /  /\  \\__\\  \  //  /\  \ /\\/ \ /__\ \   Copyright 2014-2017 Javaslang, http://javaslang.io
 * /___/\_/  \_/\____/\_/  \_/\__\/__/\__\_/  \_//  \__/\_____/   Licensed under the Apache License, Version 2.0
 */
package javaslang.control;

import javaslang.API;
import javaslang.Value;
import javaslang.collection.Iterator;
import java.io.Serializable;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Either represents a value of two possible types. An Either is either a {@link Left} or a
 * {@link Right}.
 * <p>
 * If the given Either is a Right and projected to a Left, the Left operations have no effect on the Right value.<br>
 * If the given Either is a Left and projected to a Right, the Right operations have no effect on the Left value.<br>
 * If a Left is projected to a Left or a Right is projected to a Right, the operations have an effect.
 * <p>
 * <strong>Example:</strong> A compute() function, which results either in an Integer value (in the case of success) or
 * in an error message of type String (in the case of failure). By convention the success case is Right and the failure
 * is Left.
 *
 * <pre>
 * <code>
 * Either&lt;String,Integer&gt; value = compute().right().map(i -&gt; i * 2).toEither();
 * </code>
 * </pre>
 *
 * If the result of compute() is Right(1), the value is Right(2).<br>
 * If the result of compute() is Left("error), the value is Left("error").
 *
 * @param <L> The type of the Left value of an Either.
 * @param <R> The type of the Right value of an Either.
 * @author Daniel Dietrich
 * @since 1.0.0
 */
public interface Either<L, R> extends Value<R>, Serializable {

    long serialVersionUID = 1L;

    static <L, R> Either<L, R> right(R right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <L, R> Either<L, R> left(L left) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <L, R> Either<L, R> narrow(Either<? extends L, ? extends R> either) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the left value.
     *
     * @return The left value.
     * @throws NoSuchElementException if this is a {@code Right}.
     */
    L getLeft();

    /**
     * Returns whether this Either is a Left.
     *
     * @return true, if this is a Left, false otherwise
     */
    boolean isLeft();

    /**
     * Returns whether this Either is a Right.
     *
     * @return true, if this is a Right, false otherwise
     */
    boolean isRight();

    default LeftProjection<L, R> left() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default RightProjection<L, R> right() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <X, Y> Either<X, Y> bimap(Function<? super L, ? extends X> leftMapper, Function<? super R, ? extends Y> rightMapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <U> U fold(Function<? super L, ? extends U> leftMapper, Function<? super R, ? extends U> rightMapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default R getOrElseGet(Function<? super L, ? extends R> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void orElseRun(Consumer<? super L> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <X extends Throwable> R getOrElseThrow(Function<? super L, X> exceptionFunction) throws X {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Either<R, L> swap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -- Adjusted return types of Monad methods
    @SuppressWarnings("unchecked")
    default <U> Either<L, U> flatMap(Function<? super R, ? extends Either<L, ? extends U>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    default <U> Either<L, U> map(Function<? super R, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default <U> Either<U, R> mapLeft(Function<? super L, ? extends U> leftMapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -- Adjusted return types of Value methods
    default Option<Either<L, R>> filter(Predicate<? super R> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the right value if this is a {@code Right} or throws if this is a {@code Left}.
     *
     * @return the right value
     * @throws NoSuchElementException if this is a Left.
     */
    @Override
    R get();

    @Override
    default boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default Either<L, R> orElse(Either<? extends L, ? extends R> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default Either<L, R> orElse(Supplier<? extends Either<? extends L, ? extends R>> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default boolean isSingleValued() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<R> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Either<L, R> peek(Consumer<? super R> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -- Object.*
    @Override
    boolean equals(Object o);

    @Override
    int hashCode();

    @Override
    String toString();

    // -- Left/Right projections
    /**
     * A left projection of an Either.
     *
     * @param <L> The type of the Left value of an Either.
     * @param <R> The type of the Right value of an Either.
     * @since 1.0.0
     */
    final class LeftProjection<L, R> implements Value<L> {

        private final Either<L, R> either;

        private LeftProjection(Either<L, R> either) {
            this.either = either;
        }

        public <L2, R2> LeftProjection<L2, R2> bimap(Function<? super L, ? extends L2> leftMapper, Function<? super R, ? extends R2> rightMapper) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isSingleValued() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public L get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        public LeftProjection<L, R> orElse(LeftProjection<? extends L, ? extends R> other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        public LeftProjection<L, R> orElse(Supplier<? extends LeftProjection<? extends L, ? extends R>> supplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public L getOrElse(L other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public L getOrElseGet(Function<? super R, ? extends L> other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void orElseRun(Consumer<? super R> action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public <X extends Throwable> L getOrElseThrow(Function<? super R, X> exceptionFunction) throws X {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Either<L, R> toEither() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Option<LeftProjection<L, R>> filter(Predicate<? super L> predicate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        public <U> LeftProjection<U, R> flatMap(Function<? super L, ? extends LeftProjection<? extends U, R>> mapper) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @Override
        public <U> LeftProjection<U, R> map(Function<? super L, ? extends U> mapper) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public LeftProjection<L, R> peek(Consumer<? super L> action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public <U> U transform(Function<? super LeftProjection<L, R>, ? extends U> f) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Iterator<L> iterator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object obj) {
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

    /**
     * A right projection of an Either.
     *
     * @param <L> The type of the Left value of an Either.
     * @param <R> The type of the Right value of an Either.
     * @since 1.0.0
     */
    final class RightProjection<L, R> implements Value<R> {

        private final Either<L, R> either;

        private RightProjection(Either<L, R> either) {
            this.either = either;
        }

        public <L2, R2> RightProjection<L2, R2> bimap(Function<? super L, ? extends L2> leftMapper, Function<? super R, ? extends R2> rightMapper) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isSingleValued() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public R get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        public RightProjection<L, R> orElse(RightProjection<? extends L, ? extends R> other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        public RightProjection<L, R> orElse(Supplier<? extends RightProjection<? extends L, ? extends R>> supplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public R getOrElse(R other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public R getOrElseGet(Function<? super L, ? extends R> other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void orElseRun(Consumer<? super L> action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public <X extends Throwable> R getOrElseThrow(Function<? super L, X> exceptionFunction) throws X {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Either<L, R> toEither() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Option<RightProjection<L, R>> filter(Predicate<? super R> predicate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        public <U> RightProjection<L, U> flatMap(Function<? super R, ? extends RightProjection<L, ? extends U>> mapper) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @Override
        public <U> RightProjection<L, U> map(Function<? super R, ? extends U> mapper) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public RightProjection<L, R> peek(Consumer<? super R> action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public <U> U transform(Function<? super RightProjection<L, R>, ? extends U> f) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Iterator<R> iterator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object obj) {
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

    /**
     * The {@code Left} version of an {@code Either}.
     *
     * @param <L> left component type
     * @param <R> right component type
     * @author Daniel Dietrich
     * @since 1.0.0
     */
    final class Left<L, R> implements Either<L, R>, Serializable {

        private static final long serialVersionUID = 1L;

        private final L value;

        /**
         * Constructs a {@code Left}.
         *
         * @param value a left value
         */
        private Left(L value) {
            this.value = value;
        }

        @Override
        public R get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public L getLeft() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isLeft() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isRight() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object obj) {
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

    /**
     * The {@code Right} version of an {@code Either}.
     *
     * @param <L> left component type
     * @param <R> right component type
     * @author Daniel Dietrich
     * @since 1.0.0
     */
    final class Right<L, R> implements Either<L, R>, Serializable {

        private static final long serialVersionUID = 1L;

        private final R value;

        /**
         * Constructs a {@code Right}.
         *
         * @param value a right value
         */
        private Right(R value) {
            this.value = value;
        }

        @Override
        public R get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public L getLeft() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isLeft() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isRight() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object obj) {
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
}
