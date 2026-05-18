package com.xiaomi.onetrack.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import com.google.common.base.Ascii;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f11895a;

    public e(c cVar) {
        this.f11895a = cVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Handler handler;
        Handler handler2;
        handler = this.f11895a.d;
        if (handler != null) {
            Intent intent2 = new Intent();
            intent2.putExtras(intent);
            Message obtain = Message.obtain();
            obtain.what = 10;
            obtain.obj = intent2;
            handler2 = this.f11895a.d;
            handler2.sendMessage(obtain);
            com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{38, 66, 12, 84, 5, 82, 0, Ascii.SYN, 70, 125, 86, 8, 5, 87, 6, 71}, "d0c5a1"), ijiami_1011.s.s.s.d(new byte[]{91, 81, 76, 103, 92, 5, 4, 12, 68, 85, 69}, "54859f"));
        }
    }
}
