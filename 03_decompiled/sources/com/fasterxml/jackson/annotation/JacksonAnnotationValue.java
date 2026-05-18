package com.fasterxml.jackson.annotation;

import java.lang.annotation.Annotation;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface JacksonAnnotationValue<A extends Annotation> {
    Class<A> valueFor();
}
