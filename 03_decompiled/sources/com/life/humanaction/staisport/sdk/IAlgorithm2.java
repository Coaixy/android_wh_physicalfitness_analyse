package com.life.humanaction.staisport.sdk;

import com.life.humanaction.staisport.algorithms.ObjectInfo;
import com.life.humanaction.staisport.entity.MonitorFrameIn;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IAlgorithm2 {
    MonitorFrameIn checkPoseReady(ObjectInfo[] objectInfoArr, int i, int i2);

    int counterNow(ObjectInfo[] objectInfoArr, int i);

    int getCounter();

    int[] getMis();

    boolean isInScreen(ObjectInfo[] objectInfoArr);
}
