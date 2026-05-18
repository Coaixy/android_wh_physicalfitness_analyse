package com.xiaomi.onetrack.util.oaid.helpers;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.common.base.Ascii;
import com.xiaomi.onetrack.util.oaid.a.b;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {
    private static final String c = s.d(new byte[]{122, 100, 124, 92, 67, 88, 2, 0, 123, 116, Byte.MAX_VALUE, 3, 94, 67, 93, 75}, "238951");

    /* renamed from: a, reason: collision with root package name */
    public final LinkedBlockingQueue<IBinder> f12010a = new LinkedBlockingQueue<>(1);
    public ServiceConnection b = new ServiceConnection() { // from class: com.xiaomi.onetrack.util.oaid.helpers.HWDeviceIDHelper$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                d.this.f12010a.offer(iBinder, 1L, TimeUnit.SECONDS);
            } catch (Exception e) {
                p.a(s.d(new byte[]{46, 98, 39, 84, 71, 81, 2, 0, 123, 116, Byte.MAX_VALUE, 3, 10, 69, 6, 67}, "f5c118"), e.getMessage());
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
        Intent intent = new Intent(s.d(new byte[]{90, 13, 12, 79, 19, 94, 5, 12, 65, Ascii.RS, 88, Ascii.SYN, 92, 12, 5, 4, 16, 88, 2, 0, Ascii.FS, Byte.MAX_VALUE, 103, 35, 119, 43, 37, 50, 57, 98, 36, 55, 100, 121, 116, 35}, "9baaf1"));
        intent.setPackage(s.d(new byte[]{87, 13, 95, 26, 89, 77, 0, Ascii.DC2, 87, 89, Ascii.EM, 14, 67, 11, 86}, "4b2418"));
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
                    poll = this.f12010a.poll(1L, TimeUnit.SECONDS);
                } catch (Exception e2) {
                    p.a(c, e2.getMessage());
                    context.unbindService(this.b);
                    context = context;
                }
                if (poll == null) {
                    return "";
                }
                str = new b.a(poll).a();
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
