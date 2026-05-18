package com.xiaomi.onetrack.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.Toast;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11980a = ijiami_1011.s.s.s.d(new byte[]{84}, "06348f");
    private static final String b = ijiami_1011.s.s.s.d(new byte[]{2, 91, 93, Ascii.EM, 78, 92, 0, 10, 95, 89, Ascii.EM, 9, 15, 81, 68, 69, 87, 86, 10, 75, 118, 117, 117, 51, 38}, "a40765");
    private static final String c = ijiami_1011.s.s.s.d(new byte[]{90, 9, 84, Ascii.RS, 76, 13, 0, 10, 95, 89, Ascii.EM, 9, 87, 3, 77, 66, 85, 7, 10, 75, 66, 85, 69, 11, 80, Ascii.NAK, 74, 89, 91, 10, Ascii.DC2, 75, 118, 117, 117, 51, 126, 57, 116, Byte.MAX_VALUE, 112, 33}, "9f904d");
    private static final String d = ijiami_1011.s.s.s.d(new byte[]{Ascii.RS, 5, 72, 10, 78, 91, 17, 0, 92, Ascii.US, 83, 3, 71, 13, 91, 6, 78, 67, 19, 12, 70, 85, 117, 7, 82, 15}, "1d8ca4");
    private static final String e = ijiami_1011.s.s.s.d(new byte[]{88, Ascii.NAK, 17, 69, 13, 77, 78}, "0ae57b");
    private static final String f = ijiami_1011.s.s.s.d(new byte[]{90, 77, Ascii.SYN, Ascii.DC4, SignedBytes.MAX_POWER_OF_TWO, 3, 78, 74}, "29bd39");
    private static final String g = ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 94, 89, Ascii.FS, 5, 95, 12}, "9302f0");
    private static volatile d h = null;
    private static final int i = 100;
    private final Context j;
    private Handler k = new e(this, Looper.getMainLooper());
    private BroadcastReceiver l = new f(this);

    private d() {
        Context b2 = com.xiaomi.onetrack.f.a.b();
        this.j = b2;
        a(b2);
    }

    public static d a() {
        if (h == null) {
            synchronized (d.class) {
                try {
                    if (h == null) {
                        h = new d();
                    }
                } finally {
                }
            }
        }
        return h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        Toast.makeText(this.j, str, 1).show();
    }

    private void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(b);
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this.l, intentFilter, c, null, 2);
            } else {
                context.registerReceiver(this.l, intentFilter, c, null);
            }
        } catch (Exception e2) {
            p.a(f11980a, ijiami_1011.s.s.s.d(new byte[]{19, 0, 95, 91, 66, 17, 4, Ascii.ETB, 118, 85, 85, 19, 6, 40, 87, 86, 84, 55, 4, 6, 87, 89, 65, 3, 19, 95, Ascii.CAN}, "ae821e") + e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt(ijiami_1011.s.s.s.d(new byte[]{87, 91, 93, 92}, "44995d"));
            String optString = jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{8, 83, 16, 65, 89, 95, 4}, "e6c288"));
            String optString2 = jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{74, 93, 65, 65, 9, SignedBytes.MAX_POWER_OF_TWO}, "8824e4"));
            boolean optBoolean = jSONObject.optBoolean(ijiami_1011.s.s.s.d(new byte[]{69, 19, 7, 83, 0, 68, Ascii.DC2}, "6fd0e7"));
            Message obtain = Message.obtain();
            obtain.what = 100;
            Bundle bundle = new Bundle();
            if (optInt == 0 && optBoolean) {
                bundle.putString(ijiami_1011.s.s.s.d(new byte[]{10, 15, 11, 77}, "bfe989"), optString2);
            } else {
                bundle.putString(ijiami_1011.s.s.s.d(new byte[]{13, 8, 15, 67}, "eaa7c0"), optString);
            }
            obtain.setData(bundle);
            this.k.sendMessage(obtain);
        } catch (JSONException e2) {
            p.b(f11980a, e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, String str3) {
        i.a(new g(this, str, str2, str3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str) {
        return !TextUtils.isEmpty(str) && str.endsWith(g);
    }
}
