package org.xutils.view.annotation;

import android.view.View;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public @interface Event {
    String method() default "";

    int[] parentId() default {0};

    String setter() default "";

    Class<?> type() default View.OnClickListener.class;

    int[] value();
}
