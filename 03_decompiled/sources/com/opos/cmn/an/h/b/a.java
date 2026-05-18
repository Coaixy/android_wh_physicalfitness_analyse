package com.opos.cmn.an.h.b;

import android.content.Context;
import android.media.AudioManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static AudioManager f7261a;

    public static AudioManager a(Context context) {
        if (f7261a == null && context != null) {
            f7261a = (AudioManager) context.getApplicationContext().getSystemService("audio");
        }
        return f7261a;
    }

    public static int b(Context context) {
        try {
            AudioManager a2 = a(context);
            if (a2 != null) {
                return a2.getStreamVolume(3);
            }
            return 0;
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("AudioMgrTool", "", e);
            return 0;
        }
    }
}
