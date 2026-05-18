package com.miui.zeus.mimo.sdk;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.jni.NativeUtils;
import com.miui.zeus.mimo.sdk.utils.MimoSdkInitHolder;
import kotlin.io.encoding.Base64;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class r5 implements n5 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6853a = ijiami_1011.s.s.s.d(new byte[]{65, 84}, "3aec8d");
    public static boolean b;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Application f6854a;

        public a(r5 r5Var, Application application) {
            this.f6854a = application;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (r5.b) {
                return;
            }
            boolean unused = r5.b = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(NativeUtils.a(ijiami_1011.s.s.s.d(new byte[]{119, 2, 6, 87, 88, Ascii.ESC, 45, 8, 100, 69, 110, 49, 124, SignedBytes.MAX_POWER_OF_TWO, Utf8.REPLACEMENT_BYTE, 52, 9, 92, 59, 38, 7, 68, 109, 49, 100, 67, 60, Base64.padSymbol, 102, 17, 3, 87, 6, 69, 109, 33, 90, 91, Utf8.REPLACEMENT_BYTE, 87, 1, Ascii.ETB, 56, 87, 11, 68, 123, 8, 94, 67, 60, 50, 13, Ascii.NAK, 0, 54, 7, 88}, "63ee4a")));
            intentFilter.addAction(NativeUtils.a(ijiami_1011.s.s.s.d(new byte[]{121, 7, 86, 1, 95, 75, 45, 8, 96, SignedBytes.MAX_POWER_OF_TWO, 84, 84, 126, 95, 87, 116, 102, 12, 59, 38, 7, 68, 109, 49, 106, 70, 108, 107, 97, 65, 3, 87, 6, 69, 109, 33, 84, 94, 111, 1, 6, 71, 56, 87, 11, 68, 123, 8, 80, 70, 108, 100, 10, 69, 0, 54, 7, 88}, "865331")));
            intentFilter.addAction(NativeUtils.a(ijiami_1011.s.s.s.d(new byte[]{37, 82, 85, 34, 6, 117, 51, 48, 120, 102, 101, 87, 93, 51, 101, 6, 14, 13, 59, 38, 7, 68, 86, 49, 85, Ascii.NAK, 125, 12, 95, 69, 5, 34, 100, 69, 110, 84, 93, Ascii.ETB, 125, 15, 91, SignedBytes.MAX_POWER_OF_TWO, 56, 50, 11, 68, 86, 53, 81, 11}, "dc1a30")));
            intentFilter.addAction(NativeUtils.a(ijiami_1011.s.s.s.d(new byte[]{117, 6, 84, 122, 80, 115, 51, 48, 120, 102, 101, 87, 13, 103, 98, 82, 60, 11, 59, 38, 7, 68, 86, 49, 5, 65, 124, 84, 9, 67, 5, 34, 100, 69, 110, 84, 13, 67, 124, 87, 13, 70, 56, 50, 11, 68, 86, 53, 1, 95}, "4709e6")));
            if (Build.VERSION.SDK_INT >= 33) {
                this.f6854a.registerReceiver(new b(), intentFilter, 2);
            } else {
                this.f6854a.registerReceiver(new b(), intentFilter);
            }
        }
    }

    public static final class b extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (context == null || intent == null) {
                return;
            }
            String action = intent.getAction();
            if (TextUtils.equals(action, NativeUtils.a(ijiami_1011.s.s.s.d(new byte[]{120, 82, 87, 0, 9, 77, 45, 8, 96, SignedBytes.MAX_POWER_OF_TWO, 84, 84, Byte.MAX_VALUE, 10, 86, 117, 48, 10, 59, 38, 7, 68, 109, 49, 107, 19, 109, 106, 55, 71, 3, 87, 6, 69, 109, 33, 85, 11, 110, 0, 80, 65, 56, 87, 11, 68, 123, 8, 81, 19, 109, 101, 92, 67, 0, 54, 7, 88}, "9c42e7"))) || TextUtils.equals(action, NativeUtils.a(ijiami_1011.s.s.s.d(new byte[]{37, 8, 81, 117, 86, 112, 51, 48, 120, 102, 101, 87, 93, 105, 103, 93, 58, 8, 59, 38, 7, 68, 86, 49, 85, 79, 121, 91, 15, SignedBytes.MAX_POWER_OF_TWO, 5, 34, 100, 69, 110, 84, 93, 77, 121, 88, 11, 69, 56, 50, 11, 68, 86, 53, 81, 81}, "d956c5")))) {
                com.miui.zeus.mimo.sdk.b.a(false);
                MimoSdkInitHolder.setDebugOnSetting(false);
                String str = r5.f6853a;
                ijiami_1011.s.s.s.d(new byte[]{122, 80, 15, 91, 65, 85, 10, 69, 65, 85, 67, 70, 83, 92, 0, 65, 85, 17, 14, 3, 84, 16, 68, 19, 84, 90, 7, 71, 65, 17}, "79b421");
                return;
            }
            if (TextUtils.equals(action, NativeUtils.a(ijiami_1011.s.s.s.d(new byte[]{32, 1, 1, 86, 13, Ascii.FS, 45, 8, 100, 69, 110, 49, 43, 67, 56, 53, 92, 91, 59, 38, 7, 68, 109, 49, 51, SignedBytes.MAX_POWER_OF_TWO, 59, 60, 51, Ascii.SYN, 3, 87, 6, 69, 109, 33, 13, 88, 56, 86, 84, 16, 56, 87, 11, 68, 123, 8, 9, SignedBytes.MAX_POWER_OF_TWO, 59, 51, 88, Ascii.DC2, 0, 54, 7, 88}, "a0bdaf"))) || TextUtils.equals(action, NativeUtils.a(ijiami_1011.s.s.s.d(new byte[]{35, 83, 2, 37, 83, 115, 51, 48, 120, 102, 101, 87, 91, 50, 50, 1, 91, 11, 59, 38, 7, 68, 86, 49, 83, Ascii.DC4, 42, 11, 10, 67, 5, 34, 100, 69, 110, 84, 91, Ascii.SYN, 42, 8, 14, 70, 56, 50, 11, 68, 86, 53, 87, 10}, "bbfff6")))) {
                com.miui.zeus.mimo.sdk.b.a(true);
                MimoSdkInitHolder.setDebugOnSetting(true);
                String str2 = r5.f6853a;
                ijiami_1011.s.s.s.d(new byte[]{44, 88, 15, 88, 16, 92, 10, 69, 65, 85, 67, 70, 5, 84, 0, 66, 4, Ascii.CAN, 14, 11, Ascii.DC2, 67, 66, 5, 2, 84, 17, 68}, "a1b7c8");
            }
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n5
    public void a(Application application) {
        if (com.miui.zeus.mimo.sdk.b.b == null) {
            com.miui.zeus.mimo.sdk.b.b = new u8(ijiami_1011.s.s.s.d(new byte[]{60, 92, 81, 105, 5, Ascii.SYN}, "c186ae"));
        }
        MimoSdkInitHolder.setDebugOnSetting(TextUtils.equals(com.miui.zeus.mimo.sdk.b.b.f6903a.getString(ijiami_1011.s.s.s.d(new byte[]{Base64.padSymbol, 14, 9, 110, 81, 70, 62, Ascii.SYN, 69}, "bcd155"), ijiami_1011.s.s.s.d(new byte[]{102, 95, 93, 57, 10, 94, 7}, "920fe8")), ijiami_1011.s.s.s.d(new byte[]{58, 85, 84, 109, 11, 19, 4, 11}, "e892dc")));
        o8.h.execute(new a(this, application));
    }
}
