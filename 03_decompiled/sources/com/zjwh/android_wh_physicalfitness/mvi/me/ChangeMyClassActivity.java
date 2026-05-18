package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import androidx.activity.ComponentActivity;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.ChangeMyClassAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityChangeMyCampusBinding;
import com.zjwh.android_wh_physicalfitness.entity.mine.ClassBean;
import com.zjwh.android_wh_physicalfitness.mvi.choose.ChangeClassContract;
import com.zjwh.android_wh_physicalfitness.mvi.choose.ChooseClassViewModel;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0001%B\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0014J\b\u0010\u0016\u001a\u00020\u0010H\u0014J\u0012\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010\u001a\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0012\u0010\u001d\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001f\u001a\u00020\u0010H\u0016J\b\u0010 \u001a\u00020\u0010H\u0016J\b\u0010!\u001a\u00020\u0010H\u0016J\u0018\u0010\"\u001a\u00020\u00102\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010$H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006&"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/ChangeMyClassActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityChangeMyCampusBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChangeClassContract;", "Lcom/zjwh/android_wh_physicalfitness/adapter/ChangeMyClassAdapter$OnCampusSelectedListener;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "()V", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/ChangeMyClassAdapter;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseClassViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseClassViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "changeSuccess", "", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", a.c, "initView", "onCampusSelectedListener", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/ClassBean;", "showCheckedView", "checked", "", "showError", "error", "showExtraError", "showFinish", "showPerData", "showView", "items", "", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChangeMyClassActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangeMyClassActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/ChangeMyClassActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,101:1\n75#2,13:102\n*S KotlinDebug\n*F\n+ 1 ChangeMyClassActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/ChangeMyClassActivity\n*L\n23#1:102,13\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ChangeMyClassActivity extends BaseActivity<ActivityChangeMyCampusBinding> implements ChangeClassContract, ChangeMyClassAdapter.OnCampusSelectedListener, StatusAction {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private ChangeMyClassAdapter mAdapter;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\n¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/ChangeMyClassActivity$Companion;", "", "()V", "start", "", "activity", "Landroid/app/Activity;", "departId", "", "departName", "", "unId", "schoolName", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity, int departId, @Nullable String departName, int unId, @Nullable String schoolName);

        private Companion() {
        }
    }

    public ChangeMyClassActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ChooseClassViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.ChangeMyClassActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return ComponentActivity.this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.ChangeMyClassActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                return ComponentActivity.this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.ChangeMyClassActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native ChooseClassViewModel getViewModel();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.choose.ChangeClassContract
    public native void changeSuccess(@Nullable Intent intent);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public native StatusLayout getStatusLayout();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.adapter.ChangeMyClassAdapter.OnCampusSelectedListener
    public native void onCampusSelectedListener(@Nullable ClassBean bean);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.choose.ChangeClassContract
    public native void showCheckedView(@Nullable String checked);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showComplete();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showEmptyLayout();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showEmptyLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showError(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showError(@Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.choose.ChangeClassContract
    public native void showError(@Nullable String error);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.choose.ChangeClassContract
    public native void showExtraError();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.choose.ChangeClassContract
    public native void showFinish();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLayout(@DrawableRes int i, @StringRes int i2, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLoading(@RawRes int i);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.choose.ChangeClassContract
    public native void showPerData();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.choose.ChangeClassContract
    public native void showView(@Nullable List<? extends ClassBean> items);
}
