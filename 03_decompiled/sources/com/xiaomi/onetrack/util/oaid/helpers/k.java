package com.xiaomi.onetrack.util.oaid.helpers;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.oaid.a.f;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class k {
    private static final String c = s.d(new byte[]{103, 0, 11, SignedBytes.MAX_POWER_OF_TWO, 19, 11, 6, 33, 87, 70, 94, 5, 81, 40, 34, 123, 3, 9, 17, 0, SignedBytes.MAX_POWER_OF_TWO}, "4af3fe");

    /* renamed from: a, reason: collision with root package name */
    public final LinkedBlockingQueue<IBinder> f12018a = new LinkedBlockingQueue<>(1);
    public ServiceConnection b = new ServiceConnection() { // from class: com.xiaomi.onetrack.util.oaid.helpers.SamsungDeviceIDHelper$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                k.this.f12018a.offer(iBinder, 1L, TimeUnit.SECONDS);
            } catch (Exception e) {
                p.a(s.d(new byte[]{97, 80, 88, 67, 68, 87, 6, 33, 87, 70, 94, 5, 87, 120, 113, 120, 84, 85, 17, 0, SignedBytes.MAX_POWER_OF_TWO}, "215019"), e.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x005c -> B:11:0x0089). Please report as a decompilation issue!!! */
    public String a(Context context) {
        IBinder poll;
        Intent intent = new Intent();
        intent.setClassName(s.d(new byte[]{82, 91, 14, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, 5, 12, Ascii.SYN, 71, 94, 80, 72, 80, 90, 7, 75, 92, 13, 5, 75, 86, 85, 65, 15, 82, 81, 10, 93, SignedBytes.MAX_POWER_OF_TWO, 1, 19, 19, 91, 83, 82}, "14c93d"), s.d(new byte[]{81, 12, 92, Ascii.EM, 68, 3, 12, Ascii.SYN, 71, 94, 80, 72, 83, 13, 85, 69, 88, 11, 5, 75, 86, 85, 65, 15, 81, 6, 88, 83, 68, 7, 19, 19, 91, 83, 82, 72, 118, 6, 71, 94, 84, 7, 40, 1, 97, 85, 69, 16, 91, 0, 84}, "2c177b"));
        String str = "";
        try {
            try {
            } catch (Exception e) {
                String message = e.getMessage();
                p.a(c, message);
                context = message;
            }
            if (context.bindService(intent, this.b, 1)) {
                try {
                    poll = this.f12018a.poll(1L, TimeUnit.SECONDS);
                } catch (Exception e2) {
                    p.a(c, e2.getMessage());
                    context.unbindService(this.b);
                    context = context;
                }
                if (poll == null) {
                    return "";
                }
                str = new f.a(poll).a();
                context.unbindService(this.b);
                context = context;
            }
            return str;
        } finally {
            try {
                context.unbindService(this.b);
            } catch (Exception e3) {
                p.a(c, e3.getMessage());
            }
        }
    }
}
