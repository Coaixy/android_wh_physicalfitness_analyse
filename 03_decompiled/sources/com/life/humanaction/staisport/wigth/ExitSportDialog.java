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
import com.life.humanaction.staisport.R;
import com.life.humanaction.staisport.databinding.TtAiDialogExitSportBinding;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import com.life.humanaction.staisport.wigth.ExitSportDialog;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\u0010\rJ\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0012J\b\u0010\u0016\u001a\u00020\fH\u0002J\b\u0010\u0017\u001a\u00020\fH\u0002J\b\u0010\u0018\u001a\u00020\fH\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016J\u0012\u0010\u001a\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\b\u0010\u001d\u001a\u00020\fH\u0016R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/life/humanaction/staisport/wigth/ExitSportDialog;", "Landroidx/appcompat/app/AppCompatDialog;", "context", "Landroid/content/Context;", "owner", "Landroidx/lifecycle/LifecycleOwner;", "isLandSpace", "", "msg", "", "exitCallback", "Lkotlin/Function0;", "", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleOwner;ZILkotlin/jvm/functions/Function0;)V", "binding", "Lcom/life/humanaction/staisport/databinding/TtAiDialogExitSportBinding;", "lifecycleObserverList", "Ljava/util/ArrayList;", "Landroidx/lifecycle/LifecycleEventObserver;", "Lkotlin/collections/ArrayList;", "addLifecycleObserver", "lifecycleObserver", "changeLifecyclePause", "changeLifecycleResume", br.b.C, "onAttachedToWindow", "setWindowSize", "window", "Landroid/view/Window;", br.b.V, "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExitSportDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExitSportDialog.kt\ncom/life/humanaction/staisport/wigth/ExitSportDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1855#2,2:85\n1855#2,2:87\n*S KotlinDebug\n*F\n+ 1 ExitSportDialog.kt\ncom/life/humanaction/staisport/wigth/ExitSportDialog\n*L\n74#1:85,2\n80#1:87,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ExitSportDialog extends AppCompatDialog {
    private TtAiDialogExitSportBinding binding;

    @NotNull
    private final Function0<Unit> exitCallback;
    private final boolean isLandSpace;

    @Nullable
    private ArrayList<LifecycleEventObserver> lifecycleObserverList;
    private final int msg;

    @NotNull
    private final LifecycleOwner owner;

    public /* synthetic */ ExitSportDialog(Context context, LifecycleOwner lifecycleOwner, boolean z, int i, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, lifecycleOwner, z, (i2 & 8) != 0 ? R.string.tt_ai_exit_tips : i, function0);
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
    public static final void onAttachedToWindow$lambda$0(ExitSportDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAttachedToWindow$lambda$1(ExitSportDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
        this$0.exitCallback.invoke();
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
    public final ExitSportDialog addLifecycleObserver(@NotNull LifecycleEventObserver lifecycleObserver) {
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
        TtAiDialogExitSportBinding inflate = TtAiDialogExitSportBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(layoutInflater)");
        this.binding = inflate;
        TtAiDialogExitSportBinding ttAiDialogExitSportBinding = null;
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
        TtAiDialogExitSportBinding ttAiDialogExitSportBinding2 = this.binding;
        if (ttAiDialogExitSportBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttAiDialogExitSportBinding2 = null;
        }
        ttAiDialogExitSportBinding2.tvMsg.setText(getContext().getString(this.msg));
        TtAiDialogExitSportBinding ttAiDialogExitSportBinding3 = this.binding;
        if (ttAiDialogExitSportBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttAiDialogExitSportBinding3 = null;
        }
        ttAiDialogExitSportBinding3.tvCancel.setOnClickListener(new View.OnClickListener() { // from class: rl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExitSportDialog.onAttachedToWindow$lambda$0(ExitSportDialog.this, view);
            }
        });
        TtAiDialogExitSportBinding ttAiDialogExitSportBinding4 = this.binding;
        if (ttAiDialogExitSportBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            ttAiDialogExitSportBinding = ttAiDialogExitSportBinding4;
        }
        ttAiDialogExitSportBinding.tvFinish.setOnClickListener(new View.OnClickListener() { // from class: sl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExitSportDialog.onAttachedToWindow$lambda$1(ExitSportDialog.this, view);
            }
        });
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        changeLifecyclePause();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExitSportDialog(@NotNull Context context, @NotNull LifecycleOwner owner, boolean z, int i, @NotNull Function0<Unit> exitCallback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(exitCallback, "exitCallback");
        this.owner = owner;
        this.isLandSpace = z;
        this.msg = i;
        this.exitCallback = exitCallback;
    }
}
