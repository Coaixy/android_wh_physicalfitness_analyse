package com.xiaomi.onetrack.util.oaid.helpers;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.IBinder;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.oaid.a.e;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.security.MessageDigest;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class j {
    private static final String d = s.d(new byte[]{126, Ascii.DC2, 19, 10, 125, 81, Ascii.ETB, 12, 81, 85, 126, 34, 121, 7, 15, Ascii.NAK, 92, 70}, "1bce94");

    /* renamed from: a, reason: collision with root package name */
    public com.xiaomi.onetrack.util.oaid.a.e f12017a;
    public final LinkedBlockingQueue<IBinder> b = new LinkedBlockingQueue<>(1);
    public ServiceConnection c = new ServiceConnection() { // from class: com.xiaomi.onetrack.util.oaid.helpers.OppoDeviceIDHelper$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                j.this.b.offer(iBinder, 1L, TimeUnit.SECONDS);
            } catch (Exception e) {
                p.a(s.d(new byte[]{123, 70, 68, 91, 114, 92, Ascii.ETB, 12, 81, 85, 126, 34, 124, 83, 88, 68, 83, 75}, "464469"), e.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            j.this.f12017a = null;
        }
    };
    private String e;

    private boolean b(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(s.d(new byte[]{84, 89, 91, 26, 91, 7, Ascii.CAN, 17, 83, SignedBytes.MAX_POWER_OF_TWO, Ascii.EM, 9, 71, 83, 88, 93, 87}, "76643b"), 0);
            if (packageInfo == null) {
                return false;
            }
            return ((long) packageInfo.versionCode) >= 1;
        } catch (Exception e) {
            p.a(d, e.getMessage());
            return true;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0085 -> B:12:0x00af). Please report as a decompilation issue!!! */
    public String a(Context context) {
        String str;
        IBinder poll;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(s.d(new byte[]{80, 14, 88, 72, 11, 85, Ascii.CAN, 17, 83, SignedBytes.MAX_POWER_OF_TWO, Ascii.EM, 9, 67, 4, 91, 15, 7}, "3a5fc0"), s.d(new byte[]{84, 93, 8, Ascii.ETB, 93, 80, Ascii.CAN, 17, 83, SignedBytes.MAX_POWER_OF_TWO, Ascii.EM, 9, 71, 87, 11, 80, 81, Ascii.ESC, 40, 1, 87, 94, 67, 15, 81, 75, 54, 92, 71, 67, 8, 6, 87}, "72e955")));
        intent.setAction(s.d(new byte[]{84, 80, 77, 91, 91, 10, 79, 6, 93, 93, Ascii.EM, 14, 80, 74, 77, 83, 68, 74, 14, Ascii.NAK, 87, 94, 94, 2, Ascii.ESC, 124, 105, 119, 122, 59, 40, 33, 109, 99, 114, 52, 99, 122, 122, 119}, "53924d"));
        str = "";
        try {
        } catch (Exception e) {
            p.a(d, e.getMessage());
        }
        if (context.bindService(intent, this.c, 1)) {
            try {
                try {
                    poll = this.b.poll(1L, TimeUnit.SECONDS);
                } catch (Exception e2) {
                    p.a(d, e2.getMessage());
                    context.unbindService(this.c);
                }
                if (poll == null) {
                    try {
                        context.unbindService(this.c);
                    } catch (Exception e3) {
                        p.a(d, e3.getMessage());
                    }
                    return "";
                }
                com.xiaomi.onetrack.util.oaid.a.e a2 = e.a.a(poll);
                this.f12017a = a2;
                str = a2 != null ? a(s.d(new byte[]{46, 98, 124, 117}, "a75164"), context) : "";
                context.unbindService(this.c);
            } catch (Throwable th) {
                try {
                    context.unbindService(this.c);
                } catch (Exception e4) {
                    p.a(d, e4.getMessage());
                }
                throw th;
            }
        }
        return str;
    }

    private String a(String str, Context context) {
        Signature[] signatureArr;
        String packageName = context.getPackageName();
        if (this.e == null) {
            String str2 = null;
            try {
                signatureArr = context.getPackageManager().getPackageInfo(packageName, 64).signatures;
            } catch (Exception e) {
                e.printStackTrace();
                signatureArr = null;
            }
            if (signatureArr != null && signatureArr.length > 0) {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance(s.d(new byte[]{48, 43, 36, 84}, "ccee63"));
                    if (messageDigest != null) {
                        byte[] digest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b : digest) {
                            sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                        }
                        str2 = sb.toString();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            this.e = str2;
        }
        return ((e.a.C1172a) this.f12017a).a(packageName, this.e, str);
    }
}
