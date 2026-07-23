/*     / \____  _    _  ____   ______  / \ ____  __    _______
 *    /  /    \/ \  / \/    \ /  /\__\/  //    \/  \  //  /\__\   JΛVΛSLΛNG
 *  _/  /  /\  \  \/  /  /\  \\__\\  \  //  /\  \ /\\/ \ /__\ \   Copyright 2014-2017 Javaslang, http://javaslang.io
 * /___/\_/  \_/\____/\_/  \_/\__\/__/\__\_/  \_//  \__/\_____/   Licensed under the Apache License, Version 2.0
 */
package javaslang.concurrent;

import javaslang.control.Try;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import static javaslang.concurrent.Future.DEFAULT_EXECUTOR_SERVICE;

/**
 * A Promise is a write-once wrapper around a read-only Future which can complete the underlying Future with a value
 * or an exception.
 * <p>
 * The underlying {@code ExecutorService} is used to execute asynchronous handlers, e.g. via
 * {@code promise.future().onComplete(...)}.
 *
 * <h3>Creation</h3>
 * <p>
 * Promise offers static factory methods to create new promises which hasn't been fulfilled yet:
 * <ul>
 * <li>create new promises: {@link Promise#make()}</li>
 * </ul>
 * And we may create new promises that are already finished:
 * <ul>
 * <li>{@link #failed(Throwable)}</li>
 * <li>{@link #fromTry(Try)}</li>
 * <li>{@link #successful(Object)}</li>
 * </ul>
 * All the static factory methods mentioned above have additional versions which take an {@link ExecutorService} as
 * argument. This gives us more control over thread creation and thread pool sizes.
 *
 * <h3>One-shot API</h3>
 * <p>
 * The main purpose of a {@code Promise} is to complete its underlying {@code Future}. When only a single {@code Thread}
 * will eventually complete the {@code Promise}, we use one of these methods. Calls will throw if the {@code Promise} is already
 * completed.
 * <ul>
 * <li>{@link #complete(Try)}</li>
 * <li>{@link #completeWith(Future)}</li>
 * <li>{@link #failure(Throwable)}</li>
 * <li>{@link #success(Object)}</li>
 * </ul>
 *
 * <h3>API for competing threads</h3>
 * <p>
 * When multiple {@code Thread}s may complete our {@code Promise}, we typically use one of these methods. Calls will
 * gracefully return {@code false} if the {@code Promise} is already completed.
 * <ul>
 * <li>{@link #tryComplete(Try)}</li>
 * <li>{@link #tryCompleteWith(Future)}</li>
 * <li>{@link #tryFailure(Throwable)}</li>
 * <li>{@link #trySuccess(Object)}</li>
 * </ul>
 *
 * @param <T> The result type of the underlying {@code Future}.
 * @author Daniel Dietrich
 * @since 2.0.0
 */
public interface Promise<T> {

    static <T> Promise<T> failed(Throwable exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Promise<T> failed(ExecutorService executorService, Throwable exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Promise<T> fromTry(Try<? extends T> result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Promise<T> fromTry(ExecutorService executorService, Try<? extends T> result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Promise<T> make() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Promise<T> make(ExecutorService executorService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <T> Promise<T> narrow(Promise<? extends T> promise) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Promise<T> successful(T result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Promise<T> successful(ExecutorService executorService, T result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link ExecutorService} used by this {@code Future}.
     *
     * @return The underlying {@code ExecutorService}.
     */
    ExecutorService executorService();

    /**
     * Returns the underlying {@link Future} of this {@code Promise}.
     *
     * @return The {@code Future}.
     */
    Future<T> future();

    default boolean isCompleted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Promise<T> complete(Try<? extends T> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Attempts to completes this {@code Promise} with the given {@code value}.
     *
     * @param value Either a {@link Try.Success} containing the result or a {@link Try.Failure} containing an exception.
     * @return {@code false} if this {@code Promise} has already been completed, {@code true} otherwise.
     * @throws IllegalStateException if this {@code Promise} has already been completed.
     */
    boolean tryComplete(Try<? extends T> value);

    default Promise<T> completeWith(Future<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Promise<T> tryCompleteWith(Future<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Promise<T> success(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean trySuccess(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Promise<T> failure(Throwable exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean tryFailure(Throwable exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

/**
 * Internal {@code Promise} implementation.
 *
 * @param <T> result type
 * @author Daniel Dietrich
 * @since 2.0.0
 */
final class PromiseImpl<T> implements Promise<T> {

    final FutureImpl<T> future;

    PromiseImpl(FutureImpl<T> future) {
        this.future = future;
    }

    @Override
    public ExecutorService executorService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Future<T> future() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean tryComplete(Try<? extends T> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // The underlying FutureImpl is MUTABLE and therefore we CANNOT CHANGE DEFAULT equals() and hashCode() behavior.
    // See http://stackoverflow.com/questions/4718009/mutable-objects-and-hashcode
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
