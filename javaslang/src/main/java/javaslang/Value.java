/*     / \____  _    _  ____   ______  / \ ____  __    _______
 *    /  /    \/ \  / \/    \ /  /\__\/  //    \/  \  //  /\__\   JΛVΛSLΛNG
 *  _/  /  /\  \  \/  /  /\  \\__\\  \  //  /\  \ /\\/ \ /__\ \   Copyright 2014-2017 Javaslang, http://javaslang.io
 * /___/\_/  \_/\____/\_/  \_/\__\/__/\__\_/  \_//  \__/\_____/   Licensed under the Apache License, Version 2.0
 */
package javaslang;

import javaslang.collection.*;
import javaslang.control.Either;
import javaslang.control.Option;
import javaslang.control.Try;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Optional;
import java.util.function.*;
import java.util.stream.StreamSupport;

/**
 * Functional programming is all about values and transformation of values using functions. The {@code Value}
 * type reflects the values in a functional setting. It can be seen as the result of a partial function application.
 * Hence the result may be undefined. If a value is undefined, we say it is empty.
 * <p>
 * How the empty state is interpreted depends on the context, i.e. it may be <em>undefined</em>, <em>failed</em>,
 * <em>no elements</em>, etc.
 * <p>
 *
 * Basic operations:
 *
 * <ul>
 * <li>{@link #get()}</li>
 * <li>{@link #getOption()}</li>
 * <li>{@link #getOrElse(Object)}</li>
 * <li>{@link #getOrElse(Supplier)}</li>
 * <li>{@link #getOrElseThrow(Supplier)}</li>
 * <li>{@link #isEmpty()}</li>
 * <li>{@link #isSingleValued()}</li>
 * <li>{@link #map(Function)}</li>
 * <li>{@link #stringPrefix()}</li>
 * </ul>
 *
 * Equality checks:
 *
 * <ul>
 * <li>{@link #corresponds(Iterable, BiPredicate)}</li>
 * <li>{@link #eq(Object)}</li>
 * </ul>
 *
 * Iterable extensions:
 *
 * <ul>
 * <li>{@link #contains(Object)}</li>
 * <li>{@link #exists(Predicate)}</li>
 * <li>{@link #forAll(Predicate)}</li>
 * <li>{@link #forEach(Consumer)}</li>
 * <li>{@link #iterator()}</li>
 * </ul>
 *
 * Side-effects:
 *
 * <ul>
 * <li>{@link #out(PrintStream)}</li>
 * <li>{@link #out(PrintWriter)}</li>
 * <li>{@link #peek(Consumer)}</li>
 * <li>{@link #stderr()}</li>
 * <li>{@link #stdout()}</li>
 * </ul>
 *
 * Type conversion:
 *
 * <ul>
 * <li>{@link #toArray()}</li>
 * <li>{@link #toCharSeq()}</li>
 * <li>{@link #toJavaArray()}</li>
 * <li>{@link #toJavaArray(Class)}</li>
 * <li>{@link #toJavaCollection(Supplier)}</li>
 * <li>{@link #toJavaList()}</li>
 * <li>{@link #toJavaList(Supplier)}</li>
 * <li>{@link #toJavaMap(Function)}</li>
 * <li>{@link #toJavaMap(Supplier, Function)}</li>
 * <li>{@link #toJavaOptional()}</li>
 * <li>{@link #toJavaSet()}</li>
 * <li>{@link #toJavaSet(Supplier)}</li>
 * <li>{@link #toJavaStream()}</li>
 * <li>{@link #toLeft(Object)}</li>
 * <li>{@link #toLeft(Supplier)}</li>
 * <li>{@link #toList()}</li>
 * <li>{@link #toMap(Function)}</li>
 * <li>{@link #toOption()}</li>
 * <li>{@link #toQueue()}</li>
 * <li>{@link #toRight(Object)}</li>
 * <li>{@link #toRight(Supplier)}</li>
 * <li>{@link #toSet()}</li>
 * <li>{@link #toStack()}</li>
 * <li>{@link #toStream()}</li>
 * <li>{@link #toString()}</li>
 * <li>{@link #toTree()}</li>
 * <li>{@link #toTry()}</li>
 * <li>{@link #toTry(Supplier)}</li>
 * <li>{@link #toVector()}</li>
 * </ul>
 *
 * <strong>Please note:</strong> flatMap signatures are manifold and have to be declared by subclasses of Value.
 *
 * @param <T> The type of the wrapped value.
 * @author Daniel Dietrich
 * @since 2.0.0
 */
public interface Value<T> extends Iterable<T> {

    @SuppressWarnings("unchecked")
    static <T> Value<T> narrow(Value<? extends T> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean contains(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <U> boolean corresponds(Iterable<U> that, BiPredicate<? super T, ? super U> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean eq(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean exists(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean forAll(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void forEach(Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the underlying value or throws if no value is present.
     *
     * @return the underlying value
     * @throws java.util.NoSuchElementException if no value is defined
     */
    T get();

    default Option<T> getOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T getOrElse(T other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T getOrElse(Supplier<? extends T> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <X extends Throwable> T getOrElseThrow(Supplier<X> supplier) throws X {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T getOrElseTry(Try.CheckedSupplier<? extends T> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks, this {@code Value} is empty, i.e. if the underlying value is absent.
     *
     * @return false, if no underlying value is present, true otherwise.
     */
    boolean isEmpty();

    /**
     * States whether this is a single-valued type.
     *
     * @return {@code true} if this is single-valued, {@code false} otherwise.
     */
    boolean isSingleValued();

    /**
     * Maps the underlying value to a different component type.
     *
     * @param mapper A mapper
     * @param <U>    The new component type
     * @return A new value
     */
    <U> Value<U> map(Function<? super T, ? extends U> mapper);

    /**
     * Performs the given {@code action} on the first element if this is an <em>eager</em> implementation.
     * Performs the given {@code action} on all elements (the first immediately, successive deferred),
     * if this is a <em>lazy</em> implementation.
     *
     * @param action The action that will be performed on the element(s).
     * @return this instance
     */
    Value<T> peek(Consumer<? super T> action);

    /**
     * Returns the name of this Value type, which is used by toString().
     *
     * @return This type name.
     */
    String stringPrefix();

    // -- output
    default void out(PrintStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void out(PrintWriter writer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void stderr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void stdout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -- Adjusted return types of Iterable
    /**
     * Returns a rich {@code javaslang.collection.Iterator}.
     *
     * @return A new Iterator
     */
    @Override
    Iterator<T> iterator();

    // -- conversion methods
    default Array<T> toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CharSeq toCharSeq() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <C extends java.util.Collection<T>> C toJavaCollection(Supplier<C> factory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Object[] toJavaArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default T[] toJavaArray(Class<T> componentType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default java.util.List<T> toJavaList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <LIST extends java.util.List<T>> LIST toJavaList(Supplier<LIST> factory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <K, V> java.util.Map<K, V> toJavaMap(Function<? super T, ? extends Tuple2<? extends K, ? extends V>> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <K, V, MAP extends java.util.Map<K, V>> MAP toJavaMap(Supplier<MAP> factory, Function<? super T, ? extends Tuple2<? extends K, ? extends V>> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<T> toJavaOptional() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default java.util.Set<T> toJavaSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <SET extends java.util.Set<T>> SET toJavaSet(Supplier<SET> factory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default java.util.stream.Stream<T> toJavaStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <R> Either<T, R> toLeft(Supplier<? extends R> right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <R> Either<T, R> toLeft(R right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<T> toList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <K, V> Map<K, V> toMap(Function<? super T, ? extends Tuple2<? extends K, ? extends V>> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Option<T> toOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Queue<T> toQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <L> Either<L, T> toRight(Supplier<? extends L> left) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <L> Either<L, T> toRight(L left) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Set<T> toSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Stack<T> toStack() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Stream<T> toStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Try<T> toTry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Try<T> toTry(Supplier<? extends Throwable> ifEmpty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Tree<T> toTree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Vector<T> toVector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -- Object
    /**
     * Clarifies that values have a proper equals() method implemented.
     * <p>
     * See <a href="https://docs.oracle.com/javase/8/docs/api/java/lang/Object.html#equals-java.lang.Object-">Object.equals(Object)</a>.
     *
     * @param o An object
     * @return true, if this equals o, false otherwise
     */
    @Override
    boolean equals(Object o);

    /**
     * Clarifies that values have a proper hashCode() method implemented.
     * <p>
     * See <a href="https://docs.oracle.com/javase/8/docs/api/java/lang/Object.html#hashCode--">Object.hashCode()</a>.
     *
     * @return The hashcode of this object
     */
    @Override
    int hashCode();

    /**
     * Clarifies that values have a proper toString() method implemented.
     * <p>
     * See <a href="https://docs.oracle.com/javase/8/docs/api/java/lang/Object.html#toString--">Object.toString()</a>.
     *
     * @return A String representation of this object
     */
    @Override
    String toString();
}

interface ValueModule {

    static <T extends Traversable<V>, V> T toTraversable(Value<V> value, T empty, Function<V, T> ofElement, Function<Iterable<V>, T> ofAll) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T extends java.util.Collection<V>, V> T toJavaCollection(Value<V> value, T empty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
