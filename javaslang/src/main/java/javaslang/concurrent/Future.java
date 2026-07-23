/*     / \____  _    _  ____   ______  / \ ____  __    _______
 *    /  /    \/ \  / \/    \ /  /\__\/  //    \/  \  //  /\__\   JΛVΛSLΛNG
 *  _/  /  /\  \  \/  /  /\  \\__\\  \  //  /\  \ /\\/ \ /__\ \   Copyright 2014-2017 Javaslang, http://javaslang.io
 * /___/\_/  \_/\____/\_/  \_/\__\/__/\__\_/  \_//  \__/\_____/   Licensed under the Apache License, Version 2.0
 */
package javaslang.concurrent;

import javaslang.API;
import javaslang.Tuple;
import javaslang.Tuple2;
import javaslang.Value;
import javaslang.collection.Iterator;
import javaslang.collection.List;
import javaslang.collection.Seq;
import javaslang.collection.Stream;
import javaslang.control.Option;
import javaslang.control.Try;
import javaslang.control.Try.CheckedFunction;
import javaslang.control.Try.CheckedPredicate;
import javaslang.control.Try.CheckedRunnable;
import javaslang.control.Try.CheckedSupplier;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.*;

/**
 * A Future is a computation result that becomes available at some point. All operations provided are non-blocking.
 * <p>
 * The underlying {@code ExecutorService} is used to execute asynchronous handlers, e.g. via
 * {@code onComplete(...)}.
 * <p>
 * A Future has two states: pending and completed.
 * <ul>
 * <li>Pending: The computation is ongoing. Only a pending future may be completed or cancelled.</li>
 * <li>Completed: The computation finished successfully with a result, failed with an exception or was cancelled.</li>
 * </ul>
 * Callbacks may be registered on a Future at each point of time. These actions are performed as soon as the Future
 * is completed. An action which is registered on a completed Future is immediately performed. The action may run on
 * a separate Thread, depending on the underlying ExecutorService. Actions which are registered on a cancelled
 * Future are performed with the failed result.
 *
 * @param <T> Type of the computation result.
 * @author Daniel Dietrich
 * @since 2.0.0
 */
public interface Future<T> extends Value<T> {

    /**
     * The default executor service is {@link Executors#newCachedThreadPool()}.
     * Please note that it may prevent the VM from shutdown.}
     */
    ExecutorService DEFAULT_EXECUTOR_SERVICE = Executors.newCachedThreadPool();

    static <T> Future<T> failed(Throwable exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Future<T> failed(ExecutorService executorService, Throwable exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Future<Option<T>> find(Iterable<? extends Future<? extends T>> futures, Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Future<Option<T>> find(ExecutorService executorService, Iterable<? extends Future<? extends T>> futures, Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Future<T> firstCompletedOf(Iterable<? extends Future<? extends T>> futures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Future<T> firstCompletedOf(ExecutorService executorService, Iterable<? extends Future<? extends T>> futures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T, U> Future<U> fold(Iterable<? extends Future<? extends T>> futures, U zero, BiFunction<? super U, ? super T, ? extends U> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T, U> Future<U> fold(ExecutorService executorService, Iterable<? extends Future<? extends T>> futures, U zero, BiFunction<? super U, ? super T, ? extends U> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Future<T> fromJavaFuture(java.util.concurrent.Future<T> future) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Future<T> fromJavaFuture(ExecutorService executorService, java.util.concurrent.Future<T> future) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Future<T> fromTry(Try<? extends T> result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Future<T> fromTry(ExecutorService executorService, Try<? extends T> result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <T> Future<T> narrow(Future<? extends T> future) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Future<T> of(CheckedSupplier<? extends T> computation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Future<T> of(ExecutorService executorService, CheckedSupplier<? extends T> computation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Future<T> reduce(Iterable<? extends Future<? extends T>> futures, BiFunction<? super T, ? super T, ? extends T> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Future<T> reduce(ExecutorService executorService, Iterable<? extends Future<? extends T>> futures, BiFunction<? super T, ? super T, ? extends T> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Future<Void> run(CheckedRunnable unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Future<Void> run(ExecutorService executorService, CheckedRunnable unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Future<Seq<T>> sequence(Iterable<? extends Future<? extends T>> futures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Future<Seq<T>> sequence(ExecutorService executorService, Iterable<? extends Future<? extends T>> futures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Future<T> successful(T result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Future<T> successful(ExecutorService executorService, T result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T, U> Future<Seq<U>> traverse(Iterable<? extends T> values, Function<? super T, ? extends Future<? extends U>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T, U> Future<Seq<U>> traverse(ExecutorService executorService, Iterable<? extends T> values, Function<? super T, ? extends Future<? extends U>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -- non-static Future API
    default Future<T> andThen(Consumer<? super Try<T>> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Blocks the current Thread until this Future completed or returns immediately if this Future is already completed.
     */
    void await();

    default boolean cancel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Cancels the Future. A pending Future may be interrupted, depending on the underlying ExecutionService.
     * <p>
     * If the Future was successfully cancelled, the result is a {@code Failure(CancellationException)}.
     *
     * @param mayInterruptIfRunning {@code true} if a running thread should be interrupted, otherwise a running thread
     *                              is allowed to complete its computation.
     * @return {@code false}, if this {@code Future} is already completed or could not be cancelled, otherwise {@code true}.
     * @see java.util.concurrent.Future#cancel(boolean)
     */
    boolean cancel(boolean mayInterruptIfRunning);

    /**
     * Returns the {@link ExecutorService} used by this {@code Future}.
     *
     * @return The underlying {@code ExecutorService}.
     */
    ExecutorService executorService();

    default Future<Throwable> failed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Future<T> fallbackTo(Future<? extends T> that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Future<T> filter(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Future<T> filterTry(CheckedPredicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Option<Throwable> getCause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the value of the Future.
     *
     * @return {@code None}, if the Future is not yet completed or was cancelled, otherwise {@code Some(Try)}.
     */
    Option<Try<T>> getValue();

    /**
     * Checks if this Future is completed, i.e. has a value.
     *
     * @return true, if the computation successfully finished, failed or was cancelled, false otherwise.
     */
    boolean isCompleted();

    default boolean isSuccess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isFailure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Performs the action once the Future is complete.
     *
     * @param action An action to be performed when this future is complete.
     * @return this Future
     * @throws NullPointerException if {@code action} is null.
     */
    Future<T> onComplete(Consumer<? super Try<T>> action);

    default Future<T> onFailure(Consumer<? super Throwable> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Future<T> onSuccess(Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Future<T> recover(Function<? super Throwable, ? extends T> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Future<T> recoverWith(Function<? super Throwable, ? extends Future<? extends T>> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <U> U transform(Function<? super Future<T>, ? extends U> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default <U> Future<Tuple2<T, U>> zip(Future<? extends U> that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -- Value & Monad implementation
    default <U> Future<U> flatMap(Function<? super T, ? extends Future<? extends U>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <U> Future<U> flatMapTry(CheckedFunction<? super T, ? extends Future<? extends U>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void forEach(Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the value of the future. Waits for the result if necessary.
     *
     * @return The value of this future.
     * @throws NoSuchElementException if the computation unexpectedly failed or was interrupted.
     */
    // DEV-NOTE: A NoSuchElementException is thrown instead of the exception of the underlying Failure in order to
    //           be conform to Value#get
    @Override
    default T get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default boolean isSingleValued() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> Future<U> map(Function<? super T, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <U> Future<U> mapTry(CheckedFunction<? super T, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Future<T> orElse(Future<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Future<T> orElse(Supplier<? extends Future<? extends T>> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Future<T> peek(Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default String stringPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
