package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.databinding.BaseRunFragmentBinding;
import com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeAutoStopManager;
import com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeManager;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.RunEvent;
import com.zjwh.android_wh_physicalfitness.othe.VibratorManage;
import com.zjwh.android_wh_physicalfitness.utils.music.VoiceManager;
import com.zjwh.android_wh_physicalfitness.view.dialog.SportUploadDialog;
import com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton;
import com.zjwh.sw.map.interfaces.IRunMapControl;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 R2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001RB\u0005¢\u0006\u0002\u0010\u0005J\b\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020&H\u0002J\b\u0010(\u001a\u00020&H\u0002J\b\u0010)\u001a\u00020&H\u0014J\b\u0010*\u001a\u00020&H\u0014J\u0012\u0010*\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\b\u0010-\u001a\u00020&H\u0002J\b\u0010.\u001a\u00020&H\u0002J\b\u0010/\u001a\u00020&H\u0002J\b\u00100\u001a\u00020&H\u0014J\u001a\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105H\u0016J\u0012\u00106\u001a\u00020&2\b\u00107\u001a\u0004\u0018\u000108H\u0016J\b\u00109\u001a\u00020&H\u0014J\u001a\u0010:\u001a\u00020&2\b\u00107\u001a\u0004\u0018\u00010;2\u0006\u0010<\u001a\u00020=H\u0016J\b\u0010>\u001a\u00020&H\u0014J\b\u0010?\u001a\u00020&H\u0014J\b\u0010@\u001a\u00020&H\u0002J\b\u0010A\u001a\u00020&H\u0002J\u0010\u0010B\u001a\u00020&2\u0006\u00104\u001a\u00020CH\u0002J\u0010\u0010D\u001a\u00020&2\u0006\u0010E\u001a\u000203H\u0002J\u0018\u0010F\u001a\u00020&2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020HH\u0002J\b\u0010J\u001a\u00020&H\u0002J\u0010\u0010K\u001a\u00020&2\u0006\u0010L\u001a\u00020\u000eH\u0002J4\u0010M\u001a\u00020&2\u0006\u0010N\u001a\u0002032\n\b\u0002\u0010O\u001a\u0004\u0018\u00010H2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010H2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010HH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0016\u001a\u0004\b\"\u0010#¨\u0006S"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/OutdoorRunActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/BaseRunFragmentBinding;", "Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton$OnClickListener;", "Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton$OnProgressListener;", "()V", "autoStopManager", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeAutoStopManager;", "countdownDialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "countdownHandler", "Landroid/os/Handler;", "gpsDialog", "isStartPointSet", "", "mapControl", "Lcom/zjwh/sw/map/interfaces/IRunMapControl;", "metronomeManager", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeManager;", "getMetronomeManager", "()Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeManager;", "metronomeManager$delegate", "Lkotlin/Lazy;", "uploadDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/SportUploadDialog;", "vibratorManage", "Lcom/zjwh/android_wh_physicalfitness/othe/VibratorManage;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/OutdoorRunViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/OutdoorRunViewModel;", "viewModel$delegate", "voiceManager", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceManager;", "getVoiceManager", "()Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceManager;", "voiceManager$delegate", "checkGPS", "", "dismissUploadDialog", "hideOutdoorUnusedViews", a.c, "initView", "savedInstanceState", "Landroid/os/Bundle;", "observeEvents", "observeLocus", "observeUiState", "onDestroy", "onKeyDown", "keyCode", "", "event", "Landroid/view/KeyEvent;", "onOperateClick", "view", "Landroid/view/View;", "onPause", "onProgress", "Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton;", NotificationCompat.CATEGORY_PROGRESS, "", "onResume", "onStop", "setupBottomSheet", "showCountdown", "showFinishConfirmDialog", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowFinishConfirm;", "showUploadDialog", "style", "showUploadFailed", "title", "", "message", "startLock", "updatePauseUI", "isPaused", "updateRunningGoalDisplay", "progressPercent", "avgPaceStr", "fastestPaceStr", "remainingStr", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOutdoorRunActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutdoorRunActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/OutdoorRunActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,570:1\n75#2,13:571\n1855#3,2:584\n256#4,2:586\n256#4,2:588\n256#4,2:590\n256#4,2:592\n256#4,2:594\n256#4,2:596\n256#4,2:598\n256#4,2:600\n256#4,2:602\n256#4,2:604\n256#4,2:606\n256#4,2:608\n256#4,2:610\n256#4,2:612\n254#4:615\n1#5:614\n*S KotlinDebug\n*F\n+ 1 OutdoorRunActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/OutdoorRunActivity\n*L\n60#1:571,13\n254#1:584,2\n387#1:586,2\n388#1:588,2\n390#1:590,2\n391#1:592,2\n392#1:594,2\n399#1:596,2\n400#1:598,2\n401#1:600,2\n402#1:602,2\n404#1:604,2\n506#1:606,2\n507#1:608,2\n515#1:610,2\n518#1:612,2\n564#1:615\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class OutdoorRunActivity extends BaseActivity<BaseRunFragmentBinding> implements NewRunOperateButton.OnClickListener, NewRunOperateButton.OnProgressListener {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private BaseDialog countdownDialog;

    @Nullable
    private BaseDialog gpsDialog;
    private boolean isStartPointSet;

    @Nullable
    private IRunMapControl mapControl;

    @Nullable
    private SportUploadDialog uploadDialog;

    @Nullable
    private VibratorManage vibratorManage;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @NotNull
    private final Handler countdownHandler = new Handler(Looper.getMainLooper());

    /* renamed from: metronomeManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy metronomeManager = LazyKt.lazy(new Function0<MetronomeManager>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.OutdoorRunActivity$metronomeManager$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final native MetronomeManager invoke();
    });

    @NotNull
    private final MetronomeAutoStopManager autoStopManager = MetronomeAutoStopManager.INSTANCE.getInstance();

    /* renamed from: voiceManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy voiceManager = LazyKt.lazy(new Function0<VoiceManager>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.OutdoorRunActivity$voiceManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final VoiceManager invoke() {
            return VoiceManager.INSTANCE.getInstance(OutdoorRunActivity.this);
        }
    });

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/OutdoorRunActivity$Companion;", "", "()V", "start", "", "activity", "Landroid/app/Activity;", "startPoint", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity);

        public final native void start(@NotNull Activity activity, @NotNull String startPoint);

        private Companion() {
        }
    }

    public OutdoorRunActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(OutdoorRunViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.OutdoorRunActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return ComponentActivity.this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.OutdoorRunActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                return ComponentActivity.this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.OutdoorRunActivity$special$$inlined$viewModels$default$3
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
    public final native void checkGPS();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void dismissUploadDialog();

    /* JADX INFO: Access modifiers changed from: private */
    public final native MetronomeManager getMetronomeManager();

    /* JADX INFO: Access modifiers changed from: private */
    public final native OutdoorRunViewModel getViewModel();

    /* JADX INFO: Access modifiers changed from: private */
    public final native VoiceManager getVoiceManager();

    private final native void hideOutdoorUnusedViews();

    private final native void observeEvents();

    private final native void observeLocus();

    private final native void observeUiState();

    private final native void setupBottomSheet();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void showCountdown();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showCountdown$lambda$2(OutdoorRunActivity outdoorRunActivity);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void showFinishConfirmDialog(RunEvent.ShowFinishConfirm event);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void showUploadDialog(int style);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showUploadDialog$lambda$3(OutdoorRunActivity outdoorRunActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showUploadDialog$lambda$4(OutdoorRunActivity outdoorRunActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void showUploadFailed(String title, String message);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void startLock();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void updatePauseUI(boolean isPaused);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void updateRunningGoalDisplay(int progressPercent, String avgPaceStr, String fastestPaceStr, String remainingStr);

    public static /* synthetic */ void updateRunningGoalDisplay$default(OutdoorRunActivity outdoorRunActivity, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        outdoorRunActivity.updateRunningGoalDisplay(i, str, str2, str3);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView(@Nullable Bundle savedInstanceState);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public native boolean onKeyDown(int keyCode, @Nullable KeyEvent event);

    @Override // com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.OnClickListener
    public native void onOperateClick(@Nullable View view);

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onPause();

    @Override // com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.OnProgressListener
    public native void onProgress(@Nullable NewRunOperateButton view, float progress);

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onResume();

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onStop();
}
