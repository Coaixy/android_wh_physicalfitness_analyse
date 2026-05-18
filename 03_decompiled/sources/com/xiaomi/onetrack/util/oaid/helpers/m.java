package com.xiaomi.onetrack.util.oaid.helpers;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.oaid.a.g;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class m {
    private static final String d = s.d(new byte[]{110, 109, 119, 114, 82, 66, 8, 6, 87, 121, 115, 46, 81, 85, 66, 83, 69}, "492674");

    /* renamed from: a, reason: collision with root package name */
    public String f12020a = s.d(new byte[]{80, 88, 90, 77, 91, 82, 8, 1, Ascii.FS, 93, 68, 7}, "377c66");
    public final LinkedBlockingQueue<IBinder> b = new LinkedBlockingQueue<>(1);
    public ServiceConnection c = new ServiceConnection() { // from class: com.xiaomi.onetrack.util.oaid.helpers.ZTEDeviceIDHelper$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                m.this.b.offer(iBinder, 1L, TimeUnit.SECONDS);
            } catch (Exception e) {
                p.a(s.d(new byte[]{59, 101, 119, 39, 84, 16, 8, 6, 87, 121, 115, 46, 4, 93, 66, 6, 67}, "a12c1f"), e.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0096 -> B:14:0x00c3). Please report as a decompilation issue!!! */
    public String a(Context context) {
        IBinder poll;
        try {
            context.getPackageManager().getPackageInfo(this.f12020a, 0);
        } catch (Exception e) {
            p.a(d, e.getMessage());
        }
        String packageName = context.getPackageName();
        a(packageName, context);
        Intent intent = new Intent();
        intent.setClassName(s.d(new byte[]{91, 93, 90, Ascii.SYN, 12, 81, 8, 1, Ascii.FS, 93, 68, 7}, "8278a5"), s.d(new byte[]{0, 10, 95, Ascii.FS, 15, 81, 8, 1, Ascii.FS, 93, 68, 7, 77, Ascii.SYN, 87, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC4, 92, 2, 0, Ascii.FS, 125, 68, 7, 42, 1, 97, 87, 16, 67, 8, 6, 87}, "ce22b5"));
        intent.setAction(s.d(new byte[]{90, 12, 91, Ascii.CAN, 84, Ascii.SYN, 15, 75, 95, 67, 86, 72, 88, 0, 66, 95, 89, 13, 79, 7, 91, 94, 83, Ascii.DC2, 86, 77, 69, 83, 68, Ascii.NAK, 8, 6, 87}, "9c666c"));
        intent.putExtra(s.d(new byte[]{6, 88, 92, 75, 86, 66, 15, 75, 95, 67, 86, 72, Ascii.NAK, 86, 67, 4, 89, Ascii.EM, 17, 14, 85, 94, 86, 11, 0}, "e71e47"), packageName);
        String str = "";
        try {
            try {
            } finally {
                try {
                    context.unbindService(this.c);
                } catch (Exception e2) {
                    p.a(d, e2.getMessage());
                }
            }
        } catch (Exception e3) {
            String message = e3.getMessage();
            p.a(d, message);
            context = message;
        }
        if (context.bindService(intent, this.c, 1)) {
            try {
                poll = this.b.poll(1L, TimeUnit.SECONDS);
            } catch (Exception e4) {
                p.a(d, e4.getMessage());
                context.unbindService(this.c);
                context = context;
            }
            if (poll == null) {
                return "";
            }
            str = new g.a.C1173a(poll).b();
            context.unbindService(this.c);
            context = context;
        }
        return str;
    }

    private void a(String str, Context context) {
        Intent intent = new Intent();
        intent.setClassName(this.f12020a, s.d(new byte[]{1, 90, 11, 77, 15, 81, 8, 1, Ascii.FS, 93, 68, 7, 76, 70, 3, 17, Ascii.DC4, 92, 2, 0, Ascii.FS, 125, 68, 7, 41, 89, 53, 6, 16, 67, 8, 6, 87}, "b5fcb5"));
        intent.setAction(s.d(new byte[]{80, 10, 93, Ascii.EM, 91, Ascii.ETB, 15, 75, 95, 67, 86, 72, 82, 6, 68, 94, 86, 12, 79, Ascii.SYN, 70, 81, 69, Ascii.DC2, Ascii.GS, Ascii.SYN, 85, 69, 79, 11, 2, 0}, "3e079b"));
        intent.putExtra(s.d(new byte[]{86, 92, 84, Ascii.GS, 80, 69, 15, 75, 95, 67, 86, 72, 69, 82, 75, 82, 95, Ascii.RS, 17, 14, 85, 94, 86, 11, 80}, "539320"), str);
        try {
            intent.putExtra(s.d(new byte[]{86, 9, 11, 75, 6, 67, 15, 75, 95, 67, 86, 72, 69, 7, Ascii.DC4, 4, 9, Ascii.CAN, 19, 16, 92, 89, 89, Ascii.NAK, 80, Ascii.DC2}, "5ffed6"), true);
            context.startService(intent);
        } catch (Exception e) {
            p.a(d, e.getMessage());
        }
    }
}
