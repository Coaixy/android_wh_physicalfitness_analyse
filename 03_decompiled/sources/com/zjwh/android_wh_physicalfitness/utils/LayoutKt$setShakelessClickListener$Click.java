package com.zjwh.android_wh_physicalfitness.utils;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u0013\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0000¢\u0006\u0002\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0006\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"com/zjwh/android_wh_physicalfitness/utils/LayoutKt$setShakelessClickListener$Click", "", "view", "Landroid/view/View;", "clickTime", "", "onClick", "Lkotlin/Function1;", "", "(JLandroid/view/View;JLkotlin/jvm/functions/Function1;)V", "getClickTime", "()J", "setClickTime", "(J)V", "getOnClick", "()Lkotlin/jvm/functions/Function1;", "setOnClick", "(Lkotlin/jvm/functions/Function1;)V", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "isShake", "", "click", "(Lcom/zjwh/android_wh_physicalfitness/utils/LayoutKt$setShakelessClickListener$Click;)Z", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LayoutKt$setShakelessClickListener$Click {
    final /* synthetic */ long $threshold;
    private long clickTime;

    @Nullable
    private Function1<? super View, Unit> onClick;

    @Nullable
    private View view;

    public LayoutKt$setShakelessClickListener$Click(long j, @Nullable View view, long j2, @Nullable Function1<? super View, Unit> function1) {
        this.$threshold = j;
        this.view = view;
        this.clickTime = j2;
        this.onClick = function1;
    }

    public final long getClickTime() {
        return this.clickTime;
    }

    @Nullable
    public final Function1<View, Unit> getOnClick() {
        return this.onClick;
    }

    @Nullable
    public final View getView() {
        return this.view;
    }

    public final boolean isShake(@NotNull LayoutKt$setShakelessClickListener$Click click) {
        Intrinsics.checkNotNullParameter(click, "click");
        return Math.abs(this.clickTime - click.clickTime) < this.$threshold;
    }

    public final void setClickTime(long j) {
        this.clickTime = j;
    }

    public final void setOnClick(@Nullable Function1<? super View, Unit> function1) {
        this.onClick = function1;
    }

    public final void setView(@Nullable View view) {
        this.view = view;
    }

    public /* synthetic */ LayoutKt$setShakelessClickListener$Click(long j, View view, long j2, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? null : view, (i & 4) != 0 ? -1L : j2, (i & 8) != 0 ? null : function1);
    }
}
