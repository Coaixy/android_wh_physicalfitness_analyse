package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.efs.sdk.base.Constants;
import com.igexin.push.g.s;
import java.util.Hashtable;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class cs extends lx<String, a> {
    private String f;
    private String g;
    private String h;
    private final String i;
    private boolean j;
    private String k;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public byte[] f2515a;
        public int b = -1;
        public String c = null;
        public boolean d = false;
    }

    public cs(Context context, String str) {
        super(context, str);
        this.g = "1.0";
        this.h = "0";
        this.i = "lastModified";
        this.j = false;
        this.k = null;
        ((lx) this).d = "/map/styles";
        ((lx) this).e = true;
    }

    @Override // com.amap.api.col.p0003nsl.lx
    public final /* bridge */ /* synthetic */ a a(String str) throws lw {
        return null;
    }

    public final void b(String str) {
        this.k = str;
    }

    @Override // com.amap.api.col.p0003nsl.lx
    public final String c() {
        return null;
    }

    public final void d(String str) {
        this.h = str;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getIPV6URL() {
        return dy.a(getURL());
    }

    @Override // com.amap.api.col.p0003nsl.dc, com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getParams() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("key", mf.f(((lx) this).c));
        if (this.j) {
            hashtable.put("sdkType", this.k);
        } else {
            hashtable.put("output", "bin");
        }
        hashtable.put("styleid", this.f);
        hashtable.put("protocol", this.g);
        hashtable.put("ispublic", "1");
        hashtable.put("lastModified", this.h);
        String a2 = mi.a();
        String a3 = mi.a(((lx) this).c, a2, ms.b(hashtable));
        hashtable.put("ts", a2);
        hashtable.put("scode", a3);
        return hashtable;
    }

    @Override // com.amap.api.col.p0003nsl.lx, com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getRequestHead() {
        mr a2 = dy.a();
        String b = a2 != null ? a2.b() : null;
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("User-Agent", x.c);
        hashtable.put("Accept-Encoding", Constants.CP_GZIP);
        hashtable.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", b, "3dmap"));
        hashtable.put("x-INFO", mi.a(((lx) this).c));
        hashtable.put("key", mf.f(((lx) this).c));
        hashtable.put("logversion", "2.1");
        return hashtable;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return "http://restsdk.amap.com/v4" + ((lx) this).d;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final boolean isSupportIPV6() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.amap.api.col.p0003nsl.lx
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a a(pb pbVar) throws lw {
        List<String> list;
        if (pbVar == null) {
            return null;
        }
        a a2 = a(pbVar.f3083a);
        a2.d = a2.f2515a != null;
        Map<String, List<String>> map = pbVar.b;
        if (map == null || !map.containsKey("lastModified") || (list = pbVar.b.get("lastModified")) == null || list.size() <= 0) {
            return a2;
        }
        a2.c = list.get(0);
        return a2;
    }

    public final void c(String str) {
        this.f = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.amap.api.col.p0003nsl.lx
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a a(byte[] bArr) throws lw {
        a aVar = new a();
        aVar.f2515a = bArr;
        if (this.j && bArr != null) {
            if (bArr.length == 0) {
                aVar.f2515a = null;
            } else if (bArr.length <= 1024) {
                try {
                    if (new String(bArr, s.b).contains("errcode")) {
                        aVar.f2515a = null;
                    }
                } catch (Exception e) {
                    nv.c(e, "CustomStyleRequest", "loadData");
                }
            }
        }
        return aVar;
    }

    public cs(Context context, String str, boolean z) {
        super(context, str);
        this.g = "1.0";
        this.h = "0";
        this.i = "lastModified";
        this.k = null;
        this.j = z;
        if (z) {
            ((lx) this).d = "/sdk/map/styles";
            this.isPostFlag = false;
        } else {
            ((lx) this).d = "/map/styles";
        }
        ((lx) this).e = true;
    }
}
