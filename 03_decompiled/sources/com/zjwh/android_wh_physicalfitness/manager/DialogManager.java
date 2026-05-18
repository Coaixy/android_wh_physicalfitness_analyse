package com.zjwh.android_wh_physicalfitness.manager;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.entity.sport.HomeDialogBean;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0001\u0013B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bJ\u0006\u0010\f\u001a\u00020\nJ\u0012\u0010\r\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/manager/DialogManager;", "Landroidx/lifecycle/LifecycleEventObserver;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnDismissListener;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "(Landroidx/lifecycle/LifecycleOwner;)V", "dialogs", "", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/HomeDialogBean;", "addShow", "", "dialog", "clearShow", "onDismiss", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "onStateChanged", "source", "event", "Landroidx/lifecycle/Lifecycle$Event;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDialogManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogManager.kt\ncom/zjwh/android_wh_physicalfitness/manager/DialogManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n1#2:96\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DialogManager implements LifecycleEventObserver, BaseDialog.OnDismissListener {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final HashMap<LifecycleOwner, DialogManager> DIALOG_MANAGER = new HashMap<>();

    @NotNull
    private final List<HomeDialogBean> dialogs;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0005R*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/manager/DialogManager$Companion;", "", "()V", "DIALOG_MANAGER", "Ljava/util/HashMap;", "Landroidx/lifecycle/LifecycleOwner;", "Lcom/zjwh/android_wh_physicalfitness/manager/DialogManager;", "Lkotlin/collections/HashMap;", "getInstance", "lifecycleOwner", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DialogManager getInstance(@NotNull LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            DialogManager dialogManager = (DialogManager) DialogManager.DIALOG_MANAGER.get(lifecycleOwner);
            if (dialogManager != null) {
                return dialogManager;
            }
            DialogManager dialogManager2 = new DialogManager(lifecycleOwner, null);
            DialogManager.DIALOG_MANAGER.put(lifecycleOwner, dialogManager2);
            return dialogManager2;
        }

        private Companion() {
        }
    }

    public /* synthetic */ DialogManager(LifecycleOwner lifecycleOwner, DefaultConstructorMarker defaultConstructorMarker) {
        this(lifecycleOwner);
    }

    public final void addShow(@NotNull HomeDialogBean dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (dialog.getDialog().isShowing()) {
            throw new IllegalStateException("are you ok?");
        }
        this.dialogs.add(dialog);
        CollectionsKt.sort(this.dialogs);
        AppExtendKt.log("addShow " + this.dialogs);
        BaseDialog dialog2 = this.dialogs.get(0).getDialog();
        if (dialog2.isShowing()) {
            return;
        }
        BaseDialog.addOnDismissListener$default(dialog2, this, null, 2, null);
        dialog2.show();
    }

    public final void clearShow() {
        if (this.dialogs.isEmpty()) {
            return;
        }
        BaseDialog dialog = this.dialogs.get(0).getDialog();
        if (dialog.isShowing()) {
            dialog.removeOnDismissListener(this);
            dialog.dismiss();
        }
        this.dialogs.clear();
        AppExtendKt.log("clearShow " + this.dialogs);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnDismissListener
    public void onDismiss(@Nullable BaseDialog dialog) {
        Object obj;
        if (dialog != null) {
            dialog.removeOnDismissListener(this);
        }
        Iterator<T> it = this.dialogs.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (Intrinsics.areEqual(((HomeDialogBean) obj).getDialog(), dialog)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        HomeDialogBean homeDialogBean = (HomeDialogBean) obj;
        AppExtendKt.log(String.valueOf(homeDialogBean));
        TypeIntrinsics.asMutableCollection(this.dialogs).remove(homeDialogBean);
        AppExtendKt.log("查看dialogs " + this.dialogs);
        for (HomeDialogBean homeDialogBean2 : this.dialogs) {
            if (!homeDialogBean2.getDialog().isShowing()) {
                BaseDialog.addOnDismissListener$default(homeDialogBean2.getDialog(), this, null, 2, null);
                homeDialogBean2.getDialog().show();
                return;
            }
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event != Lifecycle.Event.ON_DESTROY) {
            return;
        }
        AppExtendKt.log("onStateChanged " + this.dialogs);
        DIALOG_MANAGER.remove(source);
        source.getLifecycle().removeObserver(this);
        clearShow();
    }

    private DialogManager(LifecycleOwner lifecycleOwner) {
        this.dialogs = new ArrayList();
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
