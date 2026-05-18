package com.zjwh.android_wh_physicalfitness.mvi.ai;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import com.flyjingfish.android_aop_annotation.AndroidAopJoinPoint;
import com.flyjingfish.android_aop_annotation.aop_anno.AopKeep;
import com.flyjingfish.android_aop_annotation.utils.InvokeMethod;
import com.hjq.permissions.Permission;
import com.huawei.openalliance.ad.constant.br;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.aop.Permissions;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityAiSportDetailBinding;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiCameraParamSealed;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportDetailEntity;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportDongleMovement;
import com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportExplainActivity;
import com.zjwh.android_wh_physicalfitness.statistics.AiSport;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.TrackingModelEnum;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.ProgressDrag;
import com.zjwh.android_wh_physicalfitness.view.VideoPlayView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0019\u001aB\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u000fH\u0014J\b\u0010\u0013\u001a\u00020\u000fH\u0014J\u0018\u0010\u0014\u001a\u00060\u0015R\u00020\u0000*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/ai/AiSportExplainActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityAiSportDetailBinding;", "()V", "id", "", "taskId", "", "videoView", "Lcom/zjwh/android_wh_physicalfitness/view/VideoPlayView;", "getVideoView", "()Lcom/zjwh/android_wh_physicalfitness/view/VideoPlayView;", "videoView$delegate", "Lkotlin/Lazy;", "checkLicense", "", "context", "Landroid/content/Context;", a.c, "initView", "setUi", "Lcom/zjwh/android_wh_physicalfitness/mvi/ai/AiSportExplainActivity$AiSportExplainOnclickSet;", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportDongleMovement;", "data", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportDetailEntity;", "AiSportExplainOnclickSet", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAiSportExplainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiSportExplainActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/ai/AiSportExplainActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,387:1\n1#2:388\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiSportExplainActivity extends BaseActivity<ActivityAiSportDetailBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String intentKeyId = "intentKeyId";

    @NotNull
    private static final String intentKeyTaskId = "intentKeyTaskId";
    private int id;
    private long taskId;

    /* renamed from: videoView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy videoView = LazyKt.lazy(new Function0<VideoPlayView>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportExplainActivity$videoView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final VideoPlayView invoke() {
            Lifecycle lifecycle = AiSportExplainActivity.this.getLifecycle();
            VideoPlayView videoPlay = AiSportExplainActivity.access$getBinding(AiSportExplainActivity.this).videoPlay;
            Intrinsics.checkNotNullExpressionValue(videoPlay, "videoPlay");
            lifecycle.addObserver(videoPlay);
            return AiSportExplainActivity.access$getBinding(AiSportExplainActivity.this).videoPlay;
        }
    });

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0005H\u0002J!\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\u0018\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\b\u0012\u0004\u0012\u00020\u0017`\u0018H\u0002J\u0018\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0016j\b\u0012\u0004\u0012\u00020\u001a`\u0018H\u0002J\u0018\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u0016j\b\u0012\u0004\u0012\u00020\u001c`\u0018H\u0002J\b\u0010\u001d\u001a\u00020\u000fH\u0002J\b\u0010\u001e\u001a\u00020\u000fH\u0002J\b\u0010\u001f\u001a\u00020\u000fH\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/ai/AiSportExplainActivity$AiSportExplainOnclickSet;", "", "isOnlyTime", "", "aiSportName", "", "(Lcom/zjwh/android_wh_physicalfitness/mvi/ai/AiSportExplainActivity;ZLjava/lang/String;)V", com.hihonor.adsdk.base.g.j.e.a.Q0, "", "min", "modeCount", "modeIsUnlimited", "modeRecord", "modeTime", "isShowProgress", "", br.b.V, "showPdIndex", "(ZLjava/lang/Integer;)V", "menuSelect", "position", "modeMenu", "Ljava/util/ArrayList;", "Landroid/widget/TextView;", "Lkotlin/collections/ArrayList;", "modeMenuIndicator", "Landroid/view/View;", "progressView", "Lcom/zjwh/android_wh_physicalfitness/view/ProgressDrag;", "setCutterBtnListener", "setMenuBtnOnclickListener", "startSports", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAiSportExplainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiSportExplainActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/ai/AiSportExplainActivity$AiSportExplainOnclickSet\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,387:1\n1864#2,3:388\n1855#2,2:391\n1864#2,3:394\n1864#2,3:397\n1855#2,2:400\n1855#2,2:402\n1#3:393\n*S KotlinDebug\n*F\n+ 1 AiSportExplainActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/ai/AiSportExplainActivity$AiSportExplainOnclickSet\n*L\n133#1:388,3\n165#1:391,2\n298#1:394,3\n302#1:397,3\n348#1:400,2\n144#1:402,2\n*E\n"})
    public final class AiSportExplainOnclickSet {

        @NotNull
        private final String aiSportName;
        private int count;
        private final boolean isOnlyTime;
        private int min;
        private final int modeCount;
        private boolean modeIsUnlimited;
        private int modeRecord;
        private final int modeTime;
        private volatile AndroidAopJoinPoint startSports$$553f6c38cb6eca617d7d2f75e4295893$$AndroidAOPField;
        final /* synthetic */ AiSportExplainActivity this$0;

        public class Invokea8dd987d63845b3b054573579dbb1034 implements InvokeMethod {
            @Override // com.flyjingfish.android_aop_annotation.utils.InvokeMethod
            public native Object invoke(Object obj, Object[] objArr);
        }

        public AiSportExplainOnclickSet(AiSportExplainActivity aiSportExplainActivity, @NotNull boolean z, String aiSportName) {
            Intrinsics.checkNotNullParameter(aiSportName, "aiSportName");
            this.this$0 = aiSportExplainActivity;
            this.isOnlyTime = z;
            this.aiSportName = aiSportName;
            this.min = 1;
            this.count = 15;
            this.modeTime = 1;
            this.modeCount = 2;
            this.modeRecord = 1;
            setCutterBtnListener();
            setMenuBtnOnclickListener();
        }

        private final String count() {
            String substring = AiSportExplainActivity.access$getBinding(this.this$0).modeParent.tvCount.getText().toString().substring(0, r0.length() - 1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            return substring;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void isShowProgress(boolean show, final Integer showPdIndex) {
            AiSportExplainActivity.access$getBinding(this.this$0).modeParent.menuParent.setVisibility(!show ? 0 : 8);
            if (!show) {
                Iterator<T> it = progressView().iterator();
                while (it.hasNext()) {
                    ((ProgressDrag) it.next()).setVisibility(8);
                }
            } else {
                ArrayList<ProgressDrag> progressView = progressView();
                Intrinsics.checkNotNull(showPdIndex);
                final ProgressDrag progressDrag = progressView.get(showPdIndex.intValue());
                progressDrag.setVisibility(0);
                progressDrag.post(new Runnable() { // from class: o0oo0000
                    @Override // java.lang.Runnable
                    public final void run() {
                        AiSportExplainActivity.AiSportExplainOnclickSet.isShowProgress$lambda$13$lambda$12(ProgressDrag.this, showPdIndex, this);
                    }
                });
            }
        }

        public static /* synthetic */ void isShowProgress$default(AiSportExplainOnclickSet aiSportExplainOnclickSet, boolean z, Integer num, int i, Object obj) {
            if ((i & 2) != 0) {
                num = null;
            }
            aiSportExplainOnclickSet.isShowProgress(z, num);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void isShowProgress$lambda$13$lambda$12(ProgressDrag this_apply, Integer num, AiSportExplainOnclickSet this$0) {
            Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this_apply.setProgressValue((num != null && num.intValue() == 0) ? this$0.min : this$0.count / 5);
        }

        private final void menuSelect(int position) {
            int i = 0;
            for (Object obj : modeMenu()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ((TextView) obj).setTextColor(Color.parseColor(i == position ? "#202020" : "#BDBDBD"));
                i = i2;
            }
            Iterator<T> it = modeMenuIndicator().iterator();
            int i3 = 0;
            while (true) {
                int i4 = 8;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i5 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                View view = (View) next;
                if (i3 == position) {
                    i4 = 0;
                }
                view.setVisibility(i4);
                i3 = i5;
            }
            if (position == 0) {
                EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelEnum.AI_SPORT.getModelId(), AiSport.AI_SPORT_DETAIL_TIMING.getModelType() + this.this$0.id, null, 4, null);
            } else if (position != 1) {
                EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelEnum.AI_SPORT.getModelId(), AiSport.AI_SPORT_DETAIL_UNLIMITED.getModelType() + this.this$0.id, null, 4, null);
            } else {
                EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelEnum.AI_SPORT.getModelId(), AiSport.AI_SPORT_DETAIL_COUNT.getModelType() + this.this$0.id, null, 4, null);
            }
            AiSportExplainActivity.access$getBinding(this.this$0).modeParent.tvMin.setVisibility(position == 0 ? 0 : 8);
            AiSportExplainActivity.access$getBinding(this.this$0).modeParent.tvCount.setVisibility(position == 1 ? 0 : 8);
            AiSportExplainActivity.access$getBinding(this.this$0).modeParent.tvUnlimited.setVisibility(position != 2 ? 8 : 0);
        }

        private final String min() {
            String substring = AiSportExplainActivity.access$getBinding(this.this$0).modeParent.tvMin.getText().toString().substring(0, r0.length() - 2);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            return substring;
        }

        private final ArrayList<TextView> modeMenu() {
            return CollectionsKt.arrayListOf(AiSportExplainActivity.access$getBinding(this.this$0).modeParent.tvMode1, AiSportExplainActivity.access$getBinding(this.this$0).modeParent.tvMode2, AiSportExplainActivity.access$getBinding(this.this$0).modeParent.tvMode3);
        }

        private final ArrayList<View> modeMenuIndicator() {
            return CollectionsKt.arrayListOf(AiSportExplainActivity.access$getBinding(this.this$0).modeParent.vMode1, AiSportExplainActivity.access$getBinding(this.this$0).modeParent.vMode2, AiSportExplainActivity.access$getBinding(this.this$0).modeParent.vMode3);
        }

        private final ArrayList<ProgressDrag> progressView() {
            return CollectionsKt.arrayListOf(AiSportExplainActivity.access$getBinding(this.this$0).modeParent.pdTime, AiSportExplainActivity.access$getBinding(this.this$0).modeParent.pdCount);
        }

        private final void setCutterBtnListener() {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final AiSportExplainActivity aiSportExplainActivity = this.this$0;
            final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportExplainActivity$AiSportExplainOnclickSet$setCutterBtnListener$timerHide$1

                @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportExplainActivity$AiSportExplainOnclickSet$setCutterBtnListener$timerHide$1$1", f = "AiSportExplainActivity.kt", i = {0}, l = {158, 159}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
                /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportExplainActivity$AiSportExplainOnclickSet$setCutterBtnListener$timerHide$1$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super String>, Continuation<? super Unit>, Object> {
                    private /* synthetic */ Object L$0;
                    int label;

                    public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                        anonymousClass1.L$0 = obj;
                        return anonymousClass1;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        FlowCollector flowCollector;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            flowCollector = (FlowCollector) this.L$0;
                            this.L$0 = flowCollector;
                            this.label = 1;
                            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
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
                            flowCollector = (FlowCollector) this.L$0;
                            ResultKt.throwOnFailure(obj);
                        }
                        this.L$0 = null;
                        this.label = 2;
                        if (flowCollector.emit("", this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    public final Object invoke(@NotNull FlowCollector<? super String> flowCollector, @Nullable Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Type inference failed for: r1v2, types: [T, kotlinx.coroutines.Job] */
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Job job = objectRef.element;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    Ref.ObjectRef<Job> objectRef2 = objectRef;
                    Flow flow = FlowKt.flow(new AnonymousClass1(null));
                    AiSportExplainActivity aiSportExplainActivity2 = aiSportExplainActivity;
                    final AiSportExplainActivity.AiSportExplainOnclickSet aiSportExplainOnclickSet = this;
                    objectRef2.element = AppExtendKt.collectEx(flow, aiSportExplainActivity2, new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportExplainActivity$AiSportExplainOnclickSet$setCutterBtnListener$timerHide$1.2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str) {
                            invoke2(str);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull String collectEx) {
                            Intrinsics.checkNotNullParameter(collectEx, "$this$collectEx");
                            AiSportExplainActivity.AiSportExplainOnclickSet.isShowProgress$default(AiSportExplainActivity.AiSportExplainOnclickSet.this, false, null, 2, null);
                        }
                    });
                }
            };
            Iterator<T> it = progressView().iterator();
            while (it.hasNext()) {
                ((ProgressDrag) it.next()).setOnTouchListener(new Function1<Boolean, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportExplainActivity$AiSportExplainOnclickSet$setCutterBtnListener$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean z) {
                        if (!z) {
                            function0.invoke();
                            return;
                        }
                        Job job = objectRef.element;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                    }
                });
            }
            final Function0<Unit> function02 = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportExplainActivity$AiSportExplainOnclickSet$setCutterBtnListener$showPd$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    int i;
                    int i2;
                    int i3;
                    int i4;
                    Integer num;
                    AiSportExplainActivity.AiSportExplainOnclickSet aiSportExplainOnclickSet = AiSportExplainActivity.AiSportExplainOnclickSet.this;
                    z = aiSportExplainOnclickSet.modeIsUnlimited;
                    int i5 = 1;
                    boolean z2 = !z;
                    i = AiSportExplainActivity.AiSportExplainOnclickSet.this.modeRecord;
                    i2 = AiSportExplainActivity.AiSportExplainOnclickSet.this.modeTime;
                    if (i == i2) {
                        i5 = 0;
                    } else {
                        i3 = AiSportExplainActivity.AiSportExplainOnclickSet.this.modeRecord;
                        i4 = AiSportExplainActivity.AiSportExplainOnclickSet.this.modeCount;
                        if (i3 != i4) {
                            num = null;
                            aiSportExplainOnclickSet.isShowProgress(z2, num);
                            function0.invoke();
                        }
                    }
                    num = Integer.valueOf(i5);
                    aiSportExplainOnclickSet.isShowProgress(z2, num);
                    function0.invoke();
                }
            };
            AiSportExplainActivity.access$getBinding(this.this$0).modeParent.tvMin.setText(this.min + "分钟");
            AiSportExplainActivity.access$getBinding(this.this$0).modeParent.tvCount.setText(this.count + "个");
            ImageView imageView = AiSportExplainActivity.access$getBinding(this.this$0).modeParent.ivCutterLeft;
            final AiSportExplainActivity aiSportExplainActivity2 = this.this$0;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: o0OOo000
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AiSportExplainActivity.AiSportExplainOnclickSet.setCutterBtnListener$lambda$4(AiSportExplainActivity.this, this, function02, view);
                }
            });
            ImageView imageView2 = AiSportExplainActivity.access$getBinding(this.this$0).modeParent.ivCutterRight;
            final AiSportExplainActivity aiSportExplainActivity3 = this.this$0;
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: o0o0000
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AiSportExplainActivity.AiSportExplainOnclickSet.setCutterBtnListener$lambda$5(AiSportExplainActivity.this, this, function02, view);
                }
            });
            ProgressDrag progressDrag = AiSportExplainActivity.access$getBinding(this.this$0).modeParent.pdTime;
            final AiSportExplainActivity aiSportExplainActivity4 = this.this$0;
            progressDrag.setMaxValueListenr(30, new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportExplainActivity$AiSportExplainOnclickSet$setCutterBtnListener$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i) {
                    int i2;
                    AiSportExplainActivity.AiSportExplainOnclickSet.this.min = i + 1;
                    TextView textView = AiSportExplainActivity.access$getBinding(aiSportExplainActivity4).modeParent.tvMin;
                    i2 = AiSportExplainActivity.AiSportExplainOnclickSet.this.min;
                    textView.setText(i2 + "分钟");
                }
            });
            ProgressDrag progressDrag2 = AiSportExplainActivity.access$getBinding(this.this$0).modeParent.pdCount;
            final AiSportExplainActivity aiSportExplainActivity5 = this.this$0;
            progressDrag2.setMaxValueListenr(200, new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportExplainActivity$AiSportExplainOnclickSet$setCutterBtnListener$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i) {
                    int i2;
                    AiSportExplainActivity.AiSportExplainOnclickSet.this.count = (i + 1) * 5;
                    TextView textView = AiSportExplainActivity.access$getBinding(aiSportExplainActivity5).modeParent.tvCount;
                    i2 = AiSportExplainActivity.AiSportExplainOnclickSet.this.count;
                    textView.setText(i2 + "个");
                }
            });
            AiSportExplainActivity.access$getBinding(this.this$0).btnStart.setOnClickListener(new View.OnClickListener() { // from class: oO0Oo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AiSportExplainActivity.AiSportExplainOnclickSet.setCutterBtnListener$lambda$6(AiSportExplainActivity.AiSportExplainOnclickSet.this, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setCutterBtnListener$lambda$4(AiSportExplainActivity this$0, AiSportExplainOnclickSet this$1, Function0 showPd, View view) {
            int i;
            int i2;
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            Intrinsics.checkNotNullParameter(showPd, "$showPd");
            if (AiSportExplainActivity.access$getBinding(this$0).modeParent.tvMin.getVisibility() == 0 && (i2 = this$1.min) > 1) {
                this$1.min = i2 - 1;
                AiSportExplainActivity.access$getBinding(this$0).modeParent.tvMin.setText(this$1.min + "分钟");
            }
            if (AiSportExplainActivity.access$getBinding(this$0).modeParent.tvCount.getVisibility() == 0 && (i = this$1.count) > 5) {
                this$1.count = i - 5;
                AiSportExplainActivity.access$getBinding(this$0).modeParent.tvCount.setText(this$1.count + "个");
            }
            showPd.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setCutterBtnListener$lambda$5(AiSportExplainActivity this$0, AiSportExplainOnclickSet this$1, Function0 showPd, View view) {
            int i;
            int i2;
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            Intrinsics.checkNotNullParameter(showPd, "$showPd");
            if (AiSportExplainActivity.access$getBinding(this$0).modeParent.tvMin.getVisibility() == 0 && (i2 = this$1.min) < 30) {
                this$1.min = i2 + 1;
                AiSportExplainActivity.access$getBinding(this$0).modeParent.tvMin.setText(this$1.min + "分钟");
            }
            if (AiSportExplainActivity.access$getBinding(this$0).modeParent.tvCount.getVisibility() == 0 && (i = this$1.count) < 1000) {
                this$1.count = i + 5;
                AiSportExplainActivity.access$getBinding(this$0).modeParent.tvCount.setText(this$1.count + "个");
            }
            showPd.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setCutterBtnListener$lambda$6(AiSportExplainOnclickSet this$0, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.startSports();
        }

        private final void setMenuBtnOnclickListener() {
            AiSportExplainActivity.access$getBinding(this.this$0).modeParent.tvMode2.setEnabled(!this.isOnlyTime);
            final int i = 0;
            AiSportExplainActivity.access$getBinding(this.this$0).modeParent.tvMode2.setVisibility(!this.isOnlyTime ? 0 : 4);
            ArrayList<TextView> modeMenu = modeMenu();
            final AiSportExplainActivity aiSportExplainActivity = this.this$0;
            for (Object obj : modeMenu) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ((TextView) obj).setOnClickListener(new View.OnClickListener() { // from class: o0OOOO0o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AiSportExplainActivity.AiSportExplainOnclickSet.setMenuBtnOnclickListener$lambda$2$lambda$1(i, this, aiSportExplainActivity, view);
                    }
                });
                i = i2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setMenuBtnOnclickListener$lambda$2$lambda$1(int i, AiSportExplainOnclickSet this$0, AiSportExplainActivity this$1, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            if (i < 2) {
                Object obj = CollectionsKt.arrayListOf(Integer.valueOf(this$0.modeTime), Integer.valueOf(this$0.modeCount)).get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                this$0.modeRecord = ((Number) obj).intValue();
            }
            this$0.modeIsUnlimited = i == 2;
            ImageView ivCutterLeft = AiSportExplainActivity.access$getBinding(this$1).modeParent.ivCutterLeft;
            Intrinsics.checkNotNullExpressionValue(ivCutterLeft, "ivCutterLeft");
            ImageView ivCutterRight = AiSportExplainActivity.access$getBinding(this$1).modeParent.ivCutterRight;
            Intrinsics.checkNotNullExpressionValue(ivCutterRight, "ivCutterRight");
            TextView tvMin = AiSportExplainActivity.access$getBinding(this$1).modeParent.tvMin;
            Intrinsics.checkNotNullExpressionValue(tvMin, "tvMin");
            TextView tvCount = AiSportExplainActivity.access$getBinding(this$1).modeParent.tvCount;
            Intrinsics.checkNotNullExpressionValue(tvCount, "tvCount");
            Iterator it = CollectionsKt.arrayListOf(ivCutterLeft, ivCutterRight, tvMin, tvCount).iterator();
            while (it.hasNext()) {
                ((View) it.next()).setVisibility(i < 2 ? 0 : 4);
            }
            this$0.menuSelect(i);
        }

        @Permissions(requestCode = {"用于捕捉人体运动，生成运动视频", "用于存储AI运动数据", "用于存储AI运动视频至相册", "用于存储运动过程中的环境音", "用于修改屏幕亮度，减少环境光干扰"}, value = {Permission.CAMERA, Permission.READ_MEDIA_VIDEO, "android.permission.WRITE_EXTERNAL_STORAGE", Permission.RECORD_AUDIO, Permission.WRITE_SETTINGS})
        @AopKeep
        private final void startSports() {
            if (this.startSports$$553f6c38cb6eca617d7d2f75e4295893$$AndroidAOPField == null) {
                synchronized (this) {
                    if (this.startSports$$553f6c38cb6eca617d7d2f75e4295893$$AndroidAOPField == null) {
                        AndroidAopJoinPoint androidAopJoinPoint = new AndroidAopJoinPoint("com_zjwh_android_wh_physicalfitness_mvi_ai_AiSportExplainActivity$AiSportExplainOnclickSet$Invokea8dd987d63845b3b054573579dbb1034", AiSportExplainOnclickSet.class, "startSports", "startSports$$553f6c38cb6eca617d7d2f75e4295893$$AndroidAOP", false, this);
                        androidAopJoinPoint.setCutMatchClassNames(new String[0]);
                        androidAopJoinPoint.setArgClasses(new Class[0]);
                        androidAopJoinPoint.setParamNames(new String[0]);
                        androidAopJoinPoint.setReturnClass(Void.TYPE);
                        androidAopJoinPoint.setInvokeMethod(new Invokea8dd987d63845b3b054573579dbb1034(), false);
                        this.startSports$$553f6c38cb6eca617d7d2f75e4295893$$AndroidAOPField = androidAopJoinPoint;
                    }
                }
            }
            this.startSports$$553f6c38cb6eca617d7d2f75e4295893$$AndroidAOPField.joinPointExecute(null, null);
        }

        @AopKeep
        public final void startSports$$553f6c38cb6eca617d7d2f75e4295893$$AndroidAOP() {
            EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelEnum.AI_SPORT.getModelId(), AiSport.AI_SPORT_DETAIL_START.getModelType() + this.this$0.id, null, 4, null);
            int i = this.modeRecord;
            if (i == this.modeTime) {
                AiCameraActivity.INSTANCE.launch(this.this$0, new AiCameraParamSealed.Timer(this.modeIsUnlimited ? -1L : Integer.parseInt(min()) * 60 * 1000, this.aiSportName, this.this$0.id, this.modeIsUnlimited, this.this$0.id, this.this$0.taskId));
            } else if (i == this.modeCount) {
                AiCameraActivity.INSTANCE.launch(this.this$0, new AiCameraParamSealed.Count(this.modeIsUnlimited ? -1 : Integer.parseInt(count()), this.aiSportName, this.this$0.id, this.modeIsUnlimited, this.this$0.id, this.this$0.taskId));
            }
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/ai/AiSportExplainActivity$Companion;", "", "()V", AiSportExplainActivity.intentKeyId, "", AiSportExplainActivity.intentKeyTaskId, "start", "", "context", "Landroid/content/Context;", "id", "", "taskId", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAiSportExplainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiSportExplainActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/ai/AiSportExplainActivity$Companion\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,387:1\n325#2,4:388\n329#2,11:393\n340#2,2:405\n13309#3:392\n13310#3:404\n*S KotlinDebug\n*F\n+ 1 AiSportExplainActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/ai/AiSportExplainActivity$Companion\n*L\n42#1:388,4\n42#1:393,11\n42#1:405,2\n42#1:392\n42#1:404\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Context context, int id, long taskId);

        private Companion() {
        }
    }

    public static final /* synthetic */ ActivityAiSportDetailBinding access$getBinding(AiSportExplainActivity aiSportExplainActivity) {
        return aiSportExplainActivity.getBinding();
    }

    private final native void checkLicense(Context context);

    private final native VideoPlayView getVideoView();

    /* JADX INFO: Access modifiers changed from: private */
    public final native AiSportExplainOnclickSet setUi(SportDongleMovement sportDongleMovement, SportDetailEntity sportDetailEntity);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();
}
