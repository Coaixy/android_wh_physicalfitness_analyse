package com.yfanads.android.upload;

import com.yfanads.android.db.dao.b;
import com.yfanads.android.libs.net.NetCallBack;
import com.yfanads.android.model.EventData;
import com.yfanads.android.net.d;
import com.yfanads.android.utils.YFLog;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class c extends NetCallBack.NetCallBackString {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f12573a;
    public final /* synthetic */ d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, boolean z, ArrayList arrayList) {
        super(false, z);
        this.b = dVar;
        this.f12573a = arrayList;
    }

    @Override // com.yfanads.android.libs.net.NetCallBack
    /* renamed from: onFailure */
    public final void lambda$onError$0(int i, String str) {
        YFLog.high("ScheduledTask upload fail " + i);
        d dVar = this.b;
        synchronized (dVar) {
            dVar.b = false;
        }
        if (i == 99500) {
            d.b.f12541a.a(com.yfanads.android.net.a.TRACKER, false);
        }
    }

    @Override // com.yfanads.android.libs.net.NetCallBack
    /* renamed from: onResponse */
    public final void lambda$onSuccess$3(String str) {
        YFLog.high("ScheduledTask upload success " + Thread.currentThread().getName());
        d dVar = this.b;
        List<EventData> list = this.f12573a;
        dVar.getClass();
        try {
            int a2 = b.a.f12532a.a(list);
            if (a2 > -1) {
                YFLog.high("ScheduledTask deleteAndQueryData success, has " + a2 + " data ");
                dVar.f12574a.set(a2);
            } else {
                YFLog.high("ScheduledTask deleteAndQueryData fail");
            }
        } catch (Exception e) {
            YFLog.high("ScheduledTask doSuccess error: " + e.getMessage());
        }
        d dVar2 = this.b;
        synchronized (dVar2) {
            dVar2.b = false;
        }
        d.b.f12541a.a(com.yfanads.android.net.a.TRACKER, true);
    }
}
