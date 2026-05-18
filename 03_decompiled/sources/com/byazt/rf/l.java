package com.byazt.rf;

import android.net.Uri;
import android.text.TextUtils;
import com.byazt.lx.ax;
import com.byazt.lx.e;
import com.byazt.lx.iy;
import com.byazt.lx.mi;
import com.byazt.lx.re;
import com.byazt.lx.sl;
import com.byazt.lx.st;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 734, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends k {
    public com.byazt.lx.st dm;
    public boolean lg;
    public Map<String, String> m;
    public static final com.byazt.lx.st st = new st.C0213st().st().ix();
    public static final com.byazt.lx.st ix = new st.C0213st().ix();

    public l(sl slVar) {
        super(slVar);
        this.dm = st;
        this.lg = false;
        this.m = new HashMap();
    }

    public void st(String str, String str2) {
        if (str == null) {
            com.byazt.fa.eb.st("GetExecutor", "name cannot be null !!!");
        } else {
            this.m.put(str, str2);
        }
    }

    public void st(final com.byazt.ng.st stVar) {
        try {
            ax.st stVar2 = new ax.st();
            if (this.lg) {
                stVar2.st(this.re);
            } else {
                mi.st stVar3 = new mi.st();
                Uri parse = Uri.parse(this.re);
                stVar3.st(parse.getScheme());
                stVar3.ix(parse.getHost());
                String encodedPath = parse.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    stVar3.l(encodedPath);
                }
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.m.put(str, parse.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.m.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String encode = URLEncoder.encode(key, "UTF-8");
                        if (value == null) {
                            value = "";
                        }
                        stVar3.st(encode, URLEncoder.encode(value, "UTF-8"));
                    }
                }
                stVar2.st(stVar3.ix());
            }
            st(stVar2);
            stVar2.st(this.dm);
            stVar2.st((Object) ix());
            this.l.st(stVar2.st().ix()).st(new com.byazt.lx.l() { // from class: com.byazt.rf.l.1
                @Override // com.byazt.lx.l
                public void onFailure(com.byazt.lx.ix ixVar, IOException iOException) {
                    com.byazt.ng.st stVar4 = stVar;
                    if (stVar4 != null) {
                        stVar4.st(l.this, iOException);
                    }
                }

                @Override // com.byazt.lx.l
                public void onResponse(com.byazt.lx.ix ixVar, e eVar) throws IOException {
                    if (stVar != null) {
                        HashMap hashMap = new HashMap();
                        if (eVar != null) {
                            re mi = eVar.mi();
                            if (mi != null) {
                                for (int i = 0; i < mi.st(); i++) {
                                    hashMap.put(mi.st(i), mi.ix(i));
                                }
                            }
                            iy re = eVar.re();
                            stVar.st(l.this, new com.byazt.kf.ix(eVar.k(), eVar.l(), eVar.eb(), hashMap, re == null ? "" : re.ix(), eVar.ix(), eVar.st()));
                        }
                    }
                }
            });
        } catch (Throwable th) {
            if (com.byazt.fa.eb.st()) {
                com.byazt.hd.ax.st(th);
            }
            if (stVar != null) {
                stVar.st(this, new IOException(th.getMessage()));
            }
        }
    }

    @Override // com.byazt.rf.k
    public com.byazt.kf.ix st() {
        try {
            ax.st stVar = new ax.st();
            if (this.lg) {
                stVar.st(this.re);
            } else {
                mi.st stVar2 = new mi.st();
                Uri parse = Uri.parse(this.re);
                stVar2.st(parse.getScheme());
                stVar2.ix(parse.getHost());
                String encodedPath = parse.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    stVar2.l(encodedPath);
                }
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.m.put(str, parse.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.m.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String encode = URLEncoder.encode(key, "UTF-8");
                        if (value == null) {
                            value = "";
                        }
                        stVar2.st(encode, URLEncoder.encode(value, "UTF-8"));
                    }
                }
                stVar.st(stVar2.ix());
            }
            st(stVar);
            stVar.st(this.dm);
            stVar.st((Object) ix());
            e ix2 = this.l.st(stVar.st().ix()).ix();
            if (ix2 == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            re mi = ix2.mi();
            if (mi != null) {
                for (int i = 0; i < mi.st(); i++) {
                    hashMap.put(mi.st(i), mi.ix(i));
                }
            }
            iy re = ix2.re();
            return new com.byazt.kf.ix(ix2.k(), ix2.l(), ix2.eb(), hashMap, re != null ? re.ix() : "", ix2.ix(), ix2.st());
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            return null;
        }
    }
}
