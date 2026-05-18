package com.flyjingfish.android_aop_annotation.base;

import java.lang.annotation.Annotation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/base/BasePointCutCreator;", "", "newInstance", "Lcom/flyjingfish/android_aop_annotation/base/BasePointCut;", "", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface BasePointCutCreator {
    @NotNull
    BasePointCut<? extends Annotation> newInstance();
}
