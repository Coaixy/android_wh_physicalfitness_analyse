package com.opos.mobad.video.player.f;

import com.opos.mobad.model.data.AdItemData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f9732a = true;

    public static void a(boolean z) {
        f9732a = z;
    }

    public static boolean a(AdItemData adItemData) {
        com.opos.cmn.an.f.a.b("WifiPlayUtils", "sPlayRemindAtCellular=" + f9732a);
        boolean z = true;
        try {
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("WifiPlayUtils", "", (Throwable) e);
        }
        if (f9732a) {
            if (adItemData != null && !adItemData.v()) {
                f9732a = false;
            }
            com.opos.cmn.an.f.a.b("WifiPlayUtils", "checkPlayConfirm=" + z);
            return z;
        }
        z = false;
        com.opos.cmn.an.f.a.b("WifiPlayUtils", "checkPlayConfirm=" + z);
        return z;
    }
}
