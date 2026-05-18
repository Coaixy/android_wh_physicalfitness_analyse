package com.life.humanaction.staisport.algorithms;

import com.life.humanaction.staisport.feed.DefaultFeed;
import com.life.humanaction.staisport.interfaces.IFeedManager;
import com.life.humanaction.staisport.sdk.AiSportEnum;
import com.life.humanaction.staisport.sdk.IFeedhm;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/JuniorFeedMangerImpl;", "Lcom/life/humanaction/staisport/interfaces/IFeedManager;", "()V", "getAlgorithm", "Lcom/life/humanaction/staisport/sdk/IFeedhm;", "sportEnum", "Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class JuniorFeedMangerImpl implements IFeedManager {
    @Override // com.life.humanaction.staisport.interfaces.IFeedManager
    @NotNull
    public IFeedhm getAlgorithm(@NotNull AiSportEnum sportEnum) {
        Intrinsics.checkNotNullParameter(sportEnum, "sportEnum");
        return new DefaultFeed();
    }
}
