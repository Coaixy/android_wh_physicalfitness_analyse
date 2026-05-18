package com.zjwh.android_wh_physicalfitness.utils;

import androidx.lifecycle.LiveData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B/\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007R*\u0010\u0004\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/LiveDataBinder;", "", "liveData", "Landroidx/lifecycle/LiveData;", "action", "Lkotlin/Function1;", "", "(Landroidx/lifecycle/LiveData;Lkotlin/jvm/functions/Function1;)V", "getAction", "()Lkotlin/jvm/functions/Function1;", "setAction", "(Lkotlin/jvm/functions/Function1;)V", "getLiveData", "()Landroidx/lifecycle/LiveData;", "setLiveData", "(Landroidx/lifecycle/LiveData;)V", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LiveDataBinder {

    @Nullable
    private Function1<Object, Unit> action;

    @Nullable
    private LiveData<?> liveData;

    /* JADX WARN: Multi-variable type inference failed */
    public LiveDataBinder() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Nullable
    public final Function1<Object, Unit> getAction() {
        return this.action;
    }

    @Nullable
    public final LiveData<?> getLiveData() {
        return this.liveData;
    }

    public final void setAction(@Nullable Function1<Object, Unit> function1) {
        this.action = function1;
    }

    public final void setLiveData(@Nullable LiveData<?> liveData) {
        this.liveData = liveData;
    }

    public LiveDataBinder(@Nullable LiveData<?> liveData, @Nullable Function1<Object, Unit> function1) {
        this.liveData = liveData;
        this.action = function1;
    }

    public /* synthetic */ LiveDataBinder(LiveData liveData, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : liveData, (i & 2) != 0 ? null : function1);
    }
}
