package cn.fly.commons.cc;

import android.net.ConnectivityManager;
import android.net.Network;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class m implements s<m> {

    /* renamed from: a, reason: collision with root package name */
    private l f1225a;

    private ConnectivityManager.NetworkCallback a() {
        return new ConnectivityManager.NetworkCallback() { // from class: cn.fly.commons.cc.m.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                super.onAvailable(network);
                ArrayList<Object> arrayList = new ArrayList<>();
                arrayList.add(network);
                m.this.f1225a.a(cn.fly.commons.o.a("011NdkYe-fddd+d'di7gd9ff0gf"), arrayList);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                super.onLost(network);
                ArrayList<Object> arrayList = new ArrayList<>();
                arrayList.add(network);
                m.this.f1225a.a(cn.fly.commons.o.a("006Cdk5e@fedkfi[i"), arrayList);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                super.onUnavailable();
            }
        };
    }

    public void a(l lVar) {
        this.f1225a = lVar;
    }

    @Override // cn.fly.commons.cc.s
    public boolean a(m mVar, Class<m> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        Object obj;
        if ("setHandler".equals(str) && objArr.length == 1 && (obj = objArr[0]) != null && (obj instanceof l)) {
            mVar.a((l) obj);
        } else {
            if (!cn.fly.commons.o.a("019Xdi(eJdiKiSeg+fi!fgdkdjehedBdggFff,dc.eh").equals(str) || objArr.length != 0) {
                return false;
            }
            objArr2[0] = mVar.a();
        }
        return true;
    }
}
