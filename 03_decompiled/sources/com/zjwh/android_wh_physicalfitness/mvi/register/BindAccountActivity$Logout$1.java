package com.zjwh.android_wh_physicalfitness.mvi.register;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.register.BindAccountActivity$Logout$1", f = "BindAccountActivity.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindAccountActivity$Logout$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<String>>, Object> {
    int label;

    public BindAccountActivity$Logout$1(Continuation<? super BindAccountActivity$Logout$1> continuation) {
        super(1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final native Continuation<Unit> create(@NotNull Continuation<?> continuation);

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final native Object invoke(@Nullable Continuation<? super BasicBean<String>> continuation);

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final native Object invokeSuspend(@NotNull Object obj);
}
