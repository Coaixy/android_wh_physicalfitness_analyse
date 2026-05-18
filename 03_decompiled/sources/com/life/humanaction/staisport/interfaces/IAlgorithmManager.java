package com.life.humanaction.staisport.interfaces;

import com.life.humanaction.staisport.sdk.AiSportEnum;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/life/humanaction/staisport/interfaces/IAlgorithmManager;", "", "getAlgorithm", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "sportEnum", "Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IAlgorithmManager {
    @NotNull
    IAlgorithm getAlgorithm(@NotNull AiSportEnum sportEnum);
}
