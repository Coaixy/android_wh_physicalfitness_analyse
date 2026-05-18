package com.vivo.push.util;

import android.content.Context;
import com.vivo.push.h.u;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.NotifyArriveCallbackByUser;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f11727a;
    final /* synthetic */ o b;

    public p(o oVar, List list) {
        this.b = oVar;
        this.f11727a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InsideNotificationItem insideNotificationItem;
        long j;
        Context context;
        InsideNotificationItem insideNotificationItem2;
        long j2;
        int i;
        NotifyArriveCallbackByUser notifyArriveCallbackByUser;
        u.a aVar;
        insideNotificationItem = this.b.b;
        if (insideNotificationItem != null) {
            ad c = ad.c();
            j = this.b.c;
            c.a("com.vivo.push.notify_key", j);
            context = this.b.f11726a;
            List list = this.f11727a;
            insideNotificationItem2 = this.b.b;
            j2 = this.b.c;
            i = this.b.e;
            notifyArriveCallbackByUser = this.b.f;
            aVar = this.b.g;
            NotifyAdapterUtil.pushNotification(context, list, insideNotificationItem2, j2, i, notifyArriveCallbackByUser, aVar);
        }
    }
}
