package com.zjwh.android_wh_physicalfitness.mvi.ai;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.byazt.pw.BaseConstants;
import com.google.android.exoplayer2.ui.PlayerView;
import com.hihonor.adsdk.base.g.j.e.a;
import com.hjq.bar.TitleBar;
import com.life.humanaction.staisport.entity.AiSportSealed;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityAiSportReportBinding;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiCameraParamSealed;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiSportRecordEntity;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiSportReportSealed;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel;
import com.zjwh.android_wh_physicalfitness.utils.VideoPlayManager;
import com.zjwh.android_wh_physicalfitness.view.dialog.AISportPermissionsDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u0017H\u0014J\b\u0010\u001f\u001a\u00020\u0017H\u0002J\b\u0010 \u001a\u00020\u0017H\u0014J\b\u0010!\u001a\u00020\u0017H\u0016J\b\u0010\"\u001a\u00020\u0017H\u0014J\u0012\u0010#\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020\u0017H\u0002J\u001c\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u00192\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*H\u0002J\b\u0010+\u001a\u00020\u0017H\u0002J\u001a\u0010,\u001a\u00020\u00172\u0006\u0010-\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010/H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/ai/AiSportReportActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityAiSportReportBinding;", "()V", "clearUploadCacheTag", "", "compressStartElapsed", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/AISportPermissionsDialog$Builder;", "getDialog", "()Lcom/zjwh/android_wh_physicalfitness/view/dialog/AISportPermissionsDialog$Builder;", "dialog$delegate", "Lkotlin/Lazy;", "isAuto", "massage", "", "videoManager", "Lkotlin/Lazy;", "Lcom/zjwh/android_wh_physicalfitness/utils/VideoPlayManager;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/AiSportReportViewModel;", "compressVideo", "", "getFloatNoMoreThanTwoDigits", "", "number", "", "getSportReport", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportReportSealed;", a.c, "initPermissionsAndUI", "initView", "onBackPressed", "onDestroy", "onLeftClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "renderUi", "reportCompressTrace", a.InterfaceC0463a.hnadsd, BaseConstants.EVENT_LABEL_EXTRA, "Lorg/json/JSONObject;", "setBtnAction", "setOnDeleteClickListener", "sportId", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportRecordEntity;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiSportReportActivity extends BaseActivity<ActivityAiSportReportBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String intentDataKey = "intentDataKey";

    @NotNull
    private static final String intentSportDataKey = "intentSportDataKey";

    @NotNull
    private static final String intentSportSqlKey = "intentSportSqlKey";

    @NotNull
    private static final String intentSportStartTimeKey = "intentSportStartTimeKey";
    private boolean clearUploadCacheTag;
    private long compressStartElapsed;
    private boolean isAuto;

    @NotNull
    private final AiSportReportViewModel viewModel = new AiSportReportViewModel();

    @NotNull
    private final Lazy<VideoPlayManager> videoManager = LazyKt.lazy(new Function0<VideoPlayManager>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$videoManager$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final VideoPlayManager invoke() {
            ActivityAiSportReportBinding binding;
            AiSportReportActivity aiSportReportActivity = AiSportReportActivity.this;
            binding = aiSportReportActivity.getBinding();
            PlayerView videoPlay = binding.videoPlay;
            Intrinsics.checkNotNullExpressionValue(videoPlay, "videoPlay");
            return new VideoPlayManager(aiSportReportActivity, videoPlay);
        }
    });

    @NotNull
    private CharSequence massage = "运动已结束，是否上传运动成绩及视频";

    /* renamed from: dialog$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dialog = LazyKt.lazy(new Function0<AISportPermissionsDialog.Builder>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$dialog$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final AISportPermissionsDialog.Builder invoke() {
            return new AISportPermissionsDialog.Builder(AiSportReportActivity.this);
        }
    });

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/ai/AiSportReportActivity$Companion;", "", "()V", AiSportReportActivity.intentDataKey, "", AiSportReportActivity.intentSportDataKey, AiSportReportActivity.intentSportSqlKey, AiSportReportActivity.intentSportStartTimeKey, "launch", "", "context", "Landroid/app/Activity;", "data", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportRecordEntity;", "Landroid/content/Context;", "Lcom/life/humanaction/staisport/entity/AiSportSealed;", "sportData", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiCameraParamSealed;", "scoreDate", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAiSportReportActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiSportReportActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/ai/AiSportReportActivity$Companion\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,479:1\n325#2,4:480\n329#2,11:485\n340#2,2:497\n325#2,4:499\n329#2,11:504\n340#2,2:516\n13309#3:484\n13310#3:496\n13309#3:503\n13310#3:515\n*S KotlinDebug\n*F\n+ 1 AiSportReportActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/ai/AiSportReportActivity$Companion\n*L\n69#1:480,4\n69#1:485,11\n69#1:497,2\n76#1:499,4\n76#1:504,11\n76#1:516,2\n69#1:484\n69#1:496\n76#1:503\n76#1:515\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void launch(@NotNull Activity context, @NotNull AiSportRecordEntity data);

        public final native void launch(@NotNull Context context, @NotNull AiSportSealed data, @NotNull AiCameraParamSealed sportData, long scoreDate);

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void compressVideo();

    /* JADX INFO: Access modifiers changed from: private */
    public final native AISportPermissionsDialog.Builder getDialog();

    private final native String getFloatNoMoreThanTwoDigits(float number);

    private final native AiSportReportSealed getSportReport();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void initPermissionsAndUI();

    private final native void renderUi();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void reportCompressTrace(String scene, JSONObject extra);

    public static /* synthetic */ void reportCompressTrace$default(AiSportReportActivity aiSportReportActivity, String str, JSONObject jSONObject, int i, Object obj) {
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        aiSportReportActivity.reportCompressTrace(str, jSONObject);
    }

    private final native void setBtnAction();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setOnDeleteClickListener(long sportId, AiSportRecordEntity bean);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setOnDeleteClickListener$lambda$7(AiSportReportActivity aiSportReportActivity, AiSportRecordEntity aiSportRecordEntity, long j, View view);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public native void onBackPressed();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onLeftClick(@Nullable TitleBar titleBar);
}
