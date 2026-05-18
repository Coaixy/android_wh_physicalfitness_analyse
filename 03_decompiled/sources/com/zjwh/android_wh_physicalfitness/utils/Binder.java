package com.zjwh.android_wh_physicalfitness.utils;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u001e\b\u0002\u0010\u0003\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\u0010\u0007R0\u0010\u0003\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/Binder;", "", "data", "action", "Lkotlin/Function2;", "Landroid/view/View;", "", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "getAction", "()Lkotlin/jvm/functions/Function2;", "setAction", "(Lkotlin/jvm/functions/Function2;)V", "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class Binder {

    @Nullable
    private Function2<? super View, Object, Unit> action;

    @Nullable
    private Object data;

    public Binder(@Nullable Object obj, @Nullable Function2<? super View, Object, Unit> function2) {
        this.data = obj;
        this.action = function2;
    }

    @Nullable
    public final Function2<View, Object, Unit> getAction() {
        return this.action;
    }

    @Nullable
    public final Object getData() {
        return this.data;
    }

    public final void setAction(@Nullable Function2<? super View, Object, Unit> function2) {
        this.action = function2;
    }

    public final void setData(@Nullable Object obj) {
        this.data = obj;
    }

    public /* synthetic */ Binder(Object obj, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i & 2) != 0 ? null : function2);
    }
}
