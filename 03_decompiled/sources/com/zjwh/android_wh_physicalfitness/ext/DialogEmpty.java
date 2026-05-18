package com.zjwh.android_wh_physicalfitness.ext;

import android.content.DialogInterface;
import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\u0010\u0010\u0007\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0014\u0010\u000f\u001a\u00020\t2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/ext/DialogEmpty;", "Lcom/zjwh/android_wh_physicalfitness/ext/BaseDialog;", "layoutView", "Landroid/view/View;", "gravity", "", "(Landroid/view/View;I)V", "onDismiss", "Lkotlin/Function0;", "", "getDialogView", "getWindowHeight", "init", "dialog", "Landroid/content/DialogInterface;", "setOnDismissListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogEmpty extends BaseDialog {
    private final int gravity;

    @NotNull
    private final View layoutView;

    @Nullable
    private Function0<Unit> onDismiss;

    public /* synthetic */ DialogEmpty(View view, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, (i2 & 2) != 0 ? 17 : i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.ext.BaseDialog
    @NotNull
    /* renamed from: getDialogView, reason: from getter */
    public View getLayoutView() {
        return this.layoutView;
    }

    @Override // com.zjwh.android_wh_physicalfitness.ext.BaseDialog
    public int getWindowHeight() {
        return -1;
    }

    @Override // com.zjwh.android_wh_physicalfitness.ext.BaseDialog
    /* renamed from: gravity, reason: from getter */
    public int getGravity() {
        return this.gravity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.ext.BaseDialog
    public void init() {
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Function0<Unit> function0 = this.onDismiss;
        if (function0 != null) {
            function0.invoke();
        }
        super.onDismiss(dialog);
    }

    public final void setOnDismissListener(@NotNull Function0<Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        this.onDismiss = onDismiss;
    }

    public DialogEmpty(@NotNull View layoutView, int i) {
        Intrinsics.checkNotNullParameter(layoutView, "layoutView");
        this.layoutView = layoutView;
        this.gravity = i;
    }
}
