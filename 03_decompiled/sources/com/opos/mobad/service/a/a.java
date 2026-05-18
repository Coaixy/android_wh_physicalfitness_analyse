package com.opos.mobad.service.a;

import com.igexin.push.core.b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Map<String, Long> f8658a = new ConcurrentHashMap();

    public long a(String str) {
        long j = 60000;
        try {
            if (!com.opos.cmn.an.d.a.a(str) && this.f8658a.containsKey(str)) {
                j = this.f8658a.get(str).longValue();
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("CommonConfig", "", (Throwable) e);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getRefreshTime posId=");
        if (str == null) {
            str = b.m;
        }
        sb.append(str);
        sb.append(",result=");
        sb.append(j);
        com.opos.cmn.an.f.a.b("CommonConfig", sb.toString());
        return j;
    }

    public void a(String str, int i) {
        try {
            if (!com.opos.cmn.an.d.a.a(str) && i > 0) {
                this.f8658a.put(str, Long.valueOf(i * 1000));
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("CommonConfig", "", (Throwable) e);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("setRefreshTime posId=");
        if (str == null) {
            str = b.m;
        }
        sb.append(str);
        sb.append(",refreshTime=");
        sb.append(i);
        com.opos.cmn.an.f.a.b("CommonConfig", sb.toString());
    }
}
