package com.zjwh.android_wh_physicalfitness.utils;

import android.view.KeyEvent;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001BX\u0012Q\b\u0002\u0010\u0002\u001aK\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\u0002\u0010\rRc\u0010\u0002\u001aK\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/EditorActionListener;", "", "onEditorAction", "Lkotlin/Function3;", "Landroid/widget/TextView;", "Lkotlin/ParameterName;", "name", "textView", "", "actionId", "Landroid/view/KeyEvent;", "keyEvent", "", "(Lkotlin/jvm/functions/Function3;)V", "getOnEditorAction", "()Lkotlin/jvm/functions/Function3;", "setOnEditorAction", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class EditorActionListener {

    @NotNull
    private Function3<? super TextView, ? super Integer, ? super KeyEvent, Boolean> onEditorAction;

    /* JADX WARN: Multi-variable type inference failed */
    public EditorActionListener() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    public final Function3<TextView, Integer, KeyEvent, Boolean> getOnEditorAction() {
        return this.onEditorAction;
    }

    public final void setOnEditorAction(@NotNull Function3<? super TextView, ? super Integer, ? super KeyEvent, Boolean> function3) {
        Intrinsics.checkNotNullParameter(function3, "<set-?>");
        this.onEditorAction = function3;
    }

    public EditorActionListener(@NotNull Function3<? super TextView, ? super Integer, ? super KeyEvent, Boolean> onEditorAction) {
        Intrinsics.checkNotNullParameter(onEditorAction, "onEditorAction");
        this.onEditorAction = onEditorAction;
    }

    public /* synthetic */ EditorActionListener(Function3 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function3<TextView, Integer, KeyEvent, Boolean>() { // from class: com.zjwh.android_wh_physicalfitness.utils.EditorActionListener.1
            @NotNull
            public final Boolean invoke(@Nullable TextView textView, int i2, @Nullable KeyEvent keyEvent) {
                return Boolean.FALSE;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Boolean invoke(TextView textView, Integer num, KeyEvent keyEvent) {
                return invoke(textView, num.intValue(), keyEvent);
            }
        } : function3);
    }
}
