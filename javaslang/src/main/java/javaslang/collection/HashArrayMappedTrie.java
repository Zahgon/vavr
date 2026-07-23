/*     / \____  _    _  ____   ______  / \ ____  __    _______
 *    /  /    \/ \  / \/    \ /  /\__\/  //    \/  \  //  /\__\   JΛVΛSLΛNG
 *  _/  /  /\  \  \/  /  /\  \\__\\  \  //  /\  \ /\\/ \ /__\ \   Copyright 2014-2017 Javaslang, http://javaslang.io
 * /___/\_/  \_/\____/\_/  \_/\__\/__/\__\_/  \_//  \__/\_____/   Licensed under the Apache License, Version 2.0
 */
package javaslang.collection;

import javaslang.Tuple;
import javaslang.Tuple2;
import javaslang.collection.HashArrayMappedTrieModule.EmptyNode;
import javaslang.control.Option;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;
import static javaslang.collection.HashArrayMappedTrieModule.Action.PUT;
import static javaslang.collection.HashArrayMappedTrieModule.Action.REMOVE;

/**
 * An immutable <a href="https://en.wikipedia.org/wiki/Hash_array_mapped_trie">Hash array mapped trie (HAMT)</a>.
 *
 * @author Ruslan Sennov
 * @since 2.0.0
 */
interface HashArrayMappedTrie<K, V> extends Iterable<Tuple2<K, V>> {

    static <K, V> HashArrayMappedTrie<K, V> empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isEmpty();

    int size();

    Option<V> get(K key);

    boolean containsKey(K key);

    HashArrayMappedTrie<K, V> put(K key, V value);

    HashArrayMappedTrie<K, V> remove(K key);

    @Override
    Iterator<Tuple2<K, V>> iterator();

    Iterator<K> keysIterator();
}

interface HashArrayMappedTrieModule {

    enum Action {

        PUT, REMOVE
    }

    class LeafNodeIterator<K, V> extends AbstractIterator<LeafNode<K, V>> {

        // buckets levels + leaf level = (Integer.SIZE / AbstractNode.SIZE + 1) + 1
        private final static int MAX_LEVELS = Integer.SIZE / AbstractNode.SIZE + 2;

        private final int total;

        private final Object[] nodes = new Object[MAX_LEVELS];

        private final int[] indexes = new int[MAX_LEVELS];

        private int level;

        private int ptr = 0;

        LeafNodeIterator(AbstractNode<K, V> root) {
            total = root.size();
            level = downstairs(nodes, indexes, root, 0);
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @Override
        protected LeafNode<K, V> getNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        private Object findNextLeaf() {
            AbstractNode<K, V> node = null;
            while (level > 0) {
                level--;
                indexes[level]++;
                node = getChild((AbstractNode<K, V>) nodes[level], indexes[level]);
                if (node != null) {
                    break;
                }
            }
            level = downstairs(nodes, indexes, node, level + 1);
            return nodes[level];
        }

        private static <K, V> int downstairs(Object[] nodes, int[] indexes, AbstractNode<K, V> root, int level) {
            while (true) {
                nodes[level] = root;
                indexes[level] = 0;
                root = getChild(root, 0);
                if (root == null) {
                    break;
                } else {
                    level++;
                }
            }
            return level;
        }

        @SuppressWarnings("unchecked")
        private static <K, V> AbstractNode<K, V> getChild(AbstractNode<K, V> node, int index) {
            if (node instanceof IndexedNode) {
                Object[] subNodes = ((IndexedNode<K, V>) node).subNodes;
                return index < subNodes.length ? (AbstractNode<K, V>) subNodes[index] : null;
            } else if (node instanceof ArrayNode) {
                ArrayNode<K, V> arrayNode = (ArrayNode<K, V>) node;
                return index < AbstractNode.BUCKET_SIZE ? (AbstractNode<K, V>) arrayNode.subNodes[index] : null;
            }
            return null;
        }
    }

    /**
     * An abstract base class for nodes of a HAMT.
     *
     * @param <K> Key type
     * @param <V> Value type
     */
    abstract class AbstractNode<K, V> implements HashArrayMappedTrie<K, V> {

        static final int SIZE = 5;

        static final int BUCKET_SIZE = 1 << SIZE;

        static final int MAX_INDEX_NODE = BUCKET_SIZE / 2;

        static final int MIN_ARRAY_NODE = BUCKET_SIZE / 4;

        private static final int M1 = 0x55555555;

        private static final int M2 = 0x33333333;

        private static final int M4 = 0x0f0f0f0f;

        static int bitCount(int x) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static int hashFragment(int shift, int hash) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static int toBitmap(int hash) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static int fromBitmap(int bitmap, int bit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static Object[] update(Object[] arr, int index, Object newElement) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static Object[] remove(Object[] arr, int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static Object[] insert(Object[] arr, int index, Object newElem) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract Option<V> lookup(int shift, int keyHashCode, K key);

        abstract AbstractNode<K, V> modify(int shift, int keyHashCode, K key, V value, Action action);

        Iterator<LeafNode<K, V>> nodes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Iterator<Tuple2<K, V>> iterator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Iterator<K> keysIterator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Option<V> get(K key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean containsKey(K key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public HashArrayMappedTrie<K, V> put(K key, V value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public HashArrayMappedTrie<K, V> remove(K key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @Override
        public final boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public abstract int hashCode();

        @Override
        public final String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * The empty node.
     *
     * @param <K> Key type
     * @param <V> Value type
     */
    final class EmptyNode<K, V> extends AbstractNode<K, V> implements Serializable {

        private static final long serialVersionUID = 1L;

        private static final EmptyNode<?, ?> INSTANCE = new EmptyNode<>();

        private EmptyNode() {
        }

        @SuppressWarnings("unchecked")
        static <K, V> EmptyNode<K, V> instance() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        Option<V> lookup(int shift, int keyHashCode, K key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        AbstractNode<K, V> modify(int shift, int keyHashCode, K key, V value, Action action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Iterator<LeafNode<K, V>> nodes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Instance control for object serialization.
         *
         * @return The singleton instance of EmptyNode.
         * @see java.io.Serializable
         */
        private Object readResolve() {
            return INSTANCE;
        }
    }

    /**
     * Representation of a HAMT leaf.
     *
     * @param <K> Key type
     * @param <V> Value type
     */
    abstract class LeafNode<K, V> extends AbstractNode<K, V> {

        abstract K key();

        abstract V value();

        abstract int hash();

        static <K, V> AbstractNode<K, V> mergeLeaves(int shift, LeafNode<K, V> leaf1, LeafSingleton<K, V> leaf2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Representation of a HAMT leaf node with single element.
     *
     * @param <K> Key type
     * @param <V> Value type
     */
    final class LeafSingleton<K, V> extends LeafNode<K, V> implements Serializable {

        private static final long serialVersionUID = 1L;

        private final int hash;

        private final K key;

        private final V value;

        LeafSingleton(int hash, K key, V value) {
            this.hash = hash;
            this.key = key;
            this.value = value;
        }

        @Override
        Option<V> lookup(int shift, int keyHashCode, K key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        AbstractNode<K, V> modify(int shift, int keyHashCode, K key, V value, Action action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Iterator<LeafNode<K, V>> nodes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        int hash() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        K key() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        V value() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Representation of a HAMT leaf node with more than one element.
     *
     * @param <K> Key type
     * @param <V> Value type
     */
    final class LeafList<K, V> extends LeafNode<K, V> implements Serializable {

        private static final long serialVersionUID = 1L;

        private final int hash;

        private final K key;

        private final V value;

        private final int size;

        private final LeafNode<K, V> tail;

        LeafList(int hash, K key, V value, LeafNode<K, V> tail) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.size = 1 + tail.size();
            this.tail = tail;
        }

        @Override
        Option<V> lookup(int shift, int keyHashCode, K key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        AbstractNode<K, V> modify(int shift, int keyHashCode, K key, V value, Action action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static <K, V> AbstractNode<K, V> mergeNodes(LeafNode<K, V> leaf1, LeafNode<K, V> leaf2) {
            if (leaf2 == null) {
                return leaf1;
            }
            if (leaf1 instanceof LeafSingleton) {
                return new LeafList<>(leaf1.hash(), leaf1.key(), leaf1.value(), leaf2);
            }
            if (leaf2 instanceof LeafSingleton) {
                return new LeafList<>(leaf2.hash(), leaf2.key(), leaf2.value(), leaf1);
            }
            LeafNode<K, V> result = leaf1;
            LeafNode<K, V> tail = leaf2;
            while (tail instanceof LeafList) {
                final LeafList<K, V> list = (LeafList<K, V>) tail;
                result = new LeafList<>(list.hash, list.key, list.value, result);
                tail = list.tail;
            }
            return new LeafList<>(tail.hash(), tail.key(), tail.value(), result);
        }

        private AbstractNode<K, V> removeElement(K k) {
            if (Objects.equals(k, this.key)) {
                return tail;
            }
            LeafNode<K, V> leaf1 = new LeafSingleton<>(hash, key, value);
            LeafNode<K, V> leaf2 = tail;
            boolean found = false;
            while (!found && leaf2 != null) {
                if (Objects.equals(k, leaf2.key())) {
                    found = true;
                } else {
                    leaf1 = new LeafList<>(leaf2.hash(), leaf2.key(), leaf2.value(), leaf1);
                }
                leaf2 = leaf2 instanceof LeafList ? ((LeafList<K, V>) leaf2).tail : null;
            }
            return mergeNodes(leaf1, leaf2);
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Iterator<LeafNode<K, V>> nodes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        int hash() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        K key() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        V value() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Representation of a HAMT indexed node.
     *
     * @param <K> Key type
     * @param <V> Value type
     */
    final class IndexedNode<K, V> extends AbstractNode<K, V> implements Serializable {

        private static final long serialVersionUID = 1L;

        private final int bitmap;

        private final int size;

        private final Object[] subNodes;

        IndexedNode(int bitmap, int size, Object[] subNodes) {
            this.bitmap = bitmap;
            this.size = size;
            this.subNodes = subNodes;
        }

        @SuppressWarnings("unchecked")
        @Override
        Option<V> lookup(int shift, int keyHashCode, K key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @Override
        AbstractNode<K, V> modify(int shift, int keyHashCode, K key, V value, Action action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private ArrayNode<K, V> expand(int frag, AbstractNode<K, V> child, int mask, Object[] subNodes) {
            int bit = mask;
            int count = 0;
            int ptr = 0;
            final Object[] arr = new Object[BUCKET_SIZE];
            for (int i = 0; i < BUCKET_SIZE; i++) {
                if ((bit & 1) != 0) {
                    arr[i] = subNodes[ptr++];
                    count++;
                } else if (i == frag) {
                    arr[i] = child;
                    count++;
                } else {
                    arr[i] = EmptyNode.instance();
                }
                bit = bit >>> 1;
            }
            return new ArrayNode<>(count, size + child.size(), arr);
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Representation of a HAMT array node.
     *
     * @param <K> Key type
     * @param <V> Value type
     */
    final class ArrayNode<K, V> extends AbstractNode<K, V> implements Serializable {

        private static final long serialVersionUID = 1L;

        private final Object[] subNodes;

        private final int count;

        private final int size;

        ArrayNode(int count, int size, Object[] subNodes) {
            this.subNodes = subNodes;
            this.count = count;
            this.size = size;
        }

        @SuppressWarnings("unchecked")
        @Override
        Option<V> lookup(int shift, int keyHashCode, K key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @Override
        AbstractNode<K, V> modify(int shift, int keyHashCode, K key, V value, Action action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        private IndexedNode<K, V> pack(int idx, Object[] elements) {
            Object[] arr = new Object[count - 1];
            int bitmap = 0;
            int size = 0;
            int ptr = 0;
            for (int i = 0; i < BUCKET_SIZE; i++) {
                AbstractNode<K, V> elem = (AbstractNode<K, V>) elements[i];
                if (i != idx && !elem.isEmpty()) {
                    size += elem.size();
                    arr[ptr++] = elem;
                    bitmap = bitmap | (1 << i);
                }
            }
            return new IndexedNode<>(bitmap, size, arr);
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
