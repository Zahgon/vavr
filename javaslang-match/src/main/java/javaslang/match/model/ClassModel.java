/*     / \____  _    _  ____   ______  / \ ____  __    _______
 *    /  /    \/ \  / \/    \ /  /\__\/  //    \/  \  //  /\__\   JΛVΛSLΛNG
 *  _/  /  /\  \  \/  /  /\  \\__\\  \  //  /\  \ /\\/ \ /__\ \   Copyright 2014-2017 Javaslang, http://javaslang.io
 * /___/\_/  \_/\____/\_/  \_/\__\/__/\__\_/  \_//  \__/\_____/   Licensed under the Apache License, Version 2.0
 */
package javaslang.match.model;

import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.util.Elements;
import java.util.List;
import static java.util.stream.Collectors.toList;

/**
 * Representation of a class.
 *
 * @author Daniel Dietrich
 * @since 2.0.0
 */
public class ClassModel {

    private final Elements elementUtils;

    private final DeclaredType declaredType;

    public static ClassModel of(Elements elementUtils, TypeElement typeElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClassModel(Elements elementUtils, DeclaredType declaredType) {
        this.elementUtils = elementUtils;
        this.declaredType = declaredType;
    }

    public TypeElement typeElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // returns the simple name for top level class and the combined class name for inner classes
    public String getClassName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFullQualifiedName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<MethodModel> getMethods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPackageName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TypeParameterModel> getTypeParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasDefaultPackage() {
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
}
