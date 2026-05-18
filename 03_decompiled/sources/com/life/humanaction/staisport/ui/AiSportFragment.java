package com.life.humanaction.staisport.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.life.humanaction.staisport.R;
import com.life.humanaction.staisport.databinding.StAiLayoutCameraWorkingBinding;
import com.life.humanaction.staisport.databinding.TtFragmentAiSportBinding;
import com.life.humanaction.staisport.entity.AiSportSealed;
import com.life.humanaction.staisport.interfaces.ISportCallback;
import com.life.humanaction.staisport.interfaces.ISportFragmentCallback;
import com.life.humanaction.staisport.ui.AiSportFragment;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import com.life.humanaction.staisport.utils.AiSportUtils;
import com.life.humanaction.staisport.utils.STLicenseUtils;
import com.life.humanaction.staisport.utils.audio.AudioHelp;
import com.life.humanaction.staisport.utils.camera.CameraHelp;
import com.life.humanaction.staisport.utils.camera.standard.CameraHelpStandard;
import com.life.humanaction.staisport.utils.sensor.SensorHelp;
import com.life.humanaction.staisport.viewmodel.AiSportViewModel;
import com.life.humanaction.staisport.wigth.DrawView;
import com.life.humanaction.staisport.wigth.ExitAndCompleteSportDialog;
import com.life.humanaction.staisport.wigth.ExitSportDialog;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \\2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\\B\u0005¢\u0006\u0002\u0010\u0004J\r\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0002\u0010.J\b\u0010/\u001a\u000200H\u0002J\b\u00101\u001a\u000200H\u0002J\b\u00102\u001a\u000200H\u0002J\b\u00103\u001a\u000200H\u0002J\b\u00104\u001a\u000200H\u0002J\b\u00105\u001a\u000200H\u0002J \u00106\u001a\u0002002\u0006\u00107\u001a\u00020\u00182\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u001bH\u0016J\u0012\u0010;\u001a\u0002002\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J$\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010C2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016JF\u0010F\u001a\u0002002\u0006\u0010G\u001a\u00020\u001b2\b\u0010H\u001a\u0004\u0018\u00010=2\u0006\u0010I\u001a\u00020\u001b2\"\u0010J\u001a\u001e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u001aj\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b`\u001cH\u0016J\u0010\u0010K\u001a\u0002002\u0006\u0010L\u001a\u00020\u0018H\u0016J\b\u0010M\u001a\u000200H\u0016J\u0018\u0010N\u001a\u0002002\u0006\u0010O\u001a\u00020\u001b2\u0006\u0010P\u001a\u00020\u0006H\u0016J\b\u0010Q\u001a\u000200H\u0016J\u0010\u0010R\u001a\u0002002\u0006\u0010S\u001a\u00020\u0018H\u0016J\u001a\u0010T\u001a\u0002002\u0006\u0010U\u001a\u00020?2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\u0010\u0010V\u001a\u0002002\u0006\u0010W\u001a\u00020XH\u0002J\b\u0010Y\u001a\u000200H\u0002J\b\u0010Z\u001a\u000200H\u0002J\b\u0010[\u001a\u000200H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\u0019\u001a\"\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aj\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010!\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b*\u0010+¨\u0006]"}, d2 = {"Lcom/life/humanaction/staisport/ui/AiSportFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/life/humanaction/staisport/interfaces/ISportCallback;", "Lcom/life/humanaction/staisport/utils/sensor/SensorHelp$ISensorCallback;", "()V", "angleTime", "", "audioHelp", "Lcom/life/humanaction/staisport/utils/audio/AudioHelp;", "binding", "Lcom/life/humanaction/staisport/databinding/TtFragmentAiSportBinding;", "cameraHelp", "Lcom/life/humanaction/staisport/utils/camera/standard/CameraHelpStandard;", "exitAndCompleteSportDialog", "Lcom/life/humanaction/staisport/wigth/ExitAndCompleteSportDialog;", "exitDialog", "Lcom/life/humanaction/staisport/wigth/ExitSportDialog;", "fragmentCallback", "Lcom/life/humanaction/staisport/interfaces/ISportFragmentCallback;", "getFragmentCallback", "()Lcom/life/humanaction/staisport/interfaces/ISportFragmentCallback;", "setFragmentCallback", "(Lcom/life/humanaction/staisport/interfaces/ISportFragmentCallback;)V", "isCompilerAndExit", "", "isDrawViewMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "isExit", "()Z", "isExit$delegate", "Lkotlin/Lazy;", "isFeet", "isHands", "isNewCode", "prepareSuccess", "sensorHelp", "Lcom/life/humanaction/staisport/utils/sensor/SensorHelp;", "time5", "viewModel", "Lcom/life/humanaction/staisport/viewmodel/AiSportViewModel;", "getViewModel", "()Lcom/life/humanaction/staisport/viewmodel/AiSportViewModel;", "viewModel$delegate", "historyScore", "()Ljava/lang/Long;", "initAudioHelp", "", "initCameraHelp", "initListener", "initSensorHelp", "initView", "injectBackPressedEvent", "onAngleCalibrateSensorCallback", "isSuccess", "percent", "", "arrowStatus", "onAverage", "average", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onFeedBack", "code", "debugMsg", "codeType", "hashMap", "onMonitorIn", "isMonitorIn", "onReady", "onRespond", "value", "timestamp", "onResume", "onShakeSensorCallback", "isShake", "onViewCreated", "view", "resetFeedbackRemind", "feedType", "Lcom/life/humanaction/staisport/viewmodel/AiSportViewModel$FeedRemindType;", "showExitAndCompleteSportDialog", "showExitTipsDialog", "subscribeUI", "Companion", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAiSportFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiSportFragment.kt\ncom/life/humanaction/staisport/ui/AiSportFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,489:1\n56#2,3:490\n294#3:493\n252#3:494\n*S KotlinDebug\n*F\n+ 1 AiSportFragment.kt\ncom/life/humanaction/staisport/ui/AiSportFragment\n*L\n42#1:490,3\n193#1:493\n193#1:494\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AiSportFragment extends Fragment implements ISportCallback, SensorHelp.ISensorCallback {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private long angleTime;
    private AudioHelp audioHelp;
    private TtFragmentAiSportBinding binding;
    private CameraHelpStandard cameraHelp;

    @Nullable
    private ExitAndCompleteSportDialog exitAndCompleteSportDialog;

    @Nullable
    private ExitSportDialog exitDialog;

    @Nullable
    private ISportFragmentCallback fragmentCallback;
    private boolean isCompilerAndExit;

    @Nullable
    private HashMap<Integer, Integer> isDrawViewMap;

    /* renamed from: isExit$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isExit;
    private boolean isFeet;
    private boolean isHands;
    private int isNewCode;
    private boolean prepareSuccess;
    private SensorHelp sensorHelp;
    private long time5;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"Lcom/life/humanaction/staisport/ui/AiSportFragment$Companion;", "", "()V", "newInstance", "Lcom/life/humanaction/staisport/ui/AiSportFragment;", "sportSealed", "Lcom/life/humanaction/staisport/entity/AiSportSealed;", "licenseBuffer", "", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AiSportFragment newInstance(@NotNull AiSportSealed sportSealed, @Nullable String licenseBuffer) {
            Intrinsics.checkNotNullParameter(sportSealed, "sportSealed");
            AiSportFragment aiSportFragment = new AiSportFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("sportSealed", sportSealed);
            bundle.putString("licenseBuffer", licenseBuffer);
            aiSportFragment.setArguments(bundle);
            return aiSportFragment;
        }

        private Companion() {
        }
    }

    public AiSportFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.life.humanaction.staisport.ui.AiSportFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(AiSportViewModel.class), new Function0<ViewModelStore>() { // from class: com.life.humanaction.staisport.ui.AiSportFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) Function0.this.invoke()).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, null);
        this.time5 = 5000L;
        this.isExit = LazyKt.lazy(new Function0<Boolean>() { // from class: com.life.humanaction.staisport.ui.AiSportFragment$isExit$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                AiSportViewModel viewModel;
                boolean z;
                AiSportViewModel viewModel2;
                AiSportViewModel viewModel3;
                viewModel = AiSportFragment.this.getViewModel();
                if (viewModel.getSportSealed() instanceof AiSportSealed.Count) {
                    viewModel2 = AiSportFragment.this.getViewModel();
                    if (!viewModel2.getSportSealed().getIsFree()) {
                        viewModel3 = AiSportFragment.this.getViewModel();
                        if (viewModel3.getSportSealed().getIsCompiler()) {
                            z = true;
                            return Boolean.valueOf(z);
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AiSportViewModel getViewModel() {
        return (AiSportViewModel) this.viewModel.getValue();
    }

    private final void initAudioHelp() {
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext()");
        this.audioHelp = new AudioHelp(requireContext);
        Lifecycle lifecycle = getLifecycle();
        AudioHelp audioHelp = this.audioHelp;
        AudioHelp audioHelp2 = null;
        if (audioHelp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioHelp");
            audioHelp = null;
        }
        lifecycle.addObserver(audioHelp);
        AudioHelp audioHelp3 = this.audioHelp;
        if (audioHelp3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioHelp");
        } else {
            audioHelp2 = audioHelp3;
        }
        audioHelp2.getFeedCompletionListener(new Function0<Unit>() { // from class: com.life.humanaction.staisport.ui.AiSportFragment$initAudioHelp$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                TtFragmentAiSportBinding ttFragmentAiSportBinding;
                TtFragmentAiSportBinding ttFragmentAiSportBinding2;
                HashMap<Integer, Integer> hashMap;
                AiSportFragment.this.isHands = false;
                AiSportFragment.this.isFeet = false;
                AiSportFragment.this.isDrawViewMap = new HashMap();
                ttFragmentAiSportBinding = AiSportFragment.this.binding;
                TtFragmentAiSportBinding ttFragmentAiSportBinding3 = null;
                if (ttFragmentAiSportBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    ttFragmentAiSportBinding = null;
                }
                ttFragmentAiSportBinding.feedMessageTv.setText("");
                ttFragmentAiSportBinding2 = AiSportFragment.this.binding;
                if (ttFragmentAiSportBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    ttFragmentAiSportBinding3 = ttFragmentAiSportBinding2;
                }
                DrawView drawView = ttFragmentAiSportBinding3.drawView;
                hashMap = AiSportFragment.this.isDrawViewMap;
                drawView.setHasMapColor(hashMap);
            }
        });
    }

    private final void initCameraHelp() {
        CameraHelp.Builder builder = new CameraHelp.Builder();
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext()");
        builder.setContext(requireContext);
        builder.setSportEnum(getViewModel().getSportSealed().getSportEnum());
        TtFragmentAiSportBinding ttFragmentAiSportBinding = this.binding;
        CameraHelpStandard cameraHelpStandard = null;
        if (ttFragmentAiSportBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding = null;
        }
        PreviewView previewView = ttFragmentAiSportBinding.viewFinder;
        Intrinsics.checkNotNullExpressionValue(previewView, "binding.viewFinder");
        builder.setPreviewView(previewView);
        builder.setRecordFilePath(getViewModel().getSportSealed().getRecordFilePath());
        builder.setLandscape(getViewModel().getSportSealed().getIsLandSpace());
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "this@AiSportFragment.viewLifecycleOwner");
        builder.setLifecycleOwner(viewLifecycleOwner);
        builder.setCallBack(this);
        TtFragmentAiSportBinding ttFragmentAiSportBinding2 = this.binding;
        if (ttFragmentAiSportBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding2 = null;
        }
        builder.setDrawView(ttFragmentAiSportBinding2.drawView);
        builder.setAlgorithmType(getViewModel().getSportSealed().getAlgorithmType());
        this.cameraHelp = builder.builder();
        Lifecycle lifecycle = getLifecycle();
        CameraHelpStandard cameraHelpStandard2 = this.cameraHelp;
        if (cameraHelpStandard2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraHelp");
        } else {
            cameraHelpStandard = cameraHelpStandard2;
        }
        lifecycle.addObserver(cameraHelpStandard);
    }

    private final void initListener() {
        TtFragmentAiSportBinding ttFragmentAiSportBinding = this.binding;
        TtFragmentAiSportBinding ttFragmentAiSportBinding2 = null;
        if (ttFragmentAiSportBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding = null;
        }
        ttFragmentAiSportBinding.clPre.ivPreCamera.setOnClickListener(new View.OnClickListener() { // from class: oO000
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiSportFragment.initListener$lambda$2(AiSportFragment.this, view);
            }
        });
        TtFragmentAiSportBinding ttFragmentAiSportBinding3 = this.binding;
        if (ttFragmentAiSportBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding3 = null;
        }
        ttFragmentAiSportBinding3.clPre.ivPreExit.setOnClickListener(new View.OnClickListener() { // from class: oO000O0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiSportFragment.initListener$lambda$3(AiSportFragment.this, view);
            }
        });
        TtFragmentAiSportBinding ttFragmentAiSportBinding4 = this.binding;
        if (ttFragmentAiSportBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding4 = null;
        }
        ttFragmentAiSportBinding4.clWork.tvTime.setOnClickListener(new View.OnClickListener() { // from class: oO000O0O
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiSportFragment.initListener$lambda$4(AiSportFragment.this, view);
            }
        });
        TtFragmentAiSportBinding ttFragmentAiSportBinding5 = this.binding;
        if (ttFragmentAiSportBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding5 = null;
        }
        ttFragmentAiSportBinding5.clWork.TvCompleteAndExit.setOnClickListener(new View.OnClickListener() { // from class: oO0Ooooo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiSportFragment.initListener$lambda$5(AiSportFragment.this, view);
            }
        });
        TtFragmentAiSportBinding ttFragmentAiSportBinding6 = this.binding;
        if (ttFragmentAiSportBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding6 = null;
        }
        ttFragmentAiSportBinding6.clAngle.spiritLevel.setPrepareSuccessCallback(new Function0<Unit>() { // from class: com.life.humanaction.staisport.ui.AiSportFragment$initListener$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                boolean z;
                CameraHelpStandard cameraHelpStandard;
                CameraHelpStandard cameraHelpStandard2;
                TtFragmentAiSportBinding ttFragmentAiSportBinding7;
                TtFragmentAiSportBinding ttFragmentAiSportBinding8;
                z = AiSportFragment.this.prepareSuccess;
                if (z) {
                    return;
                }
                cameraHelpStandard = AiSportFragment.this.cameraHelp;
                TtFragmentAiSportBinding ttFragmentAiSportBinding9 = null;
                if (cameraHelpStandard == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cameraHelp");
                    cameraHelpStandard = null;
                }
                CameraHelpStandard.DefaultImpls.openCamera$default(cameraHelpStandard, null, 1, null);
                cameraHelpStandard2 = AiSportFragment.this.cameraHelp;
                if (cameraHelpStandard2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cameraHelp");
                    cameraHelpStandard2 = null;
                }
                ((CameraHelp) cameraHelpStandard2).angleCalibrateSuccess();
                AiSportFragment.this.prepareSuccess = true;
                ttFragmentAiSportBinding7 = AiSportFragment.this.binding;
                if (ttFragmentAiSportBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    ttFragmentAiSportBinding7 = null;
                }
                ttFragmentAiSportBinding7.clAngle.getRoot().setVisibility(8);
                ttFragmentAiSportBinding8 = AiSportFragment.this.binding;
                if (ttFragmentAiSportBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    ttFragmentAiSportBinding9 = ttFragmentAiSportBinding8;
                }
                ttFragmentAiSportBinding9.clPre.getRoot().setVisibility(0);
            }
        });
        TtFragmentAiSportBinding ttFragmentAiSportBinding7 = this.binding;
        if (ttFragmentAiSportBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            ttFragmentAiSportBinding2 = ttFragmentAiSportBinding7;
        }
        ttFragmentAiSportBinding2.clAngle.angleSkip.setOnClickListener(new View.OnClickListener() { // from class: oO0o0o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiSportFragment.initListener$lambda$6(AiSportFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$2(AiSportFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CameraHelpStandard cameraHelpStandard = this$0.cameraHelp;
        if (cameraHelpStandard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraHelp");
            cameraHelpStandard = null;
        }
        cameraHelpStandard.changeCamera();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$3(AiSportFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ISportFragmentCallback iSportFragmentCallback = this$0.fragmentCallback;
        if (iSportFragmentCallback != null) {
            iSportFragmentCallback.onExit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$4(AiSportFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showExitTipsDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$5(AiSportFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showExitAndCompleteSportDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$6(AiSportFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        TtFragmentAiSportBinding ttFragmentAiSportBinding = this$0.binding;
        TtFragmentAiSportBinding ttFragmentAiSportBinding2 = null;
        if (ttFragmentAiSportBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding = null;
        }
        ttFragmentAiSportBinding.clAngle.spiritLevel.cancel();
        CameraHelpStandard cameraHelpStandard = this$0.cameraHelp;
        if (cameraHelpStandard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraHelp");
            cameraHelpStandard = null;
        }
        CameraHelpStandard.DefaultImpls.openCamera$default(cameraHelpStandard, null, 1, null);
        CameraHelpStandard cameraHelpStandard2 = this$0.cameraHelp;
        if (cameraHelpStandard2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraHelp");
            cameraHelpStandard2 = null;
        }
        ((CameraHelp) cameraHelpStandard2).angleCalibrateSuccess();
        this$0.prepareSuccess = true;
        TtFragmentAiSportBinding ttFragmentAiSportBinding3 = this$0.binding;
        if (ttFragmentAiSportBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding3 = null;
        }
        ttFragmentAiSportBinding3.clAngle.getRoot().setVisibility(8);
        TtFragmentAiSportBinding ttFragmentAiSportBinding4 = this$0.binding;
        if (ttFragmentAiSportBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            ttFragmentAiSportBinding2 = ttFragmentAiSportBinding4;
        }
        ttFragmentAiSportBinding2.clPre.getRoot().setVisibility(0);
    }

    private final void initSensorHelp() {
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext()");
        SensorHelp sensorHelp = new SensorHelp(requireContext);
        this.sensorHelp = sensorHelp;
        sensorHelp.registerServer();
        SensorHelp sensorHelp2 = this.sensorHelp;
        SensorHelp sensorHelp3 = null;
        if (sensorHelp2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorHelp");
            sensorHelp2 = null;
        }
        sensorHelp2.setSensorCallback(this);
        Lifecycle lifecycle = getLifecycle();
        SensorHelp sensorHelp4 = this.sensorHelp;
        if (sensorHelp4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorHelp");
        } else {
            sensorHelp3 = sensorHelp4;
        }
        lifecycle.addObserver(sensorHelp3);
    }

    private final void initView() {
        TtFragmentAiSportBinding ttFragmentAiSportBinding = this.binding;
        TtFragmentAiSportBinding ttFragmentAiSportBinding2 = null;
        if (ttFragmentAiSportBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding = null;
        }
        ttFragmentAiSportBinding.clPre.ivPreFrame.setImageResource(getViewModel().getSportSealed().getReadyFrame());
        RequestBuilder<GifDrawable> load = Glide.with(requireContext()).asGif().load(Integer.valueOf(getViewModel().getSportSealed().getIsLandSpace() ? R.drawable.ai_arrow_gf_land : R.drawable.ai_arrow_gf));
        TtFragmentAiSportBinding ttFragmentAiSportBinding3 = this.binding;
        if (ttFragmentAiSportBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding3 = null;
        }
        load.into(ttFragmentAiSportBinding3.clAngle.imageView);
        TtFragmentAiSportBinding ttFragmentAiSportBinding4 = this.binding;
        if (ttFragmentAiSportBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding4 = null;
        }
        ttFragmentAiSportBinding4.clWork.TvCompleteAndExit.setVisibility(isExit() ? 0 : 8);
        TtFragmentAiSportBinding ttFragmentAiSportBinding5 = this.binding;
        if (ttFragmentAiSportBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding5 = null;
        }
        StAiLayoutCameraWorkingBinding stAiLayoutCameraWorkingBinding = ttFragmentAiSportBinding5.clWork;
        AiSportSealed sportSealed = getViewModel().getSportSealed();
        if (sportSealed instanceof AiSportSealed.Count) {
            if (!sportSealed.getIsFree()) {
                stAiLayoutCameraWorkingBinding.tvEffectiveTime.setVisibility(8);
                stAiLayoutCameraWorkingBinding.tvTarget.setVisibility(0);
                stAiLayoutCameraWorkingBinding.tvTarget.setText(getResources().getString(R.string.tt_ai_target) + ':' + ((AiSportSealed.Count) sportSealed).getTargetCount());
            }
            stAiLayoutCameraWorkingBinding.tvScore.setText("0");
            stAiLayoutCameraWorkingBinding.tvScore.setTextSize(60.0f);
        } else if (sportSealed instanceof AiSportSealed.Timer) {
            if (((AiSportSealed.Timer) sportSealed).isOnlyTime()) {
                stAiLayoutCameraWorkingBinding.tvEffectiveTime.setVisibility(0);
                stAiLayoutCameraWorkingBinding.tvTarget.setVisibility(8);
                stAiLayoutCameraWorkingBinding.tvScore.setText("00:00");
                stAiLayoutCameraWorkingBinding.tvScore.setTextSize(36.0f);
                TtFragmentAiSportBinding ttFragmentAiSportBinding6 = this.binding;
                if (ttFragmentAiSportBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    ttFragmentAiSportBinding6 = null;
                }
                ttFragmentAiSportBinding6.clWork.tvScore.setScaleAnimate(false);
            } else {
                stAiLayoutCameraWorkingBinding.tvScore.setText("0");
                stAiLayoutCameraWorkingBinding.tvScore.setTextSize(60.0f);
            }
        }
        TtFragmentAiSportBinding ttFragmentAiSportBinding7 = this.binding;
        if (ttFragmentAiSportBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding7 = null;
        }
        ttFragmentAiSportBinding7.clPre.ivPreCamera.setVisibility(AiSportUtils.INSTANCE.isSupportBackCamera(getViewModel().getSportSealed().getSportEnum()) ? 0 : 8);
        TtFragmentAiSportBinding ttFragmentAiSportBinding8 = this.binding;
        if (ttFragmentAiSportBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            ttFragmentAiSportBinding2 = ttFragmentAiSportBinding8;
        }
        ttFragmentAiSportBinding2.clAngle.angleExit.setOnClickListener(new View.OnClickListener() { // from class: o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiSportFragment.initView$lambda$13(AiSportFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$13(AiSportFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ISportFragmentCallback iSportFragmentCallback = this$0.fragmentCallback;
        if (iSportFragmentCallback != null) {
            iSportFragmentCallback.onExit();
        }
    }

    private final void injectBackPressedEvent() {
        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(), new OnBackPressedCallback() { // from class: com.life.humanaction.staisport.ui.AiSportFragment$injectBackPressedEvent$1
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                TtFragmentAiSportBinding ttFragmentAiSportBinding;
                ttFragmentAiSportBinding = AiSportFragment.this.binding;
                if (ttFragmentAiSportBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    ttFragmentAiSportBinding = null;
                }
                ConstraintLayout root = ttFragmentAiSportBinding.clPre.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "binding.clPre.root");
                if (root.getVisibility() == 8) {
                    AiSportFragment.this.showExitTipsDialog();
                    return;
                }
                ISportFragmentCallback fragmentCallback = AiSportFragment.this.getFragmentCallback();
                if (fragmentCallback != null) {
                    fragmentCallback.onExit();
                }
            }
        });
    }

    private final boolean isExit() {
        return ((Boolean) this.isExit.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReady$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetFeedbackRemind(AiSportViewModel.FeedRemindType feedType) {
        TtFragmentAiSportBinding ttFragmentAiSportBinding = this.binding;
        if (ttFragmentAiSportBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding = null;
        }
        TextView textView = ttFragmentAiSportBinding.clWork.tvFeedBackRemind;
        AiSportViewModel.FeedRemindType feedRemindType = (AiSportViewModel.FeedRemindType) textView.getTag();
        textView.setVisibility((feedRemindType == null || feedRemindType == feedType) ? 8 : 0);
    }

    private final void showExitAndCompleteSportDialog() {
        if (this.exitAndCompleteSportDialog == null) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext()");
            ExitAndCompleteSportDialog addLifecycleObserver = new ExitAndCompleteSportDialog(requireContext, this, getViewModel().getSportSealed().getIsLandSpace(), new Function0<Unit>() { // from class: com.life.humanaction.staisport.ui.AiSportFragment$showExitAndCompleteSportDialog$1
                {
                    super(0);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    AiSportViewModel viewModel;
                    AiSportFragment.this.isCompilerAndExit = true;
                    viewModel = AiSportFragment.this.getViewModel();
                    viewModel.completeExitSpot();
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            }).addLifecycleObserver(getViewModel());
            CameraHelpStandard cameraHelpStandard = this.cameraHelp;
            AudioHelp audioHelp = null;
            if (cameraHelpStandard == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraHelp");
                cameraHelpStandard = null;
            }
            ExitAndCompleteSportDialog addLifecycleObserver2 = addLifecycleObserver.addLifecycleObserver(cameraHelpStandard);
            SensorHelp sensorHelp = this.sensorHelp;
            if (sensorHelp == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sensorHelp");
                sensorHelp = null;
            }
            ExitAndCompleteSportDialog addLifecycleObserver3 = addLifecycleObserver2.addLifecycleObserver(sensorHelp);
            AudioHelp audioHelp2 = this.audioHelp;
            if (audioHelp2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioHelp");
            } else {
                audioHelp = audioHelp2;
            }
            this.exitAndCompleteSportDialog = addLifecycleObserver3.addLifecycleObserver(audioHelp);
        }
        ExitAndCompleteSportDialog exitAndCompleteSportDialog = this.exitAndCompleteSportDialog;
        if (exitAndCompleteSportDialog != null) {
            exitAndCompleteSportDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showExitTipsDialog() {
        if (this.exitDialog == null) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext()");
            ExitSportDialog addLifecycleObserver = new ExitSportDialog(requireContext, this, getViewModel().getSportSealed().getIsLandSpace(), getViewModel().getSportSealed().getIsCompiler() ? R.string.tt_ai_exit_tips2 : R.string.tt_ai_exit_tips, new Function0<Unit>() { // from class: com.life.humanaction.staisport.ui.AiSportFragment$showExitTipsDialog$1
                {
                    super(0);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    AiSportViewModel viewModel;
                    AiSportViewModel viewModel2;
                    AiSportViewModel viewModel3;
                    viewModel = AiSportFragment.this.getViewModel();
                    if (viewModel.getSportSealed().getIsCompiler()) {
                        ISportFragmentCallback fragmentCallback = AiSportFragment.this.getFragmentCallback();
                        if (fragmentCallback != null) {
                            fragmentCallback.onExit();
                            return;
                        }
                        return;
                    }
                    viewModel2 = AiSportFragment.this.getViewModel();
                    if (viewModel2.getIsSave()) {
                        viewModel3 = AiSportFragment.this.getViewModel();
                        viewModel3.completeSport();
                    } else {
                        ISportFragmentCallback fragmentCallback2 = AiSportFragment.this.getFragmentCallback();
                        if (fragmentCallback2 != null) {
                            fragmentCallback2.onExit();
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            }).addLifecycleObserver(getViewModel());
            CameraHelpStandard cameraHelpStandard = this.cameraHelp;
            AudioHelp audioHelp = null;
            if (cameraHelpStandard == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraHelp");
                cameraHelpStandard = null;
            }
            ExitSportDialog addLifecycleObserver2 = addLifecycleObserver.addLifecycleObserver(cameraHelpStandard);
            SensorHelp sensorHelp = this.sensorHelp;
            if (sensorHelp == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sensorHelp");
                sensorHelp = null;
            }
            ExitSportDialog addLifecycleObserver3 = addLifecycleObserver2.addLifecycleObserver(sensorHelp);
            AudioHelp audioHelp2 = this.audioHelp;
            if (audioHelp2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioHelp");
            } else {
                audioHelp = audioHelp2;
            }
            this.exitDialog = addLifecycleObserver3.addLifecycleObserver(audioHelp);
        }
        ExitSportDialog exitSportDialog = this.exitDialog;
        if (exitSportDialog != null) {
            exitSportDialog.show();
        }
    }

    private final void subscribeUI() {
        LiveData<Boolean> startLive = getViewModel().getStartLive();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.life.humanaction.staisport.ui.AiSportFragment$subscribeUI$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                TtFragmentAiSportBinding ttFragmentAiSportBinding;
                TtFragmentAiSportBinding ttFragmentAiSportBinding2;
                AiSportViewModel viewModel;
                CameraHelpStandard cameraHelpStandard;
                CameraHelpStandard cameraHelpStandard2;
                AudioHelp audioHelp;
                AiSportViewModel viewModel2;
                ttFragmentAiSportBinding = AiSportFragment.this.binding;
                AudioHelp audioHelp2 = null;
                if (ttFragmentAiSportBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    ttFragmentAiSportBinding = null;
                }
                ttFragmentAiSportBinding.clPre.getRoot().setVisibility(8);
                ttFragmentAiSportBinding2 = AiSportFragment.this.binding;
                if (ttFragmentAiSportBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    ttFragmentAiSportBinding2 = null;
                }
                ttFragmentAiSportBinding2.clWork.getRoot().setVisibility(0);
                viewModel = AiSportFragment.this.getViewModel();
                viewModel.startTimer();
                cameraHelpStandard = AiSportFragment.this.cameraHelp;
                if (cameraHelpStandard == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cameraHelp");
                    cameraHelpStandard = null;
                }
                cameraHelpStandard.start();
                cameraHelpStandard2 = AiSportFragment.this.cameraHelp;
                if (cameraHelpStandard2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cameraHelp");
                    cameraHelpStandard2 = null;
                }
                cameraHelpStandard2.isShowDrawView(true);
                audioHelp = AiSportFragment.this.audioHelp;
                if (audioHelp == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioHelp");
                } else {
                    audioHelp2 = audioHelp;
                }
                viewModel2 = AiSportFragment.this.getViewModel();
                audioHelp2.playBgm(viewModel2.getSportSealed().getSportEnum());
            }
        };
        startLive.observe(viewLifecycleOwner, new Observer() { // from class: ooo0Oo0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiSportFragment.subscribeUI$lambda$7(Function1.this, obj);
            }
        });
        LiveData<AiSportViewModel.TimerLiveEntity> timerLive = getViewModel().getTimerLive();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final Function1<AiSportViewModel.TimerLiveEntity, Unit> function12 = new Function1<AiSportViewModel.TimerLiveEntity, Unit>() { // from class: com.life.humanaction.staisport.ui.AiSportFragment$subscribeUI$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AiSportViewModel.TimerLiveEntity timerLiveEntity) {
                invoke2(timerLiveEntity);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AiSportViewModel.TimerLiveEntity timerLiveEntity) {
                TtFragmentAiSportBinding ttFragmentAiSportBinding;
                AudioHelp audioHelp;
                AiSportViewModel viewModel;
                AiSportViewModel viewModel2;
                ISportFragmentCallback fragmentCallback = AiSportFragment.this.getFragmentCallback();
                if (fragmentCallback != null) {
                    long timestamp = timerLiveEntity.getTimestamp();
                    viewModel2 = AiSportFragment.this.getViewModel();
                    fragmentCallback.onScoreChange(timestamp, viewModel2.getCompleteSportSealed().getScore());
                }
                ttFragmentAiSportBinding = AiSportFragment.this.binding;
                AudioHelp audioHelp2 = null;
                if (ttFragmentAiSportBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    ttFragmentAiSportBinding = null;
                }
                ttFragmentAiSportBinding.clWork.tvTime.setText(timerLiveEntity.getValue());
                audioHelp = AiSportFragment.this.audioHelp;
                if (audioHelp == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioHelp");
                } else {
                    audioHelp2 = audioHelp;
                }
                long sportTime = timerLiveEntity.getSportTime();
                viewModel = AiSportFragment.this.getViewModel();
                audioHelp2.updateTimer(sportTime, viewModel.getSportSealed());
            }
        };
        timerLive.observe(viewLifecycleOwner2, new Observer() { // from class: oO00000o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiSportFragment.subscribeUI$lambda$8(Function1.this, obj);
            }
        });
        LiveData<AiSportViewModel.ScoreLiveEntity> scoreLive = getViewModel().getScoreLive();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final Function1<AiSportViewModel.ScoreLiveEntity, Unit> function13 = new Function1<AiSportViewModel.ScoreLiveEntity, Unit>() { // from class: com.life.humanaction.staisport.ui.AiSportFragment$subscribeUI$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AiSportViewModel.ScoreLiveEntity scoreLiveEntity) {
                invoke2(scoreLiveEntity);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AiSportViewModel.ScoreLiveEntity scoreLiveEntity) {
                AiSportViewModel viewModel;
                TtFragmentAiSportBinding ttFragmentAiSportBinding;
                AiSportViewModel viewModel2;
                TtFragmentAiSportBinding ttFragmentAiSportBinding2;
                TtFragmentAiSportBinding ttFragmentAiSportBinding3;
                AudioHelp audioHelp;
                AiSportViewModel viewModel3;
                TtFragmentAiSportBinding ttFragmentAiSportBinding4;
                TtFragmentAiSportBinding ttFragmentAiSportBinding5;
                viewModel = AiSportFragment.this.getViewModel();
                boolean isOnlyTimeSport = viewModel.getSportSealed().isOnlyTimeSport();
                ttFragmentAiSportBinding = AiSportFragment.this.binding;
                AudioHelp audioHelp2 = null;
                if (ttFragmentAiSportBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    ttFragmentAiSportBinding = null;
                }
                ttFragmentAiSportBinding.clWork.tvScore.setText(scoreLiveEntity.getValue());
                viewModel2 = AiSportFragment.this.getViewModel();
                viewModel2.setSave(true);
                if (isOnlyTimeSport) {
                    ttFragmentAiSportBinding4 = AiSportFragment.this.binding;
                    if (ttFragmentAiSportBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        ttFragmentAiSportBinding4 = null;
                    }
                    TextView textView = ttFragmentAiSportBinding4.clWork.tvChangeValue;
                    StringBuilder sb = new StringBuilder();
                    sb.append('+');
                    sb.append(scoreLiveEntity.getDifference() / 1000);
                    textView.setText(sb.toString());
                    ttFragmentAiSportBinding5 = AiSportFragment.this.binding;
                    if (ttFragmentAiSportBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        ttFragmentAiSportBinding5 = null;
                    }
                    TextView textView2 = ttFragmentAiSportBinding5.clWork.tvChangeValue;
                    Intrinsics.checkNotNullExpressionValue(textView2, "binding.clWork.tvChangeValue");
                    AiSDKExtKt.translationAnimate(textView2);
                } else {
                    ttFragmentAiSportBinding2 = AiSportFragment.this.binding;
                    if (ttFragmentAiSportBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        ttFragmentAiSportBinding2 = null;
                    }
                    View view = ttFragmentAiSportBinding2.clWork.vAnimation;
                    Intrinsics.checkNotNullExpressionValue(view, "binding.clWork.vAnimation");
                    AiSDKExtKt.alphaAnimate(view, 0.0f, 1.0f);
                    int parseInt = Integer.parseInt(scoreLiveEntity.getValue());
                    int i = (parseInt < 0 || parseInt >= 51) ? (51 > parseInt || parseInt >= 100) ? (100 > parseInt || parseInt >= 200) ? 4 : 3 : 2 : 1;
                    ttFragmentAiSportBinding3 = AiSportFragment.this.binding;
                    if (ttFragmentAiSportBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        ttFragmentAiSportBinding3 = null;
                    }
                    ttFragmentAiSportBinding3.clWork.scoreBg.setColor(i);
                }
                audioHelp = AiSportFragment.this.audioHelp;
                if (audioHelp == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioHelp");
                } else {
                    audioHelp2 = audioHelp;
                }
                long score = scoreLiveEntity.getScore();
                viewModel3 = AiSportFragment.this.getViewModel();
                audioHelp2.updateScore(score, viewModel3.getSportSealed());
            }
        };
        scoreLive.observe(viewLifecycleOwner3, new Observer() { // from class: oO0000O
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiSportFragment.subscribeUI$lambda$9(Function1.this, obj);
            }
        });
        LiveData<AiSportSealed> completeLive = getViewModel().getCompleteLive();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        final Function1<AiSportSealed, Unit> function14 = new Function1<AiSportSealed, Unit>() { // from class: com.life.humanaction.staisport.ui.AiSportFragment$subscribeUI$4

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "com.life.humanaction.staisport.ui.AiSportFragment$subscribeUI$4$1", f = "AiSportFragment.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_RES_HEADERS, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_START_TIME}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.life.humanaction.staisport.ui.AiSportFragment$subscribeUI$4$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ AiSportFragment this$0;

                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "com.life.humanaction.staisport.ui.AiSportFragment$subscribeUI$4$1$1", f = "AiSportFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.life.humanaction.staisport.ui.AiSportFragment$subscribeUI$4$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C08211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    int label;
                    final /* synthetic */ AiSportFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C08211(AiSportFragment aiSportFragment, Continuation<? super C08211> continuation) {
                        super(2, continuation);
                        this.this$0 = aiSportFragment;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new C08211(this.this$0, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        boolean z;
                        AiSportViewModel viewModel;
                        AiSportViewModel viewModel2;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        z = this.this$0.isCompilerAndExit;
                        if (z) {
                            ISportFragmentCallback fragmentCallback = this.this$0.getFragmentCallback();
                            if (fragmentCallback != null) {
                                viewModel2 = this.this$0.getViewModel();
                                fragmentCallback.onAdvanceExit(viewModel2.getSportSealed());
                            }
                        } else {
                            ISportFragmentCallback fragmentCallback2 = this.this$0.getFragmentCallback();
                            if (fragmentCallback2 != null) {
                                viewModel = this.this$0.getViewModel();
                                fragmentCallback2.onComplete(viewModel.getSportSealed());
                            }
                        }
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                        return ((C08211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(AiSportFragment aiSportFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = aiSportFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        if (DelayKt.delay(500L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    C08211 c08211 = new C08211(this.this$0, null);
                    this.label = 2;
                    if (BuildersKt.withContext(main, c08211, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AiSportSealed aiSportSealed) {
                invoke2(aiSportSealed);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AiSportSealed aiSportSealed) {
                CameraHelpStandard cameraHelpStandard;
                SensorHelp sensorHelp;
                AudioHelp audioHelp;
                cameraHelpStandard = AiSportFragment.this.cameraHelp;
                if (cameraHelpStandard == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cameraHelp");
                    cameraHelpStandard = null;
                }
                cameraHelpStandard.complete();
                sensorHelp = AiSportFragment.this.sensorHelp;
                if (sensorHelp == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sensorHelp");
                    sensorHelp = null;
                }
                sensorHelp.complete();
                audioHelp = AiSportFragment.this.audioHelp;
                if (audioHelp == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioHelp");
                    audioHelp = null;
                }
                audioHelp.complete();
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(AiSportFragment.this), Dispatchers.getIO(), null, new AnonymousClass1(AiSportFragment.this, null), 2, null);
            }
        };
        completeLive.observe(viewLifecycleOwner4, new Observer() { // from class: oO0000Oo
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiSportFragment.subscribeUI$lambda$10(Function1.this, obj);
            }
        });
        LiveData<Long> timerLast10 = getViewModel().getTimerLast10();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        final Function1<Long, Unit> function15 = new Function1<Long, Unit>() { // from class: com.life.humanaction.staisport.ui.AiSportFragment$subscribeUI$5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                invoke2(l);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l) {
                TtFragmentAiSportBinding ttFragmentAiSportBinding;
                TtFragmentAiSportBinding ttFragmentAiSportBinding2;
                ttFragmentAiSportBinding = AiSportFragment.this.binding;
                TtFragmentAiSportBinding ttFragmentAiSportBinding3 = null;
                if (ttFragmentAiSportBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    ttFragmentAiSportBinding = null;
                }
                ttFragmentAiSportBinding.clWork.tvTime.setBackgroundResource(R.drawable.tt_ai_shape_sport_orange);
                ttFragmentAiSportBinding2 = AiSportFragment.this.binding;
                if (ttFragmentAiSportBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    ttFragmentAiSportBinding3 = ttFragmentAiSportBinding2;
                }
                ProgressBar progressBar = ttFragmentAiSportBinding3.clWork.processBar;
                Intrinsics.checkNotNullExpressionValue(progressBar, "binding.clWork.processBar");
                AiSDKExtKt.processAnimate(progressBar, (int) l.longValue());
            }
        };
        timerLast10.observe(viewLifecycleOwner5, new Observer() { // from class: oO0000o0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiSportFragment.subscribeUI$lambda$11(Function1.this, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeUI$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeUI$lambda$11(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeUI$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeUI$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeUI$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Nullable
    public final ISportFragmentCallback getFragmentCallback() {
        return this.fragmentCallback;
    }

    @Override // com.life.humanaction.staisport.interfaces.ISportCallback
    @NotNull
    public Long historyScore() {
        return Long.valueOf(getViewModel().getSportSealed().getHistoryScore());
    }

    @Override // com.life.humanaction.staisport.utils.sensor.AngleCalibrateSensor.AngleCalibrateSensorCallback
    public void onAngleCalibrateSensorCallback(boolean isSuccess, float percent, int arrowStatus) {
        TtFragmentAiSportBinding ttFragmentAiSportBinding = this.binding;
        AudioHelp audioHelp = null;
        if (ttFragmentAiSportBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding = null;
        }
        ttFragmentAiSportBinding.clAngle.spiritLevel.prepare(isSuccess, percent, arrowStatus);
        TtFragmentAiSportBinding ttFragmentAiSportBinding2 = this.binding;
        if (ttFragmentAiSportBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding2 = null;
        }
        ConstraintLayout root = ttFragmentAiSportBinding2.clAngle.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "binding.clAngle.root");
        if (root.getVisibility() == 8 && !isSuccess) {
            TtFragmentAiSportBinding ttFragmentAiSportBinding3 = this.binding;
            if (ttFragmentAiSportBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                ttFragmentAiSportBinding3 = null;
            }
            ConstraintLayout root2 = ttFragmentAiSportBinding3.clWork.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "binding.clWork.root");
            if (root2.getVisibility() == 0) {
                TtFragmentAiSportBinding ttFragmentAiSportBinding4 = this.binding;
                if (ttFragmentAiSportBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    ttFragmentAiSportBinding4 = null;
                }
                ttFragmentAiSportBinding4.clWork.tvFeedBackRemind.setVisibility(0);
                try {
                    TtFragmentAiSportBinding ttFragmentAiSportBinding5 = this.binding;
                    if (ttFragmentAiSportBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        ttFragmentAiSportBinding5 = null;
                    }
                    ttFragmentAiSportBinding5.clWork.tvFeedBackRemind.setText(getString(R.string.tt_ai_sport_remind04));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        if (this.prepareSuccess || Math.abs(System.currentTimeMillis() - this.angleTime) < this.time5) {
            return;
        }
        this.angleTime = System.currentTimeMillis();
        AudioHelp audioHelp2 = this.audioHelp;
        if (audioHelp2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioHelp");
        } else {
            audioHelp = audioHelp2;
        }
        audioHelp.playAngleStable();
    }

    @Override // com.life.humanaction.staisport.interfaces.ISportCallback
    public void onAverage(@Nullable String average) {
        TtFragmentAiSportBinding ttFragmentAiSportBinding = null;
        if (average == null) {
            TtFragmentAiSportBinding ttFragmentAiSportBinding2 = this.binding;
            if (ttFragmentAiSportBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                ttFragmentAiSportBinding = ttFragmentAiSportBinding2;
            }
            ttFragmentAiSportBinding.averageTv.setVisibility(8);
            return;
        }
        TtFragmentAiSportBinding ttFragmentAiSportBinding3 = this.binding;
        if (ttFragmentAiSportBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding3 = null;
        }
        ttFragmentAiSportBinding3.averageTv.setVisibility(0);
        TtFragmentAiSportBinding ttFragmentAiSportBinding4 = this.binding;
        if (ttFragmentAiSportBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            ttFragmentAiSportBinding = ttFragmentAiSportBinding4;
        }
        ttFragmentAiSportBinding.averageTv.setText(average);
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        TtFragmentAiSportBinding bind = TtFragmentAiSportBinding.bind(inflater.inflate(R.layout.tt_fragment_ai_sport, container, false));
        Intrinsics.checkNotNullExpressionValue(bind, "bind(view)");
        this.binding = bind;
        TtFragmentAiSportBinding ttFragmentAiSportBinding = null;
        if (bind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bind = null;
        }
        bind.getRoot().setKeepScreenOn(true);
        AiSportViewModel viewModel = getViewModel();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("sportSealed") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.life.humanaction.staisport.entity.AiSportSealed");
        viewModel.setSportSealed((AiSportSealed) serializable);
        AiSportViewModel viewModel2 = getViewModel();
        Bundle arguments2 = getArguments();
        viewModel2.setLicenseBuffer(arguments2 != null ? arguments2.getString("licenseBuffer") : null);
        getLifecycle().addObserver(getViewModel());
        injectBackPressedEvent();
        TtFragmentAiSportBinding ttFragmentAiSportBinding2 = this.binding;
        if (ttFragmentAiSportBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            ttFragmentAiSportBinding = ttFragmentAiSportBinding2;
        }
        ConstraintLayout root = ttFragmentAiSportBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "binding.root");
        return root;
    }

    @Override // com.life.humanaction.staisport.interfaces.ISportCallback
    public void onFeedBack(int code, @Nullable String debugMsg, int codeType, @NotNull HashMap<Integer, Integer> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "hashMap");
        AiSDKExtKt.log(debugMsg + " hashMap " + hashMap);
        this.isNewCode = codeType;
        AudioHelp audioHelp = this.audioHelp;
        TtFragmentAiSportBinding ttFragmentAiSportBinding = null;
        if (audioHelp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioHelp");
            audioHelp = null;
        }
        if (audioHelp.getFeedIsPlay()) {
            if (this.isDrawViewMap != null) {
                TtFragmentAiSportBinding ttFragmentAiSportBinding2 = this.binding;
                if (ttFragmentAiSportBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    ttFragmentAiSportBinding2 = null;
                }
                ttFragmentAiSportBinding2.feedMessageTv.setText(debugMsg);
                TtFragmentAiSportBinding ttFragmentAiSportBinding3 = this.binding;
                if (ttFragmentAiSportBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    ttFragmentAiSportBinding = ttFragmentAiSportBinding3;
                }
                ttFragmentAiSportBinding.drawView.setHasMapColor(this.isDrawViewMap);
                return;
            }
            return;
        }
        this.isHands = codeType == 2 || codeType == 4 || codeType == 5;
        this.isFeet = codeType == 1 || codeType == 3;
        this.isDrawViewMap = hashMap;
        AudioHelp audioHelp2 = this.audioHelp;
        if (audioHelp2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioHelp");
            audioHelp2 = null;
        }
        audioHelp2.playFeed(code);
        TtFragmentAiSportBinding ttFragmentAiSportBinding4 = this.binding;
        if (ttFragmentAiSportBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ttFragmentAiSportBinding4 = null;
        }
        ttFragmentAiSportBinding4.drawView.setHasMapColor(this.isDrawViewMap);
        TtFragmentAiSportBinding ttFragmentAiSportBinding5 = this.binding;
        if (ttFragmentAiSportBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            ttFragmentAiSportBinding = ttFragmentAiSportBinding5;
        }
        ttFragmentAiSportBinding.feedMessageTv.setText(debugMsg);
    }

    @Override // com.life.humanaction.staisport.interfaces.ISportCallback
    public void onMonitorIn(boolean isMonitorIn) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new AiSportFragment$onMonitorIn$1(isMonitorIn, this, null), 2, null);
    }

    @Override // com.life.humanaction.staisport.interfaces.ISportCallback
    public void onReady() {
        AudioHelp audioHelp = this.audioHelp;
        if (audioHelp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioHelp");
            audioHelp = null;
        }
        audioHelp.playGoSound();
        LiveData<String> readyDownCount = getViewModel().readyDownCount();
        final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.life.humanaction.staisport.ui.AiSportFragment$onReady$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                TtFragmentAiSportBinding ttFragmentAiSportBinding;
                TtFragmentAiSportBinding ttFragmentAiSportBinding2;
                ttFragmentAiSportBinding = AiSportFragment.this.binding;
                TtFragmentAiSportBinding ttFragmentAiSportBinding3 = null;
                if (ttFragmentAiSportBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    ttFragmentAiSportBinding = null;
                }
                TextView invoke$lambda$0 = ttFragmentAiSportBinding.clPre.tvPreCount;
                AiSportFragment aiSportFragment = AiSportFragment.this;
                ISportFragmentCallback fragmentCallback = aiSportFragment.getFragmentCallback();
                if (fragmentCallback != null) {
                    fragmentCallback.onReady();
                }
                ttFragmentAiSportBinding2 = aiSportFragment.binding;
                if (ttFragmentAiSportBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    ttFragmentAiSportBinding3 = ttFragmentAiSportBinding2;
                }
                ttFragmentAiSportBinding3.clPre.ivPreFrame.setVisibility(8);
                invoke$lambda$0.setVisibility(0);
                invoke$lambda$0.setText(str.toString());
                Intrinsics.checkNotNullExpressionValue(invoke$lambda$0, "invoke$lambda$0");
                AiSDKExtKt.scaleAnimate$default(invoke$lambda$0, 1.0f, 8.0f, 0L, new OvershootInterpolator(), 4, null);
            }
        };
        readyDownCount.observe(this, new Observer() { // from class: oO00000
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiSportFragment.onReady$lambda$0(Function1.this, obj);
            }
        });
    }

    @Override // com.life.humanaction.staisport.interfaces.ISportCallback
    public void onRespond(int value, long timestamp) {
        AiSDKExtKt.log("value " + value);
        getViewModel().setScore(value, timestamp);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ExitSportDialog exitSportDialog = this.exitDialog;
        if (exitSportDialog != null) {
            exitSportDialog.dismiss();
        }
        ExitAndCompleteSportDialog exitAndCompleteSportDialog = this.exitAndCompleteSportDialog;
        if (exitAndCompleteSportDialog != null) {
            exitAndCompleteSportDialog.dismiss();
        }
    }

    @Override // com.life.humanaction.staisport.utils.sensor.ShakeSensor.ShakeSensorCallback
    public void onShakeSensorCallback(boolean isShake) {
        if (isShake && this.prepareSuccess) {
            TtFragmentAiSportBinding ttFragmentAiSportBinding = this.binding;
            AudioHelp audioHelp = null;
            if (ttFragmentAiSportBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                ttFragmentAiSportBinding = null;
            }
            DrawView drawView = ttFragmentAiSportBinding.drawView;
            if (drawView == null || drawView.getVisibility() != 0) {
                AudioHelp audioHelp2 = this.audioHelp;
                if (audioHelp2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioHelp");
                } else {
                    audioHelp = audioHelp2;
                }
                audioHelp.playDeviceStable();
                return;
            }
            AudioHelp audioHelp3 = this.audioHelp;
            if (audioHelp3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioHelp");
            } else {
                audioHelp = audioHelp3;
            }
            audioHelp.playAngleStable();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (STLicenseUtils.checkLicense(requireContext(), getViewModel().getLicenseBuffer())) {
            AiSportUtils aiSportUtils = AiSportUtils.INSTANCE;
            if (aiSportUtils.isAutoBrightness(requireActivity().getContentResolver())) {
                FragmentActivity requireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity()");
                aiSportUtils.stopAutoBrightness(requireActivity);
            }
            FragmentActivity requireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity2, "requireActivity()");
            if (aiSportUtils.getScreenBrightness(requireActivity2) < 60) {
                FragmentActivity requireActivity3 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(requireActivity3, "requireActivity()");
                aiSportUtils.setBrightness(requireActivity3, 180);
            }
            initCameraHelp();
            initSensorHelp();
            initAudioHelp();
            initListener();
            subscribeUI();
            initView();
        }
    }

    public final void setFragmentCallback(@Nullable ISportFragmentCallback iSportFragmentCallback) {
        this.fragmentCallback = iSportFragmentCallback;
    }
}
