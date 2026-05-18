package com.geetest.core;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.text.TextUtils;
import com.geetest.core.p6;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class f6 {

    /* renamed from: a, reason: collision with root package name */
    public h6 f4301a;
    public Context b;
    public Network c;
    public ConnectivityManager d;
    public ConnectivityManager.NetworkCallback e;
    public d6 f;

    public final void a(j6 j6Var) {
        if (this.f4301a != h6.CU) {
            b(j6Var);
            return;
        }
        p6 p6Var = p6.a.f4357a;
        Context context = this.b;
        Network network = this.c;
        HashMap hashMap = new HashMap();
        String str = j6Var.f4341a;
        if (TextUtils.isEmpty(str)) {
            str = "1554778161153";
        }
        hashMap.put("appId", str);
        n6 n6Var = new n6(context, c.a((Map<String, String>) hashMap).insert(0, "https://nisportal.10010.com:9001/api?").toString());
        n6Var.b = network;
        n6Var.c = 8000;
        p6Var.a(n6Var, new b(j6Var));
    }

    public final void b(j6 j6Var) {
        String str;
        p6 p6Var = p6.a.f4357a;
        Context context = this.b;
        h6 h6Var = this.f4301a;
        Network network = this.c;
        int ordinal = h6Var.ordinal();
        if (ordinal == 0) {
            str = "https://msg.cmpassport.com/h5/getMobile";
        } else if (ordinal == 1) {
            str = "https://id6.me/gw/preuniq.do";
        } else if (ordinal != 2) {
            str = "";
        } else {
            HashMap hashMap = new HashMap();
            String str2 = j6Var.f4341a;
            if (TextUtils.isEmpty(str2)) {
                str2 = "1554778161153";
            }
            hashMap.put("appId", str2);
            str = c.a((Map<String, String>) hashMap).insert(0, j6Var.k + "?").toString();
        }
        o6 o6Var = new o6(context, str);
        o6Var.d = h6Var;
        o6Var.e = j6Var;
        o6Var.b = network;
        o6Var.c = 8000;
        p6Var.a(o6Var, new a());
    }

    public class b implements s6<String> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j6 f4303a;

        public b(j6 j6Var) {
            this.f4303a = j6Var;
        }

        @Override // com.geetest.core.s6
        public void a(String str, String str2) {
            String str3 = str2;
            if (TextUtils.isEmpty(str) || !str.equals("1")) {
                ((com.geetest.core.b) f6.this.f).a(c6.a(new k6("-40201", "China Unicom return invalid data.", str3)));
            } else {
                this.f4303a.k = str3 + "/api";
                f6.this.b(this.f4303a);
            }
        }

        @Override // com.geetest.core.s6
        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ((com.geetest.core.b) f6.this.f).a(c6.a(new k6(str, "Operator return invalid data.", str2)));
        }
    }

    public class a implements s6<i6> {
        public a() {
        }

        @Override // com.geetest.core.s6
        public void a(String str, i6 i6Var) {
            ConnectivityManager.NetworkCallback networkCallback;
            i6 i6Var2 = i6Var;
            f6 f6Var = f6.this;
            ConnectivityManager connectivityManager = f6Var.d;
            if (connectivityManager != null && (networkCallback = f6Var.e) != null) {
                connectivityManager.unregisterNetworkCallback(networkCallback);
            } else if (connectivityManager != null) {
                try {
                    ((Integer) ConnectivityManager.class.getDeclaredMethod("stopUsingNetworkFeature", Integer.TYPE, String.class).invoke(connectivityManager, 0, "enableHIPRI")).intValue();
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                }
            }
            int ordinal = f6.this.f4301a.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2 && (TextUtils.isEmpty(str) || !str.equals("1"))) {
                        ((com.geetest.core.b) f6.this.f).a(c6.a(new k6("-40201", "China Unicom return invalid data.", i6Var2.toString())));
                        return;
                    }
                } else if (TextUtils.isEmpty(str) || !str.equals("0")) {
                    ((com.geetest.core.b) f6.this.f).a(c6.a(new k6("-40301", "China Telecom return invalid data.", i6Var2.toString())));
                    return;
                }
            } else if (TextUtils.isEmpty(str) || !str.equals("103000")) {
                ((com.geetest.core.b) f6.this.f).a(c6.a(new k6("-40101", "China Mobile return invalid data.", i6Var2.toString())));
                return;
            }
            ((com.geetest.core.b) f6.this.f).a(new c6(e6.SUCCESS, i6Var2, null));
        }

        @Override // com.geetest.core.s6
        public void a(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ((com.geetest.core.b) f6.this.f).a(c6.a(new k6(str, "Operator return invalid data.", str2)));
        }
    }
}
