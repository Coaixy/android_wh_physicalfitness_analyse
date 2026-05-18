package com.zjwh.android_wh_physicalfitness.mvi.home.fragment;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.igexin.sdk.PushConsts;
import com.zjwh.android_wh_physicalfitness.entity.BannerBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$setAdBanner$1", f = "SportFragment.kt", i = {0, 1, 2}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_QUERY, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_STALL_COUNTER, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_ACK_DELAY}, m = "invokeSuspend", n = {"$this$launch", PushConsts.KEY_SERVICE_PIT, PushConsts.KEY_SERVICE_PIT}, s = {"L$0", "L$0", "L$0"})
@SourceDebugExtension({"SMAP\nSportFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/fragment/SportFragment$setAdBanner$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,465:1\n1855#2:466\n1549#2:467\n1620#2,3:468\n1856#2:471\n*S KotlinDebug\n*F\n+ 1 SportFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/fragment/SportFragment$setAdBanner$1\n*L\n425#1:466\n427#1:467\n427#1:468,3\n425#1:471\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportFragment$setAdBanner$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<BannerBean> $banners;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SportFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SportFragment$setAdBanner$1(SportFragment sportFragment, List<? extends BannerBean> list, Continuation<? super SportFragment$setAdBanner$1> continuation) {
        super(2, continuation);
        this.this$0 = sportFragment;
        this.$banners = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        SportFragment$setAdBanner$1 sportFragment$setAdBanner$1 = new SportFragment$setAdBanner$1(this.this$0, this.$banners, continuation);
        sportFragment$setAdBanner$1.L$0 = obj;
        return sportFragment$setAdBanner$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0099  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$setAdBanner$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((SportFragment$setAdBanner$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
