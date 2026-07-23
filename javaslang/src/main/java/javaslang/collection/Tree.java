/*     / \____  _    _  ____   ______  / \ ____  __    _______
 *    /  /    \/ \  / \/    \ /  /\__\/  //    \/  \  //  /\__\   JΛVΛSLΛNG
 *  _/  /  /\  \  \/  /  /\  \\__\\  \  //  /\  \ /\\/ \ /__\ \   Copyright 2014-2017 Javaslang, http://javaslang.io
 * /___/\_/  \_/\____/\_/  \_/\__\/__/\__\_/  \_//  \__/\_____/   Licensed under the Apache License, Version 2.0
 */
package javaslang.collection;

import javaslang.Tuple;
import javaslang.Tuple2;
import javaslang.Tuple3;
import javaslang.collection.List.Nil;
import javaslang.collection.Tree.Empty;
import javaslang.collection.Tree.Node;
import javaslang.collection.TreeModule.*;
import javaslang.control.Option;
import java.io.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collector;
import static javaslang.collection.Tree.Order.PRE_ORDER;

/**
 * A general Tree interface.
 *
 * @param <T> component type of this Tree
 * @author Daniel Dietrich, Grzegorz Piwowarek
 * @since 1.1.0
 */
public interface Tree<T> extends Traversable<T>, Serializable {

    long serialVersionUID = 1L;

    static <T> Collector<T, ArrayList<T>, Tree<T>> collector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Empty<T> empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <T> Tree<T> narrow(Tree<? extends T> tree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Node<T> of(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("varargs")
    @SafeVarargs
    static <T> Node<T> of(T value, Node<T>... children) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Node<T> of(T value, Iterable<Node<T>> children) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("varargs")
    @SafeVarargs
    static <T> Tree<T> of(T... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <T> Tree<T> ofAll(Iterable<? extends T> iterable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Tree<T> tabulate(int n, Function<? super Integer, ? extends T> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Tree<T> fill(int n, Supplier<? extends T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the value of this tree.
     *
     * @return The value of this tree.
     * @throws java.lang.UnsupportedOperationException if this tree is empty
     */
    T getValue();

    /**
     * Returns the children of this tree.
     *
     * @return the tree's children
     */
    List<Node<T>> getChildren();

    /**
     * Checks if this Tree is a leaf. A tree is a leaf if it is a Node with no children.
     * Because the empty tree is no Node, it is not a leaf by definition.
     *
     * @return true if this tree is a leaf, false otherwise.
     */
    boolean isLeaf();

    default boolean isBranch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Iterator<T> iterator(Order order) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the number of nodes (including root and leafs).
     *
     * @return The size of the tree.
     */
    int size();

    default <U> U transform(Function<? super Tree<T>, ? extends U> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Seq<Node<T>> traverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Seq<Node<T>> traverse(Order order) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Seq<T> values() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Seq<T> values(Order order) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int branchCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int leafCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int nodeCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -- Methods inherited from Traversable
    @Override
    default Seq<T> distinct() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Seq<T> distinctBy(Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> Seq<T> distinctBy(Function<? super T, ? extends U> keyExtractor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Seq<T> drop(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Seq<T> dropRight(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Seq<T> dropUntil(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Seq<T> dropWhile(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Seq<T> filter(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> Tree<U> flatMap(Function<? super T, ? extends Iterable<? extends U>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> U foldRight(U zero, BiFunction<? super T, ? super U, ? extends U> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    default <C> Map<C, Seq<T>> groupBy(Function<? super T, ? extends C> classifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<Seq<T>> grouped(long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default boolean hasDefiniteSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default T head() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Seq<T> init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Option<Seq<T>> initOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default boolean isTraversableAgain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<T> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default int length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> Tree<U> map(Function<? super T, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    default Tuple2<Seq<T>, Seq<T>> partition(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Tree<T> peek(Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Tree<T> replace(T currentElement, T newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Tree<T> replaceAll(T currentElement, T newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Seq<T> retainAll(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Seq<T> scan(T zero, BiFunction<? super T, ? super T, ? extends T> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> Seq<U> scanLeft(U zero, BiFunction<? super U, ? super T, ? extends U> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> Seq<U> scanRight(U zero, BiFunction<? super T, ? super U, ? extends U> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<Seq<T>> sliding(long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Iterator<Seq<T>> sliding(long size, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    default Tuple2<Seq<T>, Seq<T>> span(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Spliterator<T> spliterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default String stringPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Seq<T> tail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Option<Seq<T>> tailOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Seq<T> take(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Seq<T> takeRight(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Seq<T> takeUntil(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Seq<T> takeWhile(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    default <T1, T2> Tuple2<Tree<T1>, Tree<T2>> unzip(Function<? super T, Tuple2<? extends T1, ? extends T2>> unzipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    default <T1, T2, T3> Tuple3<Tree<T1>, Tree<T2>, Tree<T3>> unzip3(Function<? super T, Tuple3<? extends T1, ? extends T2, ? extends T3>> unzipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> Tree<Tuple2<T, U>> zip(Iterable<? extends U> that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default <U> Tree<Tuple2<T, U>> zipAll(Iterable<? extends U> that, T thisElem, U thatElem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Tree<Tuple2<T, Long>> zipWithIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    boolean equals(Object o);

    @Override
    int hashCode();

    @Override
    String toString();

    /**
     * Creates a neat 2-dimensional drawing of a tree. Unicode characters are used to draw node junctions.
     *
     * @return A nice string representation of the tree.
     */
    String draw();

    /**
     * Represents a tree node.
     *
     * @param <T> value type
     */
    final class Node<T> implements Tree<T>, Serializable {

        private static final long serialVersionUID = 1L;

        private final T value;

        private final List<Node<T>> children;

        /**
         * Constructs a rose tree branch.
         *
         * @param value    A value.
         * @param children A non-empty list of children.
         * @throws NullPointerException     if children is null
         * @throws IllegalArgumentException if children is empty
         */
        public Node(T value, List<Node<T>> children) {
            Objects.requireNonNull(children, "children is null");
            this.value = value;
            this.children = children;
        }

        @Override
        public List<Node<T>> getChildren() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T getValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isLeaf() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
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
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String draw() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void drawAux(String indent, StringBuilder builder) {
            builder.append(value);
            for (List<Node<T>> it = children; !it.isEmpty(); it = it.tail()) {
                final boolean isLast = it.tail().isEmpty();
                builder.append('\n').append(indent).append(isLast ? "└──" : "├──");
                it.head().drawAux(indent + (isLast ? "   " : "│  "), builder);
            }
        }

        private static String toLispString(Tree<?> tree) {
            final String value = String.valueOf(tree.getValue());
            if (tree.isLeaf()) {
                return value;
            } else {
                return String.format("(%s %s)", value, tree.getChildren().map(Node::toLispString).mkString(" "));
            }
        }

        // -- Serializable implementation
        /**
         * {@code writeReplace} method for the serialization proxy pattern.
         * <p>
         * The presence of this method causes the serialization system to emit a SerializationProxy instance instead of
         * an instance of the enclosing class.
         *
         * @return A SerialiationProxy for this enclosing class.
         */
        private Object writeReplace() {
            return new SerializationProxy<>(this);
        }

        /**
         * {@code readObject} method for the serialization proxy pattern.
         * <p>
         * Guarantees that the serialization system will never generate a serialized instance of the enclosing class.
         *
         * @param stream An object serialization stream.
         * @throws java.io.InvalidObjectException This method will throw with the message "Proxy required".
         */
        private void readObject(ObjectInputStream stream) throws InvalidObjectException {
            throw new InvalidObjectException("Proxy required");
        }

        /**
         * A serialization proxy which, in this context, is used to deserialize immutable nodes with final
         * instance fields.
         *
         * @param <T> The component type of the underlying tree.
         */
        // DEV NOTE: The serialization proxy pattern is not compatible with non-final, i.e. extendable,
        // classes. Also, it may not be compatible with circular object graphs.
        private static final class SerializationProxy<T> implements Serializable {

            private static final long serialVersionUID = 1L;

            // the instance to be serialized/deserialized
            private transient Node<T> node;

            /**
             * Constructor for the case of serialization, called by {@link Node#writeReplace()}.
             * <p/>
             * The constructor of a SerializationProxy takes an argument that concisely represents the logical state of
             * an instance of the enclosing class.
             *
             * @param node a Branch
             */
            SerializationProxy(Node<T> node) {
                this.node = node;
            }

            /**
             * Write an object to a serialization stream.
             *
             * @param s An object serialization stream.
             * @throws java.io.IOException If an error occurs writing to the stream.
             */
            private void writeObject(ObjectOutputStream s) throws IOException {
                s.defaultWriteObject();
                s.writeObject(node.value);
                s.writeObject(node.children);
            }

            /**
             * Read an object from a deserialization stream.
             *
             * @param s An object deserialization stream.
             * @throws ClassNotFoundException If the object's class read from the stream cannot be found.
             * @throws IOException            If an error occurs reading from the stream.
             */
            @SuppressWarnings("unchecked")
            private void readObject(ObjectInputStream s) throws ClassNotFoundException, IOException {
                s.defaultReadObject();
                final T value = (T) s.readObject();
                final List<Node<T>> children = (List<Node<T>>) s.readObject();
                node = new Node<>(value, children);
            }

            /**
             * {@code readResolve} method for the serialization proxy pattern.
             * <p>
             * Returns a logically equivalent instance of the enclosing class. The presence of this method causes the
             * serialization system to translate the serialization proxy back into an instance of the enclosing class
             * upon deserialization.
             *
             * @return A deserialized instance of the enclosing class.
             */
            private Object readResolve() {
                return node;
            }
        }
    }

    /**
     * The empty tree. Use Tree.empty() to create an instance.
     *
     * @param <T> type of the tree's values
     */
    final class Empty<T> implements Tree<T>, Serializable {

        private static final long serialVersionUID = 1L;

        private static final Empty<?> INSTANCE = new Empty<>();

        // hidden
        private Empty() {
        }

        @SuppressWarnings("unchecked")
        public static <T> Empty<T> instance() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<Node<T>> getChildren() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T getValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isLeaf() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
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
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String draw() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        // -- Serializable implementation
        /**
         * Instance control for object serialization.
         *
         * @return The singleton instance of Nil.
         * @see java.io.Serializable
         */
        private Object readResolve() {
            return INSTANCE;
        }
    }

    /**
     * Tree traversal order.
     * <p>
     * Example tree:
     * <pre>
     * <code>
     *         1
     *        / \
     *       /   \
     *      /     \
     *     2       3
     *    / \     /
     *   4   5   6
     *  /       / \
     * 7       8   9
     * </code>
     * </pre>
     *
     * See also
     * <ul>
     * <li><a href="http://en.wikipedia.org/wiki/Tree_traversal">Tree traversal</a> (wikipedia)</li>
     * <li>See <a href="http://rosettacode.org/wiki/Tree_traversal">Tree traversal</a> (rosetta code)</li>
     * </ul>
     */
    // see http://programmers.stackexchange.com/questions/138766/in-order-traversal-of-m-way-trees
    enum Order {

        /**
         * 1 2 4 7 5 3 6 8 9 (= depth-first)
         */
        PRE_ORDER,
        /**
         * 7 4 2 5 1 8 6 9 3
         */
        IN_ORDER,
        /**
         * 7 4 5 2 8 9 6 3 1
         */
        POST_ORDER,
        /**
         * 1 2 3 4 5 6 7 8 9 (= breadth-first)
         */
        LEVEL_ORDER
    }
}

/**
 * Because the empty tree {@code Empty} cannot be a child of an existing tree, method implementations distinguish between the
 * empty and non-empty case. Because the structure of trees is recursive, often we have commands in the form of module
 * classes with one static method.
 */
interface TreeModule {

    final class FlatMap {

        @SuppressWarnings("unchecked")
        static <T, U> Tree<U> apply(Node<T> node, Function<? super T, ? extends Iterable<? extends U>> mapper) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    final class Map {

        static <T, U> Node<U> apply(Node<T> node, Function<? super T, ? extends U> mapper) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    final class Replace {

        // Idea:
        // Traverse (depth-first) until a match is found, then stop and rebuild relevant parts of the tree.
        // If not found, return the same tree instance.
        static <T> Node<T> apply(Node<T> node, T currentElement, T newElement) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    final class Traversal {

        static <T> Stream<Node<T>> preOrder(Node<T> node) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static <T> Stream<Node<T>> inOrder(Node<T> node) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static <T> Stream<Node<T>> postOrder(Node<T> node) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static <T> Stream<Node<T>> levelOrder(Node<T> node) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    final class Unzip {

        static <T, T1, T2> Tuple2<Node<T1>, Node<T2>> apply(Node<T> node, Function<? super T, Tuple2<? extends T1, ? extends T2>> unzipper) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static <T, T1, T2, T3> Tuple3<Node<T1>, Node<T2>, Node<T3>> apply3(Node<T> node, Function<? super T, Tuple3<? extends T1, ? extends T2, ? extends T3>> unzipper) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    final class Zip {

        @SuppressWarnings("unchecked")
        static <T, U> Tree<Tuple2<T, U>> apply(Node<T> node, java.util.Iterator<? extends U> that) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    final class ZipAll {

        @SuppressWarnings("unchecked")
        static <T, U> Tree<Tuple2<T, U>> apply(Node<T> node, java.util.Iterator<? extends U> that, U thatElem) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
