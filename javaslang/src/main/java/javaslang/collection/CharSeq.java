/*     / \____  _    _  ____   ______  / \ ____  __    _______
 *    /  /    \/ \  / \/    \ /  /\__\/  //    \/  \  //  /\__\   JΛVΛSLΛNG
 *  _/  /  /\  \  \/  /  /\  \\__\\  \  //  /\  \ /\\/ \ /__\ \   Copyright 2014-2017 Javaslang, http://javaslang.io
 * /___/\_/  \_/\____/\_/  \_/\__\/__/\__\_/  \_//  \__/\_____/   Licensed under the Apache License, Version 2.0
 */
package javaslang.collection;

import javaslang.*;
import javaslang.collection.CharSeqModule.Combinations;
import javaslang.control.Option;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.*;
import java.util.HashSet;
import java.util.function.*;
import java.util.regex.PatternSyntaxException;
import java.util.stream.Collector;

/**
 * The CharSeq (read: character sequence) collection essentially is a rich String wrapper having all operations
 * we know from the functional Javaslang collections.
 *
 * @author Ruslan Sennov, Daniel Dietrich
 * @since 2.0.0
 */
public final class CharSeq implements Kind1<CharSeq, Character>, CharSequence, IndexedSeq<Character>, Serializable {

    private static final long serialVersionUID = 1L;

    private static final CharSeq EMPTY = new CharSeq("");

    private final String back;

    private CharSeq(String javaString) {
        this.back = javaString;
    }

    public static CharSeq empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Collector<Character, ArrayList<Character>, CharSeq> collector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a String of {@code CharSequence}.
     *
     * @param sequence {@code CharSequence} instance.
     * @return A new {@code javaslang.String}
     */
    // DEV-NOTE: Needs to be 'of' instead of 'ofAll' because 'ofAll(CharSeq)' is ambiguous.
    public static CharSeq of(CharSequence sequence) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharSeq of(char character) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharSeq of(char... characters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharSeq ofAll(Iterable<? extends Character> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharSeq tabulate(int n, Function<? super Integer, ? extends Character> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharSeq fill(int n, Supplier<? extends Character> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharSeq range(char from, char toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharSeq rangeBy(char from, char toExclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharSeq rangeClosed(char from, char toInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharSeq rangeClosedBy(char from, char toInclusive, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Tuple2<CharSeq, CharSeq> splitByBuilder(StringBuilder sb) {
        if (sb.length() == 0) {
            return Tuple.of(EMPTY, this);
        } else if (sb.length() == length()) {
            return Tuple.of(this, EMPTY);
        } else {
            return Tuple.of(of(sb.toString()), of(back.substring(sb.length())));
        }
    }

    public static CharSeq repeat(char character, int times) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CharSeq repeat(int times) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    //
    // IndexedSeq
    //
    //
    @Override
    public CharSeq append(Character element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq appendAll(Iterable<? extends Character> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IndexedSeq<CharSeq> combinations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IndexedSeq<CharSeq> combinations(int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<CharSeq> crossProduct(int power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq distinct() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq distinctBy(Comparator<? super Character> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> CharSeq distinctBy(Function<? super Character, ? extends U> keyExtractor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq drop(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq dropRight(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq dropUntil(Predicate<? super Character> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq dropWhile(Predicate<? super Character> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq filter(Predicate<? super Character> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> IndexedSeq<U> flatMap(Function<? super Character, ? extends Iterable<? extends U>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CharSeq flatMapChars(CharFunction<? extends CharSequence> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <C> Map<C, CharSeq> groupBy(Function<? super Character, ? extends C> classifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<CharSeq> grouped(long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasDefiniteSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Option<CharSeq> initOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq insert(int index, Character element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq insertAll(int index, Iterable<? extends Character> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<Character> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq intersperse(Character element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> IndexedSeq<U> map(Function<? super Character, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq padTo(int length, Character element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq patch(int from, Iterable<? extends Character> that, int replaced) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CharSeq mapChars(CharUnaryOperator mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple2<CharSeq, CharSeq> partition(Predicate<? super Character> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq peek(Consumer<? super Character> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IndexedSeq<CharSeq> permutations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq prepend(Character element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq prependAll(Iterable<? extends Character> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq remove(Character element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq removeFirst(Predicate<Character> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq removeLast(Predicate<Character> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq removeAt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq removeAll(Character element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq removeAll(Iterable<? extends Character> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq replace(Character currentElement, Character newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq replaceAll(Character currentElement, Character newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq retainAll(Iterable<? extends Character> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IndexedSeq<Character> scan(Character zero, BiFunction<? super Character, ? super Character, ? extends Character> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> IndexedSeq<U> scanLeft(U zero, BiFunction<? super U, ? super Character, ? extends U> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> IndexedSeq<U> scanRight(U zero, BiFunction<? super Character, ? super U, ? extends U> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq slice(long beginIndex, long endIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<CharSeq> sliding(long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<CharSeq> sliding(long size, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq sorted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq sorted(Comparator<? super Character> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U extends Comparable<? super U>> CharSeq sortBy(Function<? super Character, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> CharSeq sortBy(Comparator<? super U> comparator, Function<? super Character, ? extends U> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple2<CharSeq, CharSeq> span(Predicate<? super Character> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spliterator<Character> spliterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq subSequence(int beginIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq tail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Option<CharSeq> tailOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq take(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq takeRight(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq takeUntil(Predicate<? super Character> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq takeWhile(Predicate<? super Character> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <U> U transform(Function<? super CharSeq, ? extends U> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> IndexedSeq<U> unit(Iterable<? extends U> iterable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T1, T2> Tuple2<IndexedSeq<T1>, IndexedSeq<T2>> unzip(Function<? super Character, Tuple2<? extends T1, ? extends T2>> unzipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T1, T2, T3> Tuple3<IndexedSeq<T1>, IndexedSeq<T2>, IndexedSeq<T3>> unzip3(Function<? super Character, Tuple3<? extends T1, ? extends T2, ? extends T3>> unzipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq update(int index, Character element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> IndexedSeq<Tuple2<Character, U>> zip(Iterable<? extends U> that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> IndexedSeq<Tuple2<Character, U>> zipAll(Iterable<? extends U> that, Character thisElem, U thatElem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IndexedSeq<Tuple2<Character, Long>> zipWithIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Character get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int indexOf(Character element, int from) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int lastIndexOf(Character element, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple2<CharSeq, CharSeq> splitAt(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple2<CharSeq, CharSeq> splitAt(Predicate<? super Character> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple2<CharSeq, CharSeq> splitAtInclusive(Predicate<? super Character> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean startsWith(Iterable<? extends Character> that, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Character head() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isTraversableAgain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Object readResolve() {
        return isEmpty() ? EMPTY : this;
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    //
    // java.lang.CharSequence
    //
    //
    @Override
    public char charAt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    //
    // String
    //
    //
    public int codePointAt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int codePointBefore(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int codePointCount(int beginIndex, int endIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int offsetByCodePoints(int index, int codePointOffset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void getChars(int srcBegin, int srcEnd, char[] dst, int dstBegin) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getBytes(String charsetName) throws UnsupportedEncodingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getBytes(Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contentEquals(StringBuffer sb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contentEquals(CharSequence cs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equalsIgnoreCase(CharSeq anotherString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(CharSeq anotherString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareToIgnoreCase(CharSeq str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean regionMatches(int toffset, CharSeq other, int ooffset, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean regionMatches(boolean ignoreCase, int toffset, CharSeq other, int ooffset, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSeq subSequence(int beginIndex, int endIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean startsWith(CharSeq prefix, int toffset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean startsWith(CharSeq prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean endsWith(CharSeq suffix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int indexOf(int ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int indexOf(int ch, int fromIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int lastIndexOf(int ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int lastIndexOf(int ch, int fromIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int indexOf(CharSeq str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int indexOf(CharSeq str, int fromIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int lastIndexOf(CharSeq str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int lastIndexOf(CharSeq str, int fromIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CharSeq substring(int beginIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CharSeq substring(int beginIndex, int endIndex) {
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

    public CharSeq concat(CharSeq str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean matches(String regex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(CharSequence s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CharSeq replaceFirst(String regex, String replacement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CharSeq replaceAll(String regex, String replacement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CharSeq replace(CharSequence target, CharSequence replacement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CharSeq[] split(String regex, int limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CharSeq[] split(String regex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CharSeq toLowerCase(Locale locale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CharSeq toLowerCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CharSeq toUpperCase(Locale locale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CharSeq toUpperCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CharSeq trim() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public char[] toCharArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @FunctionalInterface
    public interface CharUnaryOperator {

        char apply(char c);
    }

    @FunctionalInterface
    public interface CharFunction<R> {

        R apply(char c);
    }
}

interface CharSeqModule {

    interface Combinations {

        static IndexedSeq<CharSeq> apply(CharSeq elements, int k) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
