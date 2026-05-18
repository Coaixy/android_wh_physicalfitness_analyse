package com.life.humanaction.staisport.sdk;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&J\u001e\u0010\n\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000b\u001a\u00020\bH&J\b\u0010\f\u001a\u00020\bH&J\b\u0010\r\u001a\u00020\u000eH&J\u0016\u0010\u000f\u001a\u00020\u00102\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0011"}, d2 = {"Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "", "checkPoseReady", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "", "drawViewHeight", "counterNow", "millsec", "getCounter", "getMis", "", "isInScreen", "", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IAlgorithm {
    @NotNull
    MonitorFrameIn checkPoseReady(@NotNull List<PointF> objectInfoArray, int drawViewWidth, int drawViewHeight);

    int counterNow(@NotNull List<PointF> objectInfoArray, int millsec);

    int getCounter();

    @NotNull
    int[] getMis();

    boolean isInScreen(@NotNull List<PointF> objectInfoArray);
}
