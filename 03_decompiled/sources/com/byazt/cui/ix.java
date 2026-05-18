package com.byazt.cui;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.alibaba.idst.nui.FileUtil;
import com.baidu.mobads.sdk.internal.a;
import com.byazt.cui.st;
import com.byazt.hd.ax;
import com.byazt.hd.re;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.lx.ax;
import com.byazt.lx.e;
import com.byazt.lx.ek;
import com.byazt.lx.m;
import com.byazt.lx.sl;
import com.byazt.xn.eb;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.openalliance.ad.constant.ba;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 155, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends st {
    public static final ConcurrentLinkedDeque<String> dm = new ConcurrentLinkedDeque<>();
    public long lg;
    public final String m;
    public String v;

    public ix(com.byazt.zm.st stVar, String str, String str2, JSONObject jSONObject, String str3, String str4) {
        super(stVar, str, str2, jSONObject, str3, str4);
        this.m = "index_censorship.json";
    }

    private boolean ix(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            com.byazt.fx.ix.st(str, str2);
            return true;
        } catch (Throwable th) {
            ax.st(th);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01a0 A[Catch: Exception -> 0x01b9, LOOP:0: B:72:0x01a0->B:74:0x01a8, LOOP_START, TryCatch #2 {Exception -> 0x01b9, blocks: (B:70:0x019c, B:72:0x01a0, B:74:0x01a8, B:76:0x01ac, B:78:0x01b4), top: B:69:0x019c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void eb() {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.cui.ix.eb():void");
    }

    public boolean k() {
        return false;
    }

    @Override // com.byazt.cui.st
    public void l() {
        if (dm.contains(this.ix)) {
            this.st.st(new Runnable() { // from class: com.byazt.cui.ix.3
                @Override // java.lang.Runnable
                public void run() {
                    ix.this.st(null, com.byazt.zm.k.ix(jf.getContext()), jf.getContext(), -1L, -1L);
                }
            });
        } else if (this.k.compareAndSet(false, true)) {
            this.st.st(new Runnable() { // from class: com.byazt.cui.ix.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ix.this.eb.set(true);
                        ix.this.eb();
                        ix.this.k.set(false);
                    } catch (Throwable th) {
                        ax.st(th);
                    }
                }
            });
        }
    }

    @Override // com.byazt.cui.st
    public void st(String str) {
    }

    @Override // com.byazt.cui.st
    public void st(final String str, final String str2) {
        com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.cui.ix.1
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(ba.D, str);
                    jSONObject.put("req_id", str2);
                } catch (Exception e) {
                    ax.st(e);
                }
                return com.byazt.ir.ix.ix().st("web_upload_start").ix(jSONObject.toString());
            }
        }, "web_upload_start");
    }

    @Override // com.byazt.cui.st
    public void ix(Context context, String str, com.byazt.zm.ix ixVar, WebResourceResponse webResourceResponse, m mVar, Map<String, Object> map) {
        try {
            if (com.byazt.zm.k.l()) {
                String st = st(context);
                String uri = ixVar.st().toString();
                String ix = mVar.ix();
                if (TextUtils.equals(ix.toLowerCase(), "javascript")) {
                    ix = "js";
                }
                File file = new File(st);
                if (!file.exists()) {
                    file.mkdirs();
                }
                String str2 = re.ix(uri) + FileUtil.FILE_EXTENSION_SEPARATOR + ix;
                File file2 = new File(st, str2);
                if (file2.exists()) {
                    file2.delete();
                    file2.createNewFile();
                }
                file2.getAbsolutePath();
                jf.ix().au();
                if (com.byazt.fx.st.st(webResourceResponse.getData(), st, str2, jf.ix().au())) {
                    st(this.re, str, mVar, str2, uri, ixVar.l(), map);
                }
            }
        } catch (Exception e) {
            ax.st(e);
            e.getMessage();
        }
    }

    public void st(final String str, final String str2, final long j, final String str3, final long j2, final long j3) {
        com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.cui.ix.2
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(ba.D, str);
                    jSONObject.put("req_id", str2);
                    jSONObject.put("duration", System.currentTimeMillis() - j);
                    jSONObject.put("weburl", str3);
                    jSONObject.put(OapsKey.KEY_SIZE, j2);
                    jSONObject.put("avail_mem", j3);
                } catch (Exception e) {
                    ax.st(e);
                }
                return com.byazt.ir.ix.ix().st("web_upload_finish").ix(jSONObject.toString());
            }
        }, "web_upload_finish");
    }

    @Override // com.byazt.cui.st
    public boolean st(WebView webView) {
        if (webView == null || dm.contains(this.ix)) {
            return true;
        }
        AtomicBoolean atomicBoolean = this.eb;
        return (atomicBoolean != null && atomicBoolean.get()) || this.st.ix().get() > 0;
    }

    @Override // com.byazt.cui.st
    public void st(Context context, String str, com.byazt.zm.ix ixVar, WebResourceResponse webResourceResponse, m mVar, Map<String, Object> map) {
        int i;
        if (com.byazt.zm.k.l()) {
            String uri = ixVar.st().toString();
            String ix = mVar.ix();
            if (TextUtils.equals(ix.toLowerCase(), "javascript")) {
                ix = "js";
            }
            String str2 = re.ix(uri) + FileUtil.FILE_EXTENSION_SEPARATOR + ix;
            if (TextUtils.isEmpty(ix)) {
                return;
            }
            HashMap<String, byte[]> hashMap = this.st.st().get(ix);
            if (hashMap == null) {
                hashMap = new HashMap<>();
                this.st.st().put(ix, hashMap);
            }
            ArrayList arrayList = new ArrayList();
            byte[] bArr = new byte[1024];
            InputStream data = webResourceResponse.getData();
            while (true) {
                try {
                    try {
                        i = 0;
                        if (data.read(bArr) == -1) {
                            break;
                        }
                        while (i < 1024) {
                            arrayList.add(Byte.valueOf(bArr[i]));
                            i++;
                        }
                    } catch (Exception e) {
                        ax.st(e);
                        if (data != null) {
                            try {
                                data.close();
                                return;
                            } catch (IOException e2) {
                                ax.st(e2);
                                return;
                            }
                        }
                        return;
                    }
                } catch (Throwable th) {
                    if (data != null) {
                        try {
                            data.close();
                        } catch (IOException e3) {
                            ax.st(e3);
                        }
                    }
                    throw th;
                }
            }
            byte[] bArr2 = new byte[arrayList.size()];
            while (i < arrayList.size()) {
                bArr2[i] = ((Byte) arrayList.get(i)).byteValue();
                i++;
            }
            if (arrayList.size() <= jf.ix().au() * 1048576) {
                hashMap.put(str2, bArr2);
                st(this.re, str, mVar, str2, uri, ixVar.l(), map);
            }
            try {
                data.close();
            } catch (IOException e4) {
                ax.st(e4);
            }
        }
    }

    private int ix(byte[] bArr, int i, File file) {
        if (i <= 0) {
            return -1;
        }
        return st(bArr, i - 1, file);
    }

    @Override // com.byazt.cui.st
    public void st(JSONObject jSONObject, String str, m mVar, String str2, String str3, Map<String, String> map, Map<String, Object> map2) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("name", str2);
            jSONObject2.putOpt("url", str3);
            if (map != null) {
                jSONObject2.putOpt("request_headers", new JSONObject(map));
            }
            if (mVar != null) {
                String lowerCase = mVar.toString().toLowerCase();
                if (lowerCase.contains("image")) {
                    st(jSONObject2, jSONObject, "sub_pic");
                    return;
                }
                if (!lowerCase.contains("js") && !lowerCase.contains("javascript")) {
                    if (lowerCase.contains("css")) {
                        st(jSONObject2, jSONObject, "css");
                        return;
                    } else {
                        if (lowerCase.contains(a.f)) {
                            st(jSONObject2, jSONObject, a.f);
                            return;
                        }
                        return;
                    }
                }
                st(jSONObject2, jSONObject, "js");
                return;
            }
            st(jSONObject2, jSONObject, "other");
        } catch (JSONException e) {
            ax.st(e);
        }
    }

    private void st(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        try {
            JSONArray optJSONArray = jSONObject2.optJSONArray(str);
            if (optJSONArray == null) {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                this.re.putOpt(str, jSONArray);
            } else {
                optJSONArray.put(jSONObject);
                this.re.putOpt(str, optJSONArray);
            }
        } catch (JSONException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.cui.st
    public void st() {
        try {
            this.re.putOpt(a.f, new JSONArray());
            this.re.putOpt("js", new JSONArray());
            this.re.putOpt("css", new JSONArray());
            this.re.putOpt("sub_pic", new JSONArray());
        } catch (JSONException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.cui.st
    public boolean st(m mVar) {
        try {
            Set<String> sp = jf.ix().sp();
            String str = mVar.st().trim().toLowerCase() + "/" + mVar.ix().trim().toLowerCase();
            Objects.toString(sp);
            return sp.contains(str);
        } catch (Exception e) {
            ax.st(e);
            return false;
        }
    }

    @Override // com.byazt.cui.st
    public void st(com.byazt.zm.ix ixVar, WebResourceResponse webResourceResponse, m mVar, st.InterfaceC0142st interfaceC0142st) {
        interfaceC0142st.st(true, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(File file, String str, Context context, long j, long j2) {
        try {
            com.byazt.fx.st.ix(str);
            if (file != null && file.exists()) {
                file.delete();
            }
            AtomicInteger atomicInteger = com.byazt.zm.k.st;
            int i = atomicInteger.get();
            if (i > 0) {
                atomicInteger.decrementAndGet();
            }
            if (i == 0) {
                com.byazt.fx.st.ix(com.byazt.zm.k.ix(context));
            }
            st(this.ix, this.l, this.lg, this.mi, j, j2);
        } catch (Exception e) {
            ax.st(e);
        }
    }

    private byte[] st(byte[] bArr, int i) {
        return com.byazt.nf.ix.st(bArr, i);
    }

    private String st(Context context) {
        String str = this.v;
        if (str != null) {
            return str;
        }
        try {
            String str2 = com.byazt.zm.k.ix(context) + File.separator + this.ix;
            this.v = str2;
            return str2;
        } catch (Exception e) {
            ax.st(e);
            StringBuilder sb = new StringBuilder();
            String str3 = File.separator;
            sb.append(str3);
            sb.append(".lp_cache");
            sb.append(str3);
            sb.append(this.ix);
            return sb.toString();
        }
    }

    private int st(byte[] bArr, int i, File file) {
        try {
            sl re = eb.st().ix().re();
            ek st = ek.st(m.st("multipart/form-data"), bArr, "file", file.getName());
            String aa = jf.ix().aa();
            String str = "?aid=" + dm.iy().i() + "&device_platform=android&device_type=android&source_type=union";
            e ix = re.st(new ax.st().st(aa + str).st(st).ix()).ix();
            if (ix.l() == 200) {
                JSONObject jSONObject = new JSONObject(ix.re().ix());
                int optInt = jSONObject.optInt("code");
                String optString = jSONObject.optString("msg");
                if (optInt == 0 && TextUtils.equals("success", optString)) {
                    return 200;
                }
                return ix(bArr, i, file);
            }
            return ix(bArr, i, file);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            th.getMessage();
            return ix(bArr, i, file);
        }
    }
}
