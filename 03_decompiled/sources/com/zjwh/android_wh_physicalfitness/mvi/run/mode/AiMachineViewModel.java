package com.zjwh.android_wh_physicalfitness.mvi.run.mode;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.huawei.openalliance.ad.constant.br;
import com.tencent.connect.share.QzonePublish;
import com.tencent.smtt.sdk.TbsListener;
import com.zjwh.android_wh_physicalfitness.entity.MachineDetailEntity;
import com.zjwh.android_wh_physicalfitness.entity.MachineListBean;
import com.zjwh.android_wh_physicalfitness.entity.SportVideoInvalidAction;
import com.zjwh.android_wh_physicalfitness.entity.VideoFrameResult;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010!\u001a\u00020\"J(\u0010#\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010&0%0$2\u0012\b\u0002\u0010'\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010(J\u0016\u0010\u001f\u001a\u00020\"2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007J6\u0010*\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010+0%0$2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00142\u0010\u0010'\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010(J.\u0010/\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010+0%0$2\u0006\u0010.\u001a\u00020\u00142\u0010\u0010'\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010(R\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00060"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/AiMachineViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_videoFrameResult", "Landroidx/lifecycle/MutableLiveData;", "Lcom/zjwh/android_wh_physicalfitness/entity/VideoFrameResult;", "mInvalidActionRecordList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/SportVideoInvalidAction;", "getMInvalidActionRecordList", "()Ljava/util/List;", "setMInvalidActionRecordList", "(Ljava/util/List;)V", "mVideoPath", "", "getMVideoPath", "()Ljava/lang/String;", "setMVideoPath", "(Ljava/lang/String;)V", "pageNum", "", "getPageNum", "()I", "setPageNum", "(I)V", QzonePublish.PUBLISH_TO_QZONE_VIDEO_DURATION, "", "getVideoDuration", "()J", "videoFrameResult", "Landroidx/lifecycle/LiveData;", "getVideoFrameResult", "()Landroidx/lifecycle/LiveData;", "clearVideoFrame", "", "getRecordList", "Lkotlinx/coroutines/flow/Flow;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "Lcom/zjwh/android_wh_physicalfitness/entity/MachineListBean;", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "invalidActions", "loadMachineDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/MachineDetailEntity;", "isAI", "", "id", "loadMachineDetail2", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAiMachineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiMachineViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/mode/AiMachineViewModel\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n49#2:137\n51#2:141\n49#2:142\n51#2:146\n46#3:138\n51#3:140\n46#3:143\n51#3:145\n105#4:139\n105#4:144\n1549#5:147\n1620#5,3:148\n1#6:151\n*S KotlinDebug\n*F\n+ 1 AiMachineViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/mode/AiMachineViewModel\n*L\n63#1:137\n63#1:141\n89#1:142\n89#1:146\n63#1:138\n63#1:140\n89#1:143\n89#1:145\n63#1:139\n89#1:144\n127#1:147\n127#1:148,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiMachineViewModel extends ViewModel {

    @NotNull
    private final MutableLiveData<VideoFrameResult> _videoFrameResult;

    @Nullable
    private List<SportVideoInvalidAction> mInvalidActionRecordList;

    @Nullable
    private String mVideoPath;
    private int pageNum;

    @NotNull
    private final LiveData<VideoFrameResult> videoFrameResult;

    public AiMachineViewModel() {
        MutableLiveData<VideoFrameResult> mutableLiveData = new MutableLiveData<>();
        this._videoFrameResult = mutableLiveData;
        this.videoFrameResult = AppExtendKt.asLiveData(mutableLiveData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getRecordList$default(AiMachineViewModel aiMachineViewModel, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return aiMachineViewModel.getRecordList(httpCallback);
    }

    public final void clearVideoFrame() {
        this._videoFrameResult.setValue(null);
    }

    @Nullable
    public final List<SportVideoInvalidAction> getMInvalidActionRecordList() {
        return this.mInvalidActionRecordList;
    }

    @Nullable
    public final String getMVideoPath() {
        return this.mVideoPath;
    }

    public final int getPageNum() {
        return this.pageNum;
    }

    @NotNull
    public final Flow<HttpResult<MachineListBean>> getRecordList(@Nullable HttpCallback<MachineListBean> listener) {
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        int i = this.pageNum + 1;
        this.pageNum = i;
        return commonApiManager.getMachineList(i, listener);
    }

    public final long getVideoDuration() {
        VideoFrameResult value = this._videoFrameResult.getValue();
        if (value != null) {
            return value.getVideoDuration();
        }
        return 0L;
    }

    @NotNull
    public final LiveData<VideoFrameResult> getVideoFrameResult() {
        return this.videoFrameResult;
    }

    @NotNull
    public final Flow<HttpResult<MachineDetailEntity>> loadMachineDetail(boolean isAI, int id, @Nullable HttpCallback<MachineDetailEntity> listener) {
        final Flow<HttpResult<MachineDetailEntity>> machineDetail = isAI ? CommonApiManager.INSTANCE.getMachineDetail(id) : CommonApiManager.INSTANCE.getHisPhysicalDetail(id);
        return FlowKt.onEach(new Flow<HttpResult<? extends MachineDetailEntity>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail$$inlined$map$1

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AiMachineViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/mode/AiMachineViewModel\n+ 4 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n*L\n1#1,218:1\n50#2:219\n64#3,2:220\n66#3,4:229\n530#4,7:222\n*S KotlinDebug\n*F\n+ 1 AiMachineViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/mode/AiMachineViewModel\n*L\n65#1:222,7\n*E\n"})
            /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ AiMachineViewModel this$0;

                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail$$inlined$map$1$2", f = "AiMachineViewModel.kt", i = {}, l = {TbsListener.ErrorCode.RENAME_EXCEPTION}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, AiMachineViewModel aiMachineViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = aiMachineViewModel;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                @org.jetbrains.annotations.Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r13) {
                    /*
                        r11 = this;
                        boolean r0 = r13 instanceof com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r13
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail$$inlined$map$1$2$1 r0 = (com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail$$inlined$map$1$2$1 r0 = new com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail$$inlined$map$1$2$1
                        r0.<init>(r13)
                    L18:
                        java.lang.Object r13 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.throwOnFailure(r13)
                        goto Lb4
                    L2a:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L32:
                        kotlin.ResultKt.throwOnFailure(r13)
                        kotlinx.coroutines.flow.FlowCollector r13 = r11.$this_unsafeFlow
                        com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult r12 = (com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult) r12
                        boolean r2 = r12 instanceof com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Success
                        if (r2 == 0) goto Lab
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel r2 = r11.this$0
                        r4 = r12
                        com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult$Success r4 = (com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Success) r4
                        java.lang.Object r5 = r4.getResult()
                        com.zjwh.android_wh_physicalfitness.entity.MachineDetailEntity r5 = (com.zjwh.android_wh_physicalfitness.entity.MachineDetailEntity) r5
                        r6 = 0
                        if (r5 == 0) goto L89
                        java.lang.String r5 = r5.getViolationConfigJson()
                        if (r5 == 0) goto L89
                        com.zjwh.android_wh_physicalfitness.utils.AppExtendKt$toList$type$1 r7 = new com.zjwh.android_wh_physicalfitness.utils.AppExtendKt$toList$type$1
                        r7.<init>()
                        java.lang.reflect.Type r7 = r7.getType()
                        com.google.gson.Gson r8 = new com.google.gson.Gson
                        r8.<init>()
                        java.lang.Object r5 = r8.fromJson(r5, r7)
                        java.util.List r5 = (java.util.List) r5
                        java.util.ArrayList r7 = new java.util.ArrayList
                        r7.<init>()
                        java.util.Iterator r5 = r5.iterator()
                    L6e:
                        boolean r8 = r5.hasNext()
                        if (r8 == 0) goto L8a
                        java.lang.Object r8 = r5.next()
                        com.google.gson.JsonObject r8 = (com.google.gson.JsonObject) r8
                        com.google.gson.Gson r9 = new com.google.gson.Gson
                        r9.<init>()
                        java.lang.Class<com.zjwh.android_wh_physicalfitness.entity.SportVideoInvalidAction> r10 = com.zjwh.android_wh_physicalfitness.entity.SportVideoInvalidAction.class
                        java.lang.Object r8 = r9.fromJson(r8, r10)
                        r7.add(r8)
                        goto L6e
                    L89:
                        r7 = r6
                    L8a:
                        r2.setMInvalidActionRecordList(r7)
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel r2 = r11.this$0
                        java.lang.Object r4 = r4.getResult()
                        com.zjwh.android_wh_physicalfitness.entity.MachineDetailEntity r4 = (com.zjwh.android_wh_physicalfitness.entity.MachineDetailEntity) r4
                        if (r4 == 0) goto L9b
                        java.lang.String r6 = r4.getRecordVideoFile()
                    L9b:
                        r2.setMVideoPath(r6)
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel r2 = r11.this$0
                        java.util.List r2 = r2.getMInvalidActionRecordList()
                        java.lang.String r2 = java.lang.String.valueOf(r2)
                        com.zjwh.android_wh_physicalfitness.utils.AppExtendKt.log(r2)
                    Lab:
                        r0.label = r3
                        java.lang.Object r12 = r13.emit(r12, r0)
                        if (r12 != r1) goto Lb4
                        return r1
                    Lb4:
                        kotlin.Unit r12 = kotlin.Unit.INSTANCE
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            @Nullable
            public Object collect(@NotNull FlowCollector<? super HttpResult<? extends MachineDetailEntity>> flowCollector, @NotNull Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, this), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        }, new AiMachineViewModel$loadMachineDetail$2(listener, null));
    }

    @NotNull
    public final Flow<HttpResult<MachineDetailEntity>> loadMachineDetail2(int id, @Nullable HttpCallback<MachineDetailEntity> listener) {
        final Flow<HttpResult<MachineDetailEntity>> hisPhysicalDetail = CommonApiManager.INSTANCE.getHisPhysicalDetail(id);
        return FlowKt.onEach(new Flow<HttpResult<? extends MachineDetailEntity>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail2$$inlined$map$1

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AiMachineViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/mode/AiMachineViewModel\n+ 4 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n*L\n1#1,218:1\n50#2:219\n90#3,2:220\n92#3,4:229\n530#4,7:222\n*S KotlinDebug\n*F\n+ 1 AiMachineViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/mode/AiMachineViewModel\n*L\n91#1:222,7\n*E\n"})
            /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail2$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ AiMachineViewModel this$0;

                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail2$$inlined$map$1$2", f = "AiMachineViewModel.kt", i = {}, l = {TbsListener.ErrorCode.RENAME_EXCEPTION}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail2$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, AiMachineViewModel aiMachineViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = aiMachineViewModel;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                @org.jetbrains.annotations.Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r13) {
                    /*
                        r11 = this;
                        boolean r0 = r13 instanceof com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail2$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r13
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail2$$inlined$map$1$2$1 r0 = (com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail2$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail2$$inlined$map$1$2$1 r0 = new com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail2$$inlined$map$1$2$1
                        r0.<init>(r13)
                    L18:
                        java.lang.Object r13 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.throwOnFailure(r13)
                        goto Lb4
                    L2a:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L32:
                        kotlin.ResultKt.throwOnFailure(r13)
                        kotlinx.coroutines.flow.FlowCollector r13 = r11.$this_unsafeFlow
                        com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult r12 = (com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult) r12
                        boolean r2 = r12 instanceof com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Success
                        if (r2 == 0) goto Lab
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel r2 = r11.this$0
                        r4 = r12
                        com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult$Success r4 = (com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Success) r4
                        java.lang.Object r5 = r4.getResult()
                        com.zjwh.android_wh_physicalfitness.entity.MachineDetailEntity r5 = (com.zjwh.android_wh_physicalfitness.entity.MachineDetailEntity) r5
                        r6 = 0
                        if (r5 == 0) goto L89
                        java.lang.String r5 = r5.getViolationConfigJson()
                        if (r5 == 0) goto L89
                        com.zjwh.android_wh_physicalfitness.utils.AppExtendKt$toList$type$1 r7 = new com.zjwh.android_wh_physicalfitness.utils.AppExtendKt$toList$type$1
                        r7.<init>()
                        java.lang.reflect.Type r7 = r7.getType()
                        com.google.gson.Gson r8 = new com.google.gson.Gson
                        r8.<init>()
                        java.lang.Object r5 = r8.fromJson(r5, r7)
                        java.util.List r5 = (java.util.List) r5
                        java.util.ArrayList r7 = new java.util.ArrayList
                        r7.<init>()
                        java.util.Iterator r5 = r5.iterator()
                    L6e:
                        boolean r8 = r5.hasNext()
                        if (r8 == 0) goto L8a
                        java.lang.Object r8 = r5.next()
                        com.google.gson.JsonObject r8 = (com.google.gson.JsonObject) r8
                        com.google.gson.Gson r9 = new com.google.gson.Gson
                        r9.<init>()
                        java.lang.Class<com.zjwh.android_wh_physicalfitness.entity.SportVideoInvalidAction> r10 = com.zjwh.android_wh_physicalfitness.entity.SportVideoInvalidAction.class
                        java.lang.Object r8 = r9.fromJson(r8, r10)
                        r7.add(r8)
                        goto L6e
                    L89:
                        r7 = r6
                    L8a:
                        r2.setMInvalidActionRecordList(r7)
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel r2 = r11.this$0
                        java.lang.Object r4 = r4.getResult()
                        com.zjwh.android_wh_physicalfitness.entity.MachineDetailEntity r4 = (com.zjwh.android_wh_physicalfitness.entity.MachineDetailEntity) r4
                        if (r4 == 0) goto L9b
                        java.lang.String r6 = r4.getRecordVideoFile()
                    L9b:
                        r2.setMVideoPath(r6)
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel r2 = r11.this$0
                        java.util.List r2 = r2.getMInvalidActionRecordList()
                        java.lang.String r2 = java.lang.String.valueOf(r2)
                        com.zjwh.android_wh_physicalfitness.utils.AppExtendKt.log(r2)
                    Lab:
                        r0.label = r3
                        java.lang.Object r12 = r13.emit(r12, r0)
                        if (r12 != r1) goto Lb4
                        return r1
                    Lb4:
                        kotlin.Unit r12 = kotlin.Unit.INSTANCE
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail2$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            @Nullable
            public Object collect(@NotNull FlowCollector<? super HttpResult<? extends MachineDetailEntity>> flowCollector, @NotNull Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, this), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        }, new AiMachineViewModel$loadMachineDetail2$2(listener, null));
    }

    public final void setMInvalidActionRecordList(@Nullable List<SportVideoInvalidAction> list) {
        this.mInvalidActionRecordList = list;
    }

    public final void setMVideoPath(@Nullable String str) {
        this.mVideoPath = str;
    }

    public final void setPageNum(int i) {
        this.pageNum = i;
    }

    public final void getVideoFrameResult(@Nullable List<SportVideoInvalidAction> invalidActions) {
        String str = this.mVideoPath;
        if (str == null || str.length() == 0 || this._videoFrameResult.getValue() != null) {
            return;
        }
        List mutableListOf = CollectionsKt.mutableListOf(0L);
        if (invalidActions != null) {
            List<SportVideoInvalidAction> list = invalidActions;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((SportVideoInvalidAction) it.next()).getStartPosition()));
            }
            mutableListOf.addAll(arrayList);
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AiMachineViewModel$getVideoFrameResult$3(this, mutableListOf, null), 2, null);
    }
}
