package com.life.humanaction.staisport.wigth;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialog;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.huawei.openalliance.ad.constant.br;
import com.life.humanaction.staisport.databinding.TtAiDialogCompleteExitSportBinding;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import com.life.humanaction.staisport.wigth.ExitAndCompleteSportDialog;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0010J\b\u0010\u0014\u001a\u00020\nH\u0002J\b\u0010\u0015\u001a\u00020\nH\u0002J\b\u0010\u0016\u001a\u00020\nH\u0016J\b\u0010\u0017\u001a\u00020\nH\u0016J\u0012\u0010\u0018\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\b\u0010\u001b\u001a\u00020\nH\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/life/humanaction/staisport/wigth/ExitAndCompleteSportDialog;", "Landroidx/appcompat/app/AppCompatDialog;", "context", "Landroid/content/Context;", "owner", "Landroidx/lifecycle/LifecycleOwner;", "isLandSpace", "", "exitCallback", "Lkotlin/Function0;", "", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleOwner;ZLkotlin/jvm/functions/Function0;)V", "binding", "Lcom/life/humanaction/staisport/databinding/TtAiDialogCompleteExitSportBinding;", "lifecycleObserverList", "Ljava/util/ArrayList;", "Landroidx/lifecycle/LifecycleEventObserver;", "Lkotlin/collections/ArrayList;", "addLifecycleObserver", "lifecycleObserver", "changeLifecyclePause", "changeLifecycleResume", br.b.C, "onAttachedToWindow", "setWindowSize", "window", "Landroid/view/Window;", br.b.V, "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExitAndCompleteSportDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExitAndCompleteSportDialog.kt\ncom/life/humanaction/staisport/wigth/ExitAndCompleteSportDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n1855#2,2:82\n1855#2,2:84\n*S KotlinDebug\n*F\n+ 1 ExitAndCompleteSportDialog.kt\ncom/life/humanaction/staisport/wigth/ExitAndCompleteSportDialog\n*L\n71#1:82,2\n77#1:84,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ExitAndCompleteSportDialog extends AppCompatDialog {
    private TtAiDialogCompleteExitSportBinding binding;

    @NotNull
    private final Function0<Unit> exitCallback;
    private final boolean isLandSpace;

    @Nullable
    private ArrayList<LifecycleEventObserver> lifecycleObserverList;

    @NotNull
    private final LifecycleOwner owner;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExitAndCompleteSportDialog(@NotNull Context context, @NotNull LifecycleOwner owner, boolean z, @NotNull Function0<Unit> exitCallback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(exitCallback, "exitCallback");
        this.owner = owner;
        this.isLandSpace = z;
        this.exitCallback = exitCallback;
    }

    private final void changeLifecyclePause() {
        ArrayList<LifecycleEventObserver> arrayList = this.lifecycleObserverList;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                ((LifecycleEventObserver) it.next()).onStateChanged(this.owner, Lifecycle.Event.ON_PAUSE);
            }
        }
    }

    private final void changeLifecycleResume() {
        ArrayList<LifecycleEventObserver> arrayList = this.lifecycleObserverList;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                ((LifecycleEventObserver) it.next()).onStateChanged(this.owner, Lifecycle.Event.ON_RESUME);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAttachedToWindow$lambda$0(ExitAndCompleteSportDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
        this$0.exitCallback.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAttachedToWindow$lambda$1(ExitAndCompleteSportDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    private final void setWindowSize(Window window) {
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (window != null) {
            window.setGravity(17);
        }
        int dp = this.isLandSpace ? AiSDKExtKt.getDp(400) : getContext().getResources().getDisplayMetrics().widthPixels - (AiSDKExtKt.getDp(45) * 2);
        if (attributes != null) {
            attributes.width = dp;
        }
        if (attributes != null) {
            attributes.height = -2;
        }
        if (window == null) {
            return;
        }
        window.setAttributes(attributes);
    }

    @NotNull
    public final ExitAndCompleteSportDialog addLifecycleObserver(@NotNull LifecycleEventObserver lifecycleObserver) {
        Intrinsics.checkNotNullParameter(lifecycleObserver, "lifecycleObserver");
        if (this.lifecycleObserverList == null) {
            this.lifecycleObserverList = new ArrayList<>();
        }
        ArrayList<LifecycleEventObserver> arrayList = this.lifecycleObserverList;
        if (arrayList != null) {
            arrayList.add(lifecycleObserver);
        }
        return this;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        changeLifecycleResume();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        TtAiDialogCompleteExitSportBinding inflate = TtAiDialogCompleteExitSportBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(layoutInflater)");
        this.binding = inflate;
        TtAiDialogCompleteExitSportBinding ttAiDialogCompleteExitSportBinding = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        setWindowSize(getWindow());
        TtAiDialogCompleteExitSportBinding ttAiDialogCompleteExitSportBinding2 = this.binding;
        if (ttAiDialogCompleteExitSportBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttAiDialogCompleteExitSportBinding2 = null;
        }
        ttAiDialogCompleteExitSportBinding2.tvCancel.setOnClickListener(new View.OnClickListener() { // from class: pl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExitAndCompleteSportDialog.onAttachedToWindow$lambda$0(ExitAndCompleteSportDialog.this, view);
            }
        });
        TtAiDialogCompleteExitSportBinding ttAiDialogCompleteExitSportBinding3 = this.binding;
        if (ttAiDialogCompleteExitSportBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            ttAiDialogCompleteExitSportBinding = ttAiDialogCompleteExitSportBinding3;
        }
        ttAiDialogCompleteExitSportBinding.tvFinish.setOnClickListener(new View.OnClickListener() { // from class: ql
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExitAndCompleteSportDialog.onAttachedToWindow$lambda$1(ExitAndCompleteSportDialog.this, view);
            }
        });
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        changeLifecyclePause();
    }
}
