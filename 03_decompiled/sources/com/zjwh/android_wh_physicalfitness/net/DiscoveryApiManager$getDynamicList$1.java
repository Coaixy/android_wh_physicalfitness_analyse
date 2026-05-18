package com.zjwh.android_wh_physicalfitness.net;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager$getDynamicList$1", f = "DiscoveryApiManager.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TIMESCALE_ENABLE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DiscoveryApiManager$getDynamicList$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<List<? extends DynamicBean>>>, Object> {
    final /* synthetic */ int $lastDynamicId;
    final /* synthetic */ int $offset;
    final /* synthetic */ int $pageNum;
    final /* synthetic */ int $pageSize;
    final /* synthetic */ int $topicId;
    final /* synthetic */ int $type;
    final /* synthetic */ int $uid;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryApiManager$getDynamicList$1(int i, int i2, int i3, int i4, int i5, int i6, int i7, Continuation<? super DiscoveryApiManager$getDynamicList$1> continuation) {
        super(1, continuation);
        this.$pageNum = i;
        this.$pageSize = i2;
        this.$type = i3;
        this.$lastDynamicId = i4;
        this.$uid = i5;
        this.$topicId = i6;
        this.$offset = i7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new DiscoveryApiManager$getDynamicList$1(this.$pageNum, this.$pageSize, this.$type, this.$lastDynamicId, this.$uid, this.$topicId, this.$offset, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super BasicBean<List<? extends DynamicBean>>> continuation) {
        return invoke2((Continuation<? super BasicBean<List<DynamicBean>>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            HashMap hashMapOf = MapsKt.hashMapOf(TuplesKt.to("pageNum", Boxing.boxInt(this.$pageNum)), TuplesKt.to("pageSize", Boxing.boxInt(this.$pageSize)), TuplesKt.to("type", Boxing.boxInt(this.$type)));
            int i3 = this.$lastDynamicId;
            if (i3 > 0) {
                hashMapOf.put("lastDynamicId", Boxing.boxInt(i3));
            }
            if (this.$type == 4) {
                hashMapOf.put("uid", Boxing.boxInt(this.$uid));
            } else {
                int i4 = this.$topicId;
                if (i4 != -1) {
                    hashMapOf.put("topicId", Boxing.boxInt(i4));
                }
            }
            if (this.$type == 3) {
                hashMapOf.put("unid", Boxing.boxInt(UserManager.getInstance().getUnId()));
            }
            if (this.$type == 5 && (i = this.$offset) > 0) {
                hashMapOf.put("offset", Boxing.boxInt(i));
            }
            DiscoveryServer discoveryServer = CommonServerManager.INSTANCE.getDiscoveryServer();
            RequestBody covertRequestBody = AppExtendKt.covertRequestBody((Map<?, ?>) hashMapOf);
            this.label = 1;
            obj = discoveryServer.getDynamicList(covertRequestBody, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@Nullable Continuation<? super BasicBean<List<DynamicBean>>> continuation) {
        return ((DiscoveryApiManager$getDynamicList$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
