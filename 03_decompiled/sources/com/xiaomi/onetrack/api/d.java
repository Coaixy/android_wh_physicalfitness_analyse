package com.xiaomi.onetrack.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import com.google.common.base.Ascii;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f11894a;

    public d(c cVar) {
        this.f11894a = cVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Handler handler;
        Handler handler2;
        Handler handler3;
        try {
            handler = this.f11894a.d;
            if (handler != null) {
                String action = intent.getAction();
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                if (action.equals(ijiami_1011.s.s.s.d(new byte[]{88, 8, 86, 66, 89, 95, 5, 75, 91, 94, 67, 3, 87, Ascii.DC2, Ascii.FS, 81, 85, 66, 8, 10, 92, Ascii.RS, 100, 37, 107, 35, 119, 126, 105, 121, 47}, "9f2066"))) {
                    handler3 = this.f11894a.d;
                    handler3.sendEmptyMessageDelayed(100, 500L);
                } else if (action.equals(ijiami_1011.s.s.s.d(new byte[]{87, 91, 80, 68, 95, 81, 5, 75, 91, 94, 67, 3, 88, 65, 26, 87, 83, 76, 8, 10, 92, Ascii.RS, 100, 37, 100, 112, 113, 120, 111, 119, 39, 35}, "654608"))) {
                    handler2 = this.f11894a.d;
                    handler2.sendEmptyMessageDelayed(101, 500L);
                }
            }
        } catch (Throwable th) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{116, 19, 92, 85, 87, 85, 0, Ascii.SYN, 70, 125, 86, 8, 87, 6, 86, 70}, "6a3436"), ijiami_1011.s.s.s.d(new byte[]{67, 82, 75, 93, 1, 10, 51, 0, 81, 85, 94, 16, 85, 67, Ascii.EM, 76, 12, Ascii.SYN, 14, Ascii.DC2, 83, 82, 91, 3, 10, 17}, "0198dd") + th.getMessage());
        }
    }
}
