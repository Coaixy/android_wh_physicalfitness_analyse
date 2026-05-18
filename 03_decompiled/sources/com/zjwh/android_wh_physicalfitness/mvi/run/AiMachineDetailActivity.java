package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.AiMachineImageDetailAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityMachineDetailBinding;
import com.zjwh.android_wh_physicalfitness.entity.MachineDetailEntity;
import com.zjwh.android_wh_physicalfitness.entity.VideoFrameResult;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0014J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\rH\u0014J\b\u0010\u0012\u001a\u00020\rH\u0002J\f\u0010\u0013\u001a\u00020\r*\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/AiMachineDetailActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityMachineDetailBinding;", "()V", "imageAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/AiMachineImageDetailAdapter;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/AiMachineViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/AiMachineViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", a.c, "", "initInvalidVideoView", "videoFrameResult", "Lcom/zjwh/android_wh_physicalfitness/entity/VideoFrameResult;", "initView", "observeLiveData", "setData", "Lcom/zjwh/android_wh_physicalfitness/entity/MachineDetailEntity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAiMachineDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiMachineDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/AiMachineDetailActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n75#2,13:260\n13309#3,2:273\n13309#3,2:278\n1855#4,2:275\n1549#4:280\n1620#4,3:281\n1#5:277\n*S KotlinDebug\n*F\n+ 1 AiMachineDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/AiMachineDetailActivity\n*L\n39#1:260,13\n94#1:273,2\n221#1:278,2\n118#1:275,2\n73#1:280\n73#1:281,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiMachineDetailActivity extends BaseActivity<ActivityMachineDetailBinding> {

    @NotNull
    private final AiMachineImageDetailAdapter imageAdapter = new AiMachineImageDetailAdapter();

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    public AiMachineDetailActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(AiMachineViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineDetailActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return ComponentActivity.this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineDetailActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                return ComponentActivity.this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineDetailActivity$special$$inlined$viewModels$default$3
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

    private final native AiMachineViewModel getViewModel();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void initInvalidVideoView(VideoFrameResult videoFrameResult);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initInvalidVideoView$lambda$15(AiMachineDetailActivity aiMachineDetailActivity, BaseQuickAdapter baseQuickAdapter, View view, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$1(AiMachineDetailActivity aiMachineDetailActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$3(AiMachineDetailActivity aiMachineDetailActivity, BaseQuickAdapter baseQuickAdapter, View view, int i);

    private final native void observeLiveData();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setData(MachineDetailEntity machineDetailEntity);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();
}
