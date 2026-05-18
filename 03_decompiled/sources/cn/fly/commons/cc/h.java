package cn.fly.commons.cc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class h extends BroadcastReceiver implements s<h> {

    /* renamed from: a, reason: collision with root package name */
    private l f1222a;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f1222a != null) {
            try {
                ArrayList<Object> arrayList = new ArrayList<>(1);
                arrayList.add(intent);
                this.f1222a.a("onReceive", arrayList);
            } catch (Throwable unused) {
            }
        }
    }

    public void a(l lVar) {
        this.f1222a = lVar;
    }

    @Override // cn.fly.commons.cc.s
    public boolean a(h hVar, Class<h> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        Object obj;
        if (!"setHandler".equals(str) || objArr.length != 1 || (obj = objArr[0]) == null || !(obj instanceof l)) {
            return false;
        }
        hVar.a((l) obj);
        return true;
    }
}
