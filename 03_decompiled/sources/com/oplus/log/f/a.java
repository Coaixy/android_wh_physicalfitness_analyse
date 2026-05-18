package com.oplus.log.f;

import android.util.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends b {
    @Override // com.oplus.log.f.b
    public void a(String str, String str2, boolean z, byte b) {
        if ((b >= b() || b() != -1) && z) {
            if ((com.oplus.log.b.c() || com.oplus.log.b.d()) && b == 5) {
                Log.e(str, str2);
            }
        }
    }
}
