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
import com.xiaomi.onetrack.util.oaid.a.d;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.security.MessageDigest;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class i {
    private static final String d = s.d(new byte[]{122, 12, 85, 101, 88, Ascii.ETB, Ascii.DC2, 33, 87, 70, 94, 5, 80, 43, 116, 125, 81, 14, 17, 0, SignedBytes.MAX_POWER_OF_TWO}, "5b054b");

    /* renamed from: a, reason: collision with root package name */
    public com.xiaomi.onetrack.util.oaid.a.d f12016a;
    public final LinkedBlockingQueue<IBinder> b = new LinkedBlockingQueue<>(1);
    public ServiceConnection c = new ServiceConnection() { // from class: com.xiaomi.onetrack.util.oaid.helpers.OnePlusDeviceIDHelper$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                i.this.b.offer(iBinder, 1L, TimeUnit.SECONDS);
            } catch (Exception e) {
                p.a(s.d(new byte[]{45, 95, 82, 102, 85, 19, Ascii.DC2, 33, 87, 70, 94, 5, 7, 120, 115, 126, 92, 10, 17, 0, SignedBytes.MAX_POWER_OF_TWO}, "b1769f"), e.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            i.this.f12016a = null;
        }
    };
    private String e;

    private boolean b(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(s.d(new byte[]{81, 13, 11, Ascii.ESC, 9, 81, Ascii.CAN, 17, 83, SignedBytes.MAX_POWER_OF_TWO, Ascii.EM, 9, 66, 7, 8, 92, 5}, "2bf5a4"), 0);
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
        intent.setComponent(new ComponentName(s.d(new byte[]{83, 89, 15, Ascii.FS, 11, 1, Ascii.CAN, 17, 83, SignedBytes.MAX_POWER_OF_TWO, Ascii.EM, 9, SignedBytes.MAX_POWER_OF_TWO, 83, 12, 91, 7}, "06b2cd"), s.d(new byte[]{80, 14, 89, 77, 94, 87, Ascii.CAN, 17, 83, SignedBytes.MAX_POWER_OF_TWO, Ascii.EM, 9, 67, 4, 90, 10, 82, Ascii.FS, 40, 1, 87, 94, 67, 15, 85, Ascii.CAN, 103, 6, 68, 68, 8, 6, 87}, "3a4c62")));
        intent.setAction(s.d(new byte[]{86, 7, Ascii.SYN, 10, 91, 13, 79, 6, 93, 93, Ascii.EM, 14, 82, Ascii.GS, Ascii.SYN, 2, 68, 77, 14, Ascii.NAK, 87, 94, 94, 2, Ascii.EM, 43, 50, 38, 122, 60, 40, 33, 109, 99, 114, 52, 97, 45, 33, 38}, "7dbc4c"));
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
                com.xiaomi.onetrack.util.oaid.a.d a2 = d.a.a(poll);
                this.f12016a = a2;
                str = a2 != null ? a(s.d(new byte[]{119, 98, 47, 125}, "87f9eb"), context) : "";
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
                p.a(d, e.getMessage());
                signatureArr = null;
            }
            if (signatureArr != null && signatureArr.length > 0) {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance(s.d(new byte[]{96, 45, 113, 8}, "3e09ac"));
                    if (messageDigest != null) {
                        byte[] digest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b : digest) {
                            sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                        }
                        str2 = sb.toString();
                    }
                } catch (Exception e2) {
                    p.a(d, e2.getMessage());
                }
            }
            this.e = str2;
        }
        return ((d.a.C1171a) this.f12016a).a(packageName, this.e, str);
    }
}
