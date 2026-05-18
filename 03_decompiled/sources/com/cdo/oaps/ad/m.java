package com.cdo.oaps.ad;

import com.cdo.oaps.ad.Launcher;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m {
    public static l a(String str) {
        return Launcher.Host.MK.equals(str) ? new n() : Launcher.Host.GC.equals(str) ? new k() : Launcher.Host.MK_OP.equals(str) ? new o() : new j();
    }
}
