package com.xiaomi.onetrack.util.oaid.helpers;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.oaid.a.c;
import ijiami_1011.s.s.s;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedBlockingQueue<IBinder> f12011a = new LinkedBlockingQueue<>(1);
    public ServiceConnection b = new ServiceConnection() { // from class: com.xiaomi.onetrack.util.oaid.helpers.LenovoDeviceIDHelper$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                e.this.f12011a.offer(iBinder, 1L, TimeUnit.SECONDS);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    };

    public String a(Context context) {
        IBinder poll;
        context.getPackageName();
        Intent intent = new Intent();
        intent.setClassName(s.d(new byte[]{84, 13, 11, 77, Ascii.FS, 65, 8, 75, 86, 85, 65, 15, 84, 7, 15, 7, Ascii.NAK, 81, 19, 19, 91, 83, 82}, "7bfcf4"), s.d(new byte[]{90, 13, 91, Ascii.SYN, 74, 71, 8, 75, 86, 85, 65, 15, 90, 7, 95, 92, 67, 87, 19, 19, 91, 83, 82, 72, 125, 7, SignedBytes.MAX_POWER_OF_TWO, 81, 83, 87, 8, 1, 97, 85, 69, 16, 80, 1, 83}, "9b6802"));
        String str = "";
        try {
            if (context.bindService(intent, this.b, 1)) {
                try {
                    poll = this.f12011a.poll(1L, TimeUnit.SECONDS);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (poll == null) {
                    return "";
                }
                str = new c.a.C1170a(poll).a();
                try {
                    context.unbindService(this.b);
                } catch (Exception unused) {
                }
            }
            return str;
        } finally {
            try {
                context.unbindService(this.b);
            } catch (Exception unused2) {
            }
        }
    }
}
