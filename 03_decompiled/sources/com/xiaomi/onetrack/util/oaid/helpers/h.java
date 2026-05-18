package com.xiaomi.onetrack.util.oaid.helpers;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private static final String f12015a = s.d(new byte[]{47, SignedBytes.MAX_POWER_OF_TWO, 80, 92, 4, 119, 4, 19, 91, 83, 82, 47, 37, 125, 87, 89, Ascii.NAK, 86, 19}, "a525e3");

    public String a(Context context) {
        try {
            ContentProviderClient acquireContentProviderClient = context.getContentResolver().acquireContentProviderClient(Uri.parse(s.d(new byte[]{86, 12, 11, 67, 83, 95, Ascii.NAK, 95, Ascii.GS, Ascii.US, 84, 8, Ascii.ESC, 13, 16, 85, 95, 80, 79, 12, 86, 85, 89, Ascii.DC2, 92, Ascii.ETB, Ascii.FS, Ascii.CAN, 95, 85, 4, 11, 70, 89, 67, Ascii.US}, "5ce761")));
            Bundle call = acquireContentProviderClient.call(s.d(new byte[]{1, 3, SignedBytes.MAX_POWER_OF_TWO, 45, 116, 47, 37}, "ff4b5f"), null, null);
            acquireContentProviderClient.close();
            if (call.getInt(s.d(new byte[]{2, 95, 85, 4}, "a01a7c"), -1) == 0) {
                return call.getString(s.d(new byte[]{8, 85}, "a1de7d"));
            }
        } catch (Exception e) {
            p.a(f12015a, e.getMessage());
        }
        return "";
    }
}
