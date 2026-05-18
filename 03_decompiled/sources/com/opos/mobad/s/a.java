package com.opos.mobad.s;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    public static void a(Context context, String str) {
        try {
            ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(str, str));
        } catch (Exception e) {
            com.opos.cmn.an.f.a.b("ClipboardUtils", "clip copy fail", e);
        }
    }
}
