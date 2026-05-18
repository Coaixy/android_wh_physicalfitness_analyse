package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.umeng.analytics.pro.bm;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.databinding.BaseRunFragmentBinding;
import com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeAutoStopManager;
import com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeManager;
import com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.RunEvent;
import com.zjwh.android_wh_physicalfitness.othe.VibratorManage;
import com.zjwh.android_wh_physicalfitness.utils.music.VoiceManager;
import com.zjwh.android_wh_physicalfitness.view.dialog.SportUploadDialog;
import com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton;
import com.zjwh.sw.map.entity.SWLatLng;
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

@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 Q2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001QB\u0005¢\u0006\u0002\u0010\u0005J\b\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020(H\u0002J\b\u0010*\u001a\u00020(H\u0002J\u0010\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020-H\u0002J\b\u0010.\u001a\u00020(H\u0014J\b\u0010/\u001a\u00020(H\u0014J\u0012\u0010/\u001a\u00020(2\b\u00100\u001a\u0004\u0018\u000101H\u0016J\b\u00102\u001a\u00020(H\u0002J\b\u00103\u001a\u00020(H\u0002J\b\u00104\u001a\u00020(H\u0002J\b\u00105\u001a\u00020(H\u0014J\u0012\u00106\u001a\u00020(2\b\u00107\u001a\u0004\u0018\u000108H\u0016J\b\u00109\u001a\u00020(H\u0014J\u001a\u0010:\u001a\u00020(2\b\u00107\u001a\u0004\u0018\u00010;2\u0006\u0010<\u001a\u00020=H\u0016J\b\u0010>\u001a\u00020(H\u0014J\b\u0010?\u001a\u00020(H\u0014J\u0012\u0010@\u001a\u00020(2\b\u0010A\u001a\u0004\u0018\u00010BH\u0002J\b\u0010C\u001a\u00020(H\u0002J\b\u0010D\u001a\u00020(H\u0002J\b\u0010E\u001a\u00020(H\u0002J\u0010\u0010F\u001a\u00020(2\u0006\u0010,\u001a\u00020GH\u0002J\u0010\u0010H\u001a\u00020(2\u0006\u0010I\u001a\u00020\u0018H\u0002J\u0018\u0010J\u001a\u00020(2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020LH\u0002J\b\u0010N\u001a\u00020(H\u0002J\u0010\u0010O\u001a\u00020(2\u0006\u0010P\u001a\u00020\u000eH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0016\u001a\u0004\b\u001f\u0010 R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b$\u0010%¨\u0006R"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/CreditRunActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/BaseRunFragmentBinding;", "Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton$OnClickListener;", "Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton$OnProgressListener;", "()V", "autoStopManager", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeAutoStopManager;", "countdownDialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "countdownHandler", "Landroid/os/Handler;", "gpsDialog", "isStartPointSet", "", "mapControl", "Lcom/zjwh/sw/map/interfaces/IRunMapControl;", "metronomeManager", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeManager;", "getMetronomeManager", "()Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeManager;", "metronomeManager$delegate", "Lkotlin/Lazy;", "passCount", "", "uploadDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/SportUploadDialog;", "vibratorManage", "Lcom/zjwh/android_wh_physicalfitness/othe/VibratorManage;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/credit/CreditRunViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/sport/credit/CreditRunViewModel;", "viewModel$delegate", "voiceManager", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceManager;", "getVoiceManager", "()Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceManager;", "voiceManager$delegate", "checkGPS", "", "dismissUploadDialog", "drawGeoFence", "handlePassFivePoint", "event", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$PassFivePoint;", a.c, "initView", "savedInstanceState", "Landroid/os/Bundle;", "observeEvents", "observeLocus", "observeUiState", "onDestroy", "onOperateClick", "view", "Landroid/view/View;", "onPause", "onProgress", "Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton;", NotificationCompat.CATEGORY_PROGRESS, "", "onResume", "onStop", "setFivePointOnMap", "curLocation", "Lcom/zjwh/sw/map/entity/SWLatLng;", "setupBottomSheet", "setupCreditRunViews", "showCountdown", "showFinishConfirmDialog", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowFinishConfirm;", "showUploadDialog", "style", "showUploadFailed", "title", "", "message", "startLock", "updatePauseUI", "isPaused", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreditRunActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreditRunActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/CreditRunActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,637:1\n75#2,13:638\n1549#3:651\n1620#3,3:652\n1549#3:661\n1620#3,3:662\n1855#3,2:665\n256#4,2:655\n256#4,2:657\n256#4,2:659\n256#4,2:668\n256#4,2:670\n256#4,2:672\n256#4,2:674\n256#4,2:676\n256#4,2:678\n256#4,2:680\n256#4,2:682\n256#4,2:684\n256#4,2:686\n256#4,2:688\n256#4,2:690\n256#4,2:692\n256#4,2:694\n256#4,2:696\n256#4,2:698\n256#4,2:700\n1#5:667\n*S KotlinDebug\n*F\n+ 1 CreditRunActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/CreditRunActivity\n*L\n66#1:638,13\n297#1:651\n297#1:652,3\n327#1:661\n327#1:662,3\n333#1:665,2\n314#1:655,2\n315#1:657,2\n317#1:659,2\n453#1:668,2\n473#1:670,2\n474#1:672,2\n476#1:674,2\n477#1:676,2\n478#1:678,2\n479#1:680,2\n480#1:682,2\n484#1:684,2\n485#1:686,2\n486#1:688,2\n487#1:690,2\n489#1:692,2\n490#1:694,2\n491#1:696,2\n586#1:698,2\n594#1:700,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CreditRunActivity extends BaseActivity<BaseRunFragmentBinding> implements NewRunOperateButton.OnClickListener, NewRunOperateButton.OnProgressListener {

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
    private int passCount;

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
    private final Lazy metronomeManager = LazyKt.lazy(new Function0<MetronomeManager>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunActivity$metronomeManager$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final native MetronomeManager invoke();
    });

    @NotNull
    private final MetronomeAutoStopManager autoStopManager = MetronomeAutoStopManager.INSTANCE.getInstance();

    /* renamed from: voiceManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy voiceManager = LazyKt.lazy(new Function0<VoiceManager>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunActivity$voiceManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final VoiceManager invoke() {
            return VoiceManager.INSTANCE.getInstance(CreditRunActivity.this);
        }
    });

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J<\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJF\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J<\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ<\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/CreditRunActivity$Companion;", "", "()V", "start", "", "activity", "Landroid/app/Activity;", "runes", "", "startPoint", "fivePoints", "distance", "", MyKey.Sel_MinRunTime, bm.bw, "startEnd", "startSequence", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final native void start(Activity activity, String startPoint, String fivePoints, String runes, int policy, int distance, int minRunTime);

        public final native void start(@NotNull Activity activity, @Nullable String runes, @Nullable String startPoint, @Nullable String fivePoints, int distance, int minRunTime);

        public final native void startEnd(@NotNull Activity activity, @Nullable String runes, @Nullable String startPoint, @Nullable String fivePoints, int distance, int minRunTime);

        public final native void startSequence(@NotNull Activity activity, @Nullable String runes, @Nullable String startPoint, @Nullable String fivePoints, int distance, int minRunTime);

        private Companion() {
        }
    }

    public CreditRunActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(CreditRunViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return ComponentActivity.this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                return ComponentActivity.this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunActivity$special$$inlined$viewModels$default$3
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
    public final native void drawGeoFence();

    /* JADX INFO: Access modifiers changed from: private */
    public final native MetronomeManager getMetronomeManager();

    /* JADX INFO: Access modifiers changed from: private */
    public final native CreditRunViewModel getViewModel();

    /* JADX INFO: Access modifiers changed from: private */
    public final native VoiceManager getVoiceManager();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void handlePassFivePoint(RunEvent.PassFivePoint event);

    private final native void observeEvents();

    private final native void observeLocus();

    private final native void observeUiState();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setFivePointOnMap(SWLatLng curLocation);

    private final native void setupBottomSheet();

    private final native void setupCreditRunViews();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void showCountdown();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showCountdown$lambda$6(CreditRunActivity creditRunActivity);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void showFinishConfirmDialog(RunEvent.ShowFinishConfirm event);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void showUploadDialog(int style);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showUploadDialog$lambda$7(CreditRunActivity creditRunActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showUploadDialog$lambda$8(CreditRunActivity creditRunActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void showUploadFailed(String title, String message);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void startLock();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void updatePauseUI(boolean isPaused);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView(@Nullable Bundle savedInstanceState);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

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
