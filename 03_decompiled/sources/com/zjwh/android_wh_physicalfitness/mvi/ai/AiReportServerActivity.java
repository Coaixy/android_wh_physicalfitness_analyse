package com.zjwh.android_wh_physicalfitness.mvi.ai;

import android.content.Context;
import android.view.View;
import com.alipay.sdk.cons.b;
import com.google.android.exoplayer2.ui.PlayerView;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityAiSportReportBinding;
import com.zjwh.android_wh_physicalfitness.entity.ai.AISportEntity;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiSportReportSealed;
import com.zjwh.android_wh_physicalfitness.entity.ai.RecordInfo;
import com.zjwh.android_wh_physicalfitness.mvi.ai.viewmode.AiReportServerViewModel;
import com.zjwh.android_wh_physicalfitness.utils.VideoPlayManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0014J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u001a\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/ai/AiReportServerActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityAiSportReportBinding;", "()V", "sportId", "", "videoPlayManager", "Lkotlin/Lazy;", "Lcom/zjwh/android_wh_physicalfitness/utils/VideoPlayManager;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/ai/viewmode/AiReportServerViewModel;", "getSportReport", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportReportSealed;", a.c, "", "initView", "renderUi", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AISportEntity;", "setOnDeleteClickListener", "", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/RecordInfo;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAiReportServerActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiReportServerActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/ai/AiReportServerActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,250:1\n256#2,2:251\n*S KotlinDebug\n*F\n+ 1 AiReportServerActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/ai/AiReportServerActivity\n*L\n43#1:251,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiReportServerActivity extends BaseActivity<ActivityAiSportReportBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String intentKeyPa = "intentKeyPa";
    private int sportId = -1;

    @NotNull
    private AiReportServerViewModel viewModel = new AiReportServerViewModel();

    @NotNull
    private final Lazy<VideoPlayManager> videoPlayManager = LazyKt.lazy(new Function0<VideoPlayManager>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiReportServerActivity$videoPlayManager$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final VideoPlayManager invoke() {
            ActivityAiSportReportBinding binding;
            AiReportServerActivity aiReportServerActivity = AiReportServerActivity.this;
            binding = aiReportServerActivity.getBinding();
            PlayerView videoPlay = binding.videoPlay;
            Intrinsics.checkNotNullExpressionValue(videoPlay, "videoPlay");
            return new VideoPlayManager(aiReportServerActivity, videoPlay);
        }
    });

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/ai/AiReportServerActivity$Companion;", "", "()V", AiReportServerActivity.intentKeyPa, "", "start", "", "context", "Landroid/content/Context;", b.k, "Lcom/zjwh/android_wh_physicalfitness/entity/ai/RecordInfo;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAiReportServerActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiReportServerActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/ai/AiReportServerActivity$Companion\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,250:1\n325#2,4:251\n329#2,11:256\n340#2,2:268\n13309#3:255\n13310#3:267\n*S KotlinDebug\n*F\n+ 1 AiReportServerActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/ai/AiReportServerActivity$Companion\n*L\n34#1:251,4\n34#1:256,11\n34#1:268,2\n34#1:255\n34#1:267\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Context context, @NotNull RecordInfo pa);

        private Companion() {
        }
    }

    private final native AiSportReportSealed getSportReport();

    /* JADX INFO: Access modifiers changed from: private */
    public final native AISportEntity renderUi();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setOnDeleteClickListener(long sportId, RecordInfo bean);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setOnDeleteClickListener$lambda$1(AiReportServerActivity aiReportServerActivity, RecordInfo recordInfo, long j, View view);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();
}
