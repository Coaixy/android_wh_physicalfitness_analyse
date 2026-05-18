package com.tianmu.c.l;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.listener.g;
import com.tianmu.biz.utils.f0;
import com.tianmu.biz.utils.f1;
import com.tianmu.biz.utils.w0;
import com.tianmu.c.p.o;
import com.tianmu.c.p.s;
import com.tianmu.config.ErrorConfig;
import com.tianmu.http.constant.HttpConstant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    protected final String f10687a;
    protected final com.tianmu.c.l.g.d b;
    protected Map<String, Object> c;
    protected Map<String, Object> d;
    private com.tianmu.c.l.g.d e = new C1089a(this);

    /* renamed from: com.tianmu.c.l.a$a, reason: collision with other inner class name */
    public class C1089a extends com.tianmu.c.l.g.d {
        final a b;

        public C1089a(a aVar) {
            this.b = aVar;
        }

        @Override // com.tianmu.c.l.g.d
        public void a(String str, String str2, Map<String, List<String>> map) {
            try {
                if (TextUtils.isEmpty(str)) {
                    com.tianmu.c.l.g.d dVar = this.b.b;
                    if (dVar != null) {
                        dVar.onRequestFailed(ErrorConfig.DATA_IS_NULL, ErrorConfig.MSG_DATA_IS_NULL);
                    }
                } else if (new JSONObject(str).optInt("code") == -1004 && this.b.f()) {
                    this.b.g();
                } else {
                    com.tianmu.c.l.g.d dVar2 = this.b.b;
                    if (dVar2 != null) {
                        dVar2.a(str, str2, map);
                    }
                }
            } catch (Exception unused) {
                com.tianmu.c.l.g.d dVar3 = this.b.b;
                if (dVar3 != null) {
                    dVar3.onRequestFailed(ErrorConfig.DATA_PARSING_CRASH, ErrorConfig.MSG_DATA_PARSING_CRASH);
                }
            }
        }

        @Override // com.tianmu.http.listener.SimpleHttpListener, com.tianmu.http.listener.HttpListener
        public void onRequestFailed(int i, String str) {
            super.onRequestFailed(i, str);
            com.tianmu.c.l.g.d dVar = this.b.b;
            if (dVar != null) {
                dVar.onRequestFailed(i, str);
            }
        }
    }

    public class b implements g {

        /* renamed from: a, reason: collision with root package name */
        final a f10688a;

        public b(a aVar) {
            this.f10688a = aVar;
        }

        @Override // com.tianmu.biz.listener.g
        public void a(int i, String str) {
            if (this.f10688a.d()) {
                return;
            }
            this.f10688a.a(i, str);
        }

        @Override // com.tianmu.biz.listener.g
        public void b() {
            this.f10688a.run();
        }
    }

    public a(String str, Map<String, Object> map, Map<String, Object> map2, com.tianmu.c.l.g.d dVar) {
        this.f10687a = str;
        this.c = map == null ? new HashMap<>(1) : map;
        this.d = map2;
        this.b = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        s.i().a();
        if (!d() && this.b != null) {
            a(ErrorConfig.KEYS_EXPIRE_AD_EMPTY_ERROR, "返回的广告数据为空");
        }
        s.i().b(new b(this));
    }

    public String a(String str) {
        return com.tianmu.c.e.e.a(str);
    }

    public abstract Map<String, Object> a();

    public abstract String b();

    public Map<String, String> b(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("x-tm-sdk-appid", TianmuSDK.getInstance().getAppId());
        hashMap.put("x-tm-sdk-version", TianmuSDK.getInstance().getSdkVersion());
        hashMap.put("x-tm-st", str);
        hashMap.put("x-tm-ts", o.h().c() + "");
        hashMap.put("x-tm-once", f1.a());
        if (c()) {
            hashMap.put("x-tm-sec-id", s.i().b());
        }
        return hashMap;
    }

    public boolean c() {
        return true;
    }

    public boolean d() {
        return true;
    }

    public void e() {
        Map<String, Object> map = this.c;
        if (map != null) {
            map.clear();
            this.c = null;
        }
        Map<String, Object> map2 = this.d;
        if (map2 != null) {
            map2.clear();
            this.d = null;
        }
    }

    public boolean f() {
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        try {
            if (this.f10687a == null) {
                return;
            }
            this.c.putAll(a());
            String a2 = f1.a();
            String b2 = com.tianmu.c.e.a.b(new JSONObject(this.c).toString(), a2);
            if (TextUtils.isEmpty(b2)) {
                str = "txPkts:907";
            } else {
                String a3 = a(a2);
                if (a3 != null) {
                    Map<String, String> b3 = b(a3);
                    b3.put("x-tm-sign", w0.a(a2, b3, a(this.d), b2));
                    b3.put(HttpConstant.CIBA_RESPONSE_HEADER, "1");
                    b3.put("User-Agent", b());
                    if (f.e().a() != null) {
                        f.e().a().a(this.f10687a, b2, b3, this.e, a2);
                    }
                    e();
                    return;
                }
                str = "rxPkts:4968";
            }
            f0.b(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String a(Map<String, Object> map) {
        if (map == null) {
            return "";
        }
        TreeMap treeMap = new TreeMap();
        treeMap.putAll(map);
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry entry : treeMap.entrySet()) {
            stringBuffer.append(((String) entry.getKey()) + ContainerUtils.KEY_VALUE_DELIMITER + entry.getValue());
            stringBuffer.append("&");
        }
        String stringBuffer2 = stringBuffer.toString();
        return stringBuffer2.endsWith("&") ? stringBuffer2.substring(0, stringBuffer2.lastIndexOf("&")) : stringBuffer2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str) {
        com.tianmu.c.l.g.d dVar = this.b;
        if (dVar != null) {
            dVar.onRequestFailed(i, str);
        }
    }
}
