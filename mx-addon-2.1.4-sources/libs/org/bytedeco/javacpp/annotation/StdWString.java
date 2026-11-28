package org.bytedeco.javacpp.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/annotation/StdWString.class */
@Target({ElementType.METHOD, ElementType.PARAMETER})
@Adapter("StringAdapter")
@Cast({"std::basic_string", "&"})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface StdWString {
    String value() default "wchar_t";
}
