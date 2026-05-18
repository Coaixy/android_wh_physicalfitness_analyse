package com.zjwh.android_wh_physicalfitness.mvi.choose;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hjq.bar.TitleBar;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.ChooseClassAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityChooseClassBinding;
import com.zjwh.android_wh_physicalfitness.entity.mine.ClassBean;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\"B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0014J\b\u0010\u0012\u001a\u00020\u000eH\u0014J\u0012\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0016J\b\u0010\u001d\u001a\u00020\u000eH\u0016J\u0018\u0010\u001e\u001a\u00020\u000e2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006#"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseClassActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityChooseClassBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChangeClassContract;", "()V", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/ChooseClassAdapter;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseClassViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseClassViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "changeSuccess", "", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", a.c, "initView", "onRightClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "showCheckedView", "checked", "", "showError", "error", "showExtraError", "showFinish", "showPerData", "showView", "items", "", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/ClassBean;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChooseClassActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChooseClassActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseClassActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,92:1\n75#2,13:93\n*S KotlinDebug\n*F\n+ 1 ChooseClassActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseClassActivity\n*L\n20#1:93,13\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ChooseClassActivity extends BaseActivity<ActivityChooseClassBinding> implements ChangeClassContract {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private ChooseClassAdapter mAdapter = new ChooseClassAdapter();

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\n¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChooseClassActivity$Companion;", "", "()V", "start", "", "activity", "Landroid/app/Activity;", "departId", "", "departName", "", "unId", "schoolName", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity, int departId, @Nullable String departName, int unId, @Nullable String schoolName);

        private Companion() {
        }
    }

    public ChooseClassActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ChooseClassViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.choose.ChooseClassActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return ComponentActivity.this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.choose.ChooseClassActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                return ComponentActivity.this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.choose.ChooseClassActivity$special$$inlined$viewModels$default$3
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

    private final native ChooseClassViewModel getViewModel();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$0(ChooseClassActivity chooseClassActivity, BaseQuickAdapter baseQuickAdapter, View view, int i);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.choose.ChangeClassContract
    public native void changeSuccess(@Nullable Intent intent);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onRightClick(@Nullable TitleBar titleBar);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.choose.ChangeClassContract
    public native void showCheckedView(@Nullable String checked);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.choose.ChangeClassContract
    public void showError(@Nullable String error) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.choose.ChangeClassContract
    public native void showExtraError();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.choose.ChangeClassContract
    public native void showFinish();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.choose.ChangeClassContract
    public native void showPerData();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.choose.ChangeClassContract
    public native void showView(@Nullable List<? extends ClassBean> items);
}
