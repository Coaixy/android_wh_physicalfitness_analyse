package com.hihonor.adsdk.base.mediation.comm.pi;

import androidx.annotation.Keep;
import com.hihonor.adsdk.base.mediation.comm.c.a;
import java.util.Map;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface LADI extends a, IBidding {
    int getECPM();

    String getECPMLevel();

    Map<String, Object> getExtraInfo();

    boolean isValid();
}
