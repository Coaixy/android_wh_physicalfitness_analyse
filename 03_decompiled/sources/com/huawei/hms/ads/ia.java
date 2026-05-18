package com.huawei.hms.ads;

import com.iab.omid.library.huawei.adsession.media.Position;
import com.iab.omid.library.huawei.adsession.media.VastProperties;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ia implements hn {
    private static boolean Code = hc.Code("com.iab.omid.library.huawei.adsession.media.VastProperties");
    private final hz B;
    private Float C;
    private final boolean I;
    private final boolean V;
    private final VastProperties Z;

    private ia(float f, boolean z, hz hzVar, VastProperties vastProperties) {
        this.V = false;
        this.C = Float.valueOf(0.0f);
        this.C = Float.valueOf(f);
        this.I = z;
        this.B = hzVar;
        this.Z = vastProperties;
    }

    public static ia Code(float f, boolean z, hz hzVar) {
        Position Code2;
        return new ia(f, z, hzVar, (hzVar == null || !Code() || (Code2 = hz.Code(hzVar)) == null) ? null : VastProperties.createVastPropertiesForSkippableMedia(f, z, Code2));
    }

    public VastProperties V() {
        return this.Z;
    }

    private ia(boolean z, hz hzVar, VastProperties vastProperties) {
        this.V = false;
        this.C = Float.valueOf(0.0f);
        this.I = z;
        this.B = hzVar;
        this.Z = vastProperties;
    }

    public static ia Code(boolean z, hz hzVar) {
        Position Code2;
        VastProperties vastProperties = null;
        if (!Code) {
            return null;
        }
        if (hzVar != null && hz.Code() && (Code2 = hz.Code(hzVar)) != null) {
            vastProperties = VastProperties.createVastPropertiesForNonSkippableMedia(z, Code2);
        }
        return new ia(z, hzVar, vastProperties);
    }

    public static boolean Code() {
        return Code;
    }
}
