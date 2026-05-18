package com.life.humanaction.staisport.algorithms;

import com.life.humanaction.staisport.interfaces.IFeedManager;
import com.life.humanaction.staisport.sdk.AiSportEnum;
import com.life.humanaction.staisport.sdk.IFeedhm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/FeedManager;", "", "type", "", "(I)V", "algorithmManager", "Lcom/life/humanaction/staisport/interfaces/IFeedManager;", "getAlgorithm", "Lcom/life/humanaction/staisport/sdk/IFeedhm;", "sportEnum", "Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "getAlgorithmManger", "Companion", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class FeedManager {
    private static final int INTERMEDIATE = 2;
    private static final int JUNIOR = 1;
    private static final int PRIMARY = 0;

    @Nullable
    private IFeedManager algorithmManager;

    public FeedManager(int i) {
        this.algorithmManager = getAlgorithmManger(i);
    }

    private final IFeedManager getAlgorithmManger(int type) {
        IFeedManager primaryFeedManagerImpl = type == 0 ? new PrimaryFeedManagerImpl() : new JuniorFeedMangerImpl();
        AiSDKExtKt.log(primaryFeedManagerImpl.toString());
        return primaryFeedManagerImpl;
    }

    @NotNull
    public final IFeedhm getAlgorithm(@NotNull AiSportEnum sportEnum) {
        Intrinsics.checkNotNullParameter(sportEnum, "sportEnum");
        IFeedManager iFeedManager = this.algorithmManager;
        Intrinsics.checkNotNull(iFeedManager);
        return iFeedManager.getAlgorithm(sportEnum);
    }
}
