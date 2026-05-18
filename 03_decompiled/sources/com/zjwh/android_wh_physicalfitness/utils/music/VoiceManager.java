package com.zjwh.android_wh_physicalfitness.utils.music;

import android.content.Context;
import com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils;
import com.zjwh.android_wh_physicalfitness.utils.music.VoiceAction;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 82\u00020\u0001:\u00018B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\fJ\u0006\u0010\u0012\u001a\u00020\u000eJ\u0006\u0010\u0013\u001a\u00020\u000eJ\u000e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u000eJ\u0006\u0010\u0018\u001a\u00020\u000eJ\u0006\u0010\u0019\u001a\u00020\u000eJ\u0006\u0010\u001a\u001a\u00020\u000eJ'\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001d2\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001f\"\u00020\u001d¢\u0006\u0002\u0010 J\u0006\u0010!\u001a\u00020\u000eJ\u000e\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u0016J\u0006\u0010$\u001a\u00020\u000eJ\u0006\u0010%\u001a\u00020\u000eJ\u0006\u0010&\u001a\u00020\u000eJ\u0006\u0010'\u001a\u00020\u000eJ\u0006\u0010(\u001a\u00020\u000eJ\u0006\u0010)\u001a\u00020\u000eJ\u0006\u0010*\u001a\u00020\u000eJ\u0006\u0010+\u001a\u00020\u000eJ\u0010\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u001dH\u0002J\u0010\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u000200H\u0002J\b\u00101\u001a\u00020\fH\u0002J\u0006\u00102\u001a\u00020\u000eJ\u000e\u00103\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\fJ\u0016\u00105\u001a\u00020\u000e2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001d07H\u0002R\u0016\u0010\u0005\u001a\n \u0006*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "appContext", "kotlin.jvm.PlatformType", "engine", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoicePlayerEngine;", "ruleFilter", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceRuleFilter;", "selectedVoicePackId", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoicePackId;", "dispatch", "", "action", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceAction;", "getSelectedVoicePackId", "onCalories300", "onCalories600", "onCampusPoint", "pointIndex", "", "onGoalAchieved", "onGoalLast1Km", "onGoalLast500m", "onGoalOneThird", "onGoalProgress", "goalTask", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceTask;", "concurrent", "", "(Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceTask;[Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceTask;)V", "onGoalTwoThirds", "onMilestoneKm", "km", "onPaceTooFast", "onPaceTooSlow", "onRunFinish", "onRunOutOfArea", "onRunPause", "onRunPauseFace", "onRunResume", "onRunStart", "play", "task", "rawIdForCurrentPack", "clip", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceClip;", "readStoredPackId", "release", "setSelectedVoicePackId", "packId", "submitBatch", "candidates", "", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VoiceManager {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String LEGACY_PREF_VOICE_GENDER = "run_voice_gender";

    @NotNull
    private static final String PREF_VOICE_PACK = "voice_pack_id";

    @Nullable
    private static volatile VoiceManager instance;
    private final Context appContext;

    @NotNull
    private final VoicePlayerEngine engine;

    @NotNull
    private final VoiceRuleFilter ruleFilter;

    @NotNull
    private volatile VoicePackId selectedVoicePackId;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceManager$Companion;", "", "()V", "LEGACY_PREF_VOICE_GENDER", "", "PREF_VOICE_PACK", "instance", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceManager;", "getInstance", "context", "Landroid/content/Context;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nVoiceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoiceManager.kt\ncom/zjwh/android_wh_physicalfitness/utils/music/VoiceManager$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final VoiceManager getInstance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            VoiceManager voiceManager = VoiceManager.instance;
            if (voiceManager == null) {
                synchronized (this) {
                    voiceManager = VoiceManager.instance;
                    if (voiceManager == null) {
                        voiceManager = new VoiceManager(context, null);
                        Companion companion = VoiceManager.INSTANCE;
                        VoiceManager.instance = voiceManager;
                    }
                }
            }
            return voiceManager;
        }

        private Companion() {
        }
    }

    public /* synthetic */ VoiceManager(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private final void play(VoiceTask task) {
        this.engine.submit(task);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int rawIdForCurrentPack(VoiceClip clip) {
        return VoicePackRegistry.INSTANCE.resolveRawId(this.selectedVoicePackId, clip);
    }

    private final VoicePackId readStoredPackId() {
        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
        String str = (String) dataStoreUtils.getSyncData(PREF_VOICE_PACK, "");
        if (str.length() <= 0) {
            return Intrinsics.areEqual((String) dataStoreUtils.getSyncData(LEGACY_PREF_VOICE_GENDER, ""), "MALE") ? VoicePackId.STANDARD_MALE : VoicePackId.STANDARD_FEMALE;
        }
        VoicePackId fromWireKey = VoicePackId.INSTANCE.fromWireKey(str);
        return fromWireKey == null ? VoicePackId.STANDARD_FEMALE : fromWireKey;
    }

    private final void submitBatch(List<VoiceTask> candidates) {
        VoiceTask filter = this.ruleFilter.filter(candidates);
        if (filter == null) {
            return;
        }
        this.engine.submit(filter);
    }

    public final void dispatch(@NotNull VoiceAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof VoiceAction.RunStart) {
            onRunStart();
            return;
        }
        if (action instanceof VoiceAction.RunPause) {
            onRunPause();
            return;
        }
        if (action instanceof VoiceAction.RunPauseFace) {
            onRunPauseFace();
            return;
        }
        if (action instanceof VoiceAction.RunResume) {
            onRunResume();
            return;
        }
        if (action instanceof VoiceAction.RunOutArea) {
            onRunOutOfArea();
            return;
        }
        if (action instanceof VoiceAction.RunFinish) {
            onRunFinish();
            return;
        }
        if (action instanceof VoiceAction.MilestoneKm) {
            onMilestoneKm(((VoiceAction.MilestoneKm) action).getKm());
            return;
        }
        if (action instanceof VoiceAction.Calories300) {
            onCalories300();
            return;
        }
        if (action instanceof VoiceAction.Calories600) {
            onCalories600();
            return;
        }
        if (action instanceof VoiceAction.GoalOneThird) {
            onGoalOneThird();
            return;
        }
        if (action instanceof VoiceAction.GoalTwoThirds) {
            onGoalTwoThirds();
            return;
        }
        if (action instanceof VoiceAction.GoalLast1Km) {
            onGoalLast1Km();
            return;
        }
        if (action instanceof VoiceAction.GoalLast500m) {
            onGoalLast500m();
            return;
        }
        if (action instanceof VoiceAction.GoalAchieved) {
            onGoalAchieved();
            return;
        }
        if (action instanceof VoiceAction.PaceTooSlow) {
            onPaceTooSlow();
        } else if (action instanceof VoiceAction.PaceTooFast) {
            onPaceTooFast();
        } else if (action instanceof VoiceAction.CampusPoint) {
            onCampusPoint(((VoiceAction.CampusPoint) action).getPointIndex());
        }
    }

    @NotNull
    public final VoicePackId getSelectedVoicePackId() {
        return this.selectedVoicePackId;
    }

    public final void onCalories300() {
        submitBatch(CollectionsKt.listOf(new VoiceTask(VoiceType.CALORIES, VoiceClip.CALORIES_300, 0L, 4, null)));
    }

    public final void onCalories600() {
        submitBatch(CollectionsKt.listOf(new VoiceTask(VoiceType.CALORIES, VoiceClip.CALORIES_600, 0L, 4, null)));
    }

    public final void onCampusPoint(int pointIndex) {
        submitBatch(CollectionsKt.listOf(new VoiceTask(VoiceType.CAMPUS_POINT, pointIndex != 1 ? pointIndex != 2 ? pointIndex != 3 ? pointIndex != 4 ? VoiceClip.CAMPUS_POINT_MUST : VoiceClip.CAMPUS_POINT_4 : VoiceClip.CAMPUS_POINT_3 : VoiceClip.CAMPUS_POINT_2 : VoiceClip.CAMPUS_POINT_1, 0L, 4, null)));
    }

    public final void onGoalAchieved() {
        submitBatch(CollectionsKt.listOf(new VoiceTask(VoiceType.GOAL_TRACKING, VoiceClip.GOAL_ACHIEVED, 0L, 4, null)));
    }

    public final void onGoalLast1Km() {
        submitBatch(CollectionsKt.listOf(new VoiceTask(VoiceType.GOAL_TRACKING, VoiceClip.GOAL_LAST_1KM, 0L, 4, null)));
    }

    public final void onGoalLast500m() {
        submitBatch(CollectionsKt.listOf(new VoiceTask(VoiceType.GOAL_TRACKING, VoiceClip.GOAL_LAST_500M, 0L, 4, null)));
    }

    public final void onGoalOneThird() {
        submitBatch(CollectionsKt.listOf(new VoiceTask(VoiceType.GOAL_TRACKING, VoiceClip.GOAL_ONE_THIRD, 0L, 4, null)));
    }

    public final void onGoalProgress(@NotNull VoiceTask goalTask, @NotNull VoiceTask... concurrent) {
        Intrinsics.checkNotNullParameter(goalTask, "goalTask");
        Intrinsics.checkNotNullParameter(concurrent, "concurrent");
        submitBatch(CollectionsKt.plus((Collection) CollectionsKt.listOf(goalTask), (Iterable) ArraysKt.toList(concurrent)));
    }

    public final void onGoalTwoThirds() {
        submitBatch(CollectionsKt.listOf(new VoiceTask(VoiceType.GOAL_TRACKING, VoiceClip.GOAL_TWO_THIRDS, 0L, 4, null)));
    }

    public final void onMilestoneKm(int km) {
        VoiceClip voiceClip;
        switch (km) {
            case 1:
                voiceClip = VoiceClip.KM_1;
                break;
            case 2:
                voiceClip = VoiceClip.KM_2;
                break;
            case 3:
                voiceClip = VoiceClip.KM_3;
                break;
            case 4:
                voiceClip = VoiceClip.KM_4;
                break;
            case 5:
                voiceClip = VoiceClip.KM_5;
                break;
            case 6:
                voiceClip = VoiceClip.KM_6;
                break;
            case 7:
                voiceClip = VoiceClip.KM_7;
                break;
            case 8:
                voiceClip = VoiceClip.KM_8;
                break;
            case 9:
                voiceClip = VoiceClip.KM_9;
                break;
            case 10:
                voiceClip = VoiceClip.KM_10;
                break;
            default:
                return;
        }
        submitBatch(CollectionsKt.listOf(new VoiceTask(VoiceType.MILESTONE, voiceClip, 0L, 4, null)));
    }

    public final void onPaceTooFast() {
        submitBatch(CollectionsKt.listOf(new VoiceTask(VoiceType.PACE_ADJUST, VoiceClip.PACE_TOO_FAST, 0L, 4, null)));
    }

    public final void onPaceTooSlow() {
        submitBatch(CollectionsKt.listOf(new VoiceTask(VoiceType.PACE_ADJUST, VoiceClip.PACE_TOO_SLOW, 0L, 4, null)));
    }

    public final void onRunFinish() {
        play(new VoiceTask(VoiceType.START_STOP, VoiceClip.RUN_FINISH, 0L, 4, null));
    }

    public final void onRunOutOfArea() {
        play(new VoiceTask(VoiceType.START_STOP, VoiceClip.RUN_OUT_AREA, 0L, 4, null));
    }

    public final void onRunPause() {
        play(new VoiceTask(VoiceType.START_STOP, VoiceClip.RUN_PAUSE, 0L, 4, null));
    }

    public final void onRunPauseFace() {
        play(new VoiceTask(VoiceType.START_STOP, VoiceClip.RUN_PAUSE_FACE, 0L, 4, null));
    }

    public final void onRunResume() {
        play(new VoiceTask(VoiceType.START_STOP, VoiceClip.RUN_RESUME, 0L, 4, null));
    }

    public final void onRunStart() {
        this.ruleFilter.reset();
        this.engine.release();
        play(new VoiceTask(VoiceType.START_STOP, VoiceClip.RUN_START, 0L, 4, null));
    }

    public final void release() {
        this.engine.release();
    }

    public final void setSelectedVoicePackId(@NotNull VoicePackId packId) {
        Intrinsics.checkNotNullParameter(packId, "packId");
        if (this.selectedVoicePackId == packId) {
            return;
        }
        this.selectedVoicePackId = packId;
        DataStoreUtils.INSTANCE.putSyncData(PREF_VOICE_PACK, packId.getWireKey());
    }

    private VoiceManager(Context context) {
        Context appContext = context.getApplicationContext();
        this.appContext = appContext;
        this.ruleFilter = new VoiceRuleFilter();
        this.selectedVoicePackId = readStoredPackId();
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        this.engine = new VoicePlayerEngine(appContext, new VoiceManager$engine$1(this));
    }
}
