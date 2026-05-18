package com.xiaomi.onetrack.util.oaid.helpers;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.oaid.a.a;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    private static final String c = s.d(new byte[]{39, 106, 109, 106, 32, 80, Ascii.ETB, 12, 81, 85, 126, 34, 46, 92, 84, 73, 1, 71}, "f989d5");

    /* renamed from: a, reason: collision with root package name */
    public final LinkedBlockingQueue<IBinder> f12006a = new LinkedBlockingQueue<>(1);
    public ServiceConnection b = new ServiceConnection() { // from class: com.xiaomi.onetrack.util.oaid.helpers.ASUSDeviceIDHelper$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                a.this.f12006a.offer(iBinder, 1L, TimeUnit.SECONDS);
            } catch (Exception e) {
                p.a(s.d(new byte[]{118, 48, 99, 101, 119, 86, Ascii.ETB, 12, 81, 85, 126, 34, Byte.MAX_VALUE, 6, 90, 70, 86, 65}, "7c6633"), e.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    };

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0071 -> B:11:0x009e). Please report as a decompilation issue!!! */
    public String a(Context context) {
        IBinder poll;
        Intent intent = new Intent();
        intent.setAction(s.d(new byte[]{6, 91, 91, Ascii.ETB, 82, 74, Ascii.DC4, Ascii.SYN, Ascii.FS, 93, 68, 7, 75, 85, 85, 77, 90, 86, 15, 75, 115, 115, 116, 35, 54, 103, 105, 125, 122, 125}, "e46939"));
        intent.setComponent(new ComponentName(s.d(new byte[]{87, 9, 94, Ascii.SYN, 82, Ascii.DC2, Ascii.DC4, Ascii.SYN, Ascii.FS, 93, 68, 7, 26, 53, 70, 72, 67, 13, 4, 8, 87, 94, 67, 7, 70, Ascii.US, 119, 113, 119}, "4f383a"), s.d(new byte[]{82, 12, 94, Ascii.ESC, 2, 69, Ascii.DC4, Ascii.SYN, Ascii.FS, 93, 68, 7, Ascii.US, 48, 70, 69, 19, 90, 4, 8, 87, 94, 67, 7, 67, 26, 119, 124, 39, Ascii.CAN, 50, 16, 66, SignedBytes.MAX_POWER_OF_TWO, 91, 3, 92, 6, 93, 65, 2, 68, Ascii.CAN, 33, 123, 116, 100, 3, 67, Ascii.NAK, 90, 86, 6}, "1c35c6")));
        String str = "";
        try {
        } catch (Exception e) {
            p.a(c, e.getMessage());
        }
        if (context.bindService(intent, this.b, 1)) {
            try {
                try {
                    poll = this.f12006a.poll(1L, TimeUnit.SECONDS);
                } catch (Exception e2) {
                    p.a(c, e2.getMessage());
                    context.unbindService(this.b);
                }
                if (poll == null) {
                    return "";
                }
                str = new a.C1169a(poll).a();
                context.unbindService(this.b);
            } finally {
                try {
                    context.unbindService(this.b);
                } catch (Exception e3) {
                    p.a(c, e3.getMessage());
                }
            }
        }
        return str;
    }
}
