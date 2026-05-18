package com.byazt.gfm;

import android.os.SystemClock;
import com.byazt.hd.ax;
import com.byazt.vmi.eb;
import com.byazt.ys.ek;
import com.byazt.ys.l;
import com.byazt.ys.p;
import com.byazt.ys.qj;
import com.byazt.ys.x;
import com.byazt.ys.y;
import com.igexin.push.core.b;
import com.igexin.push.g.s;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1747, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements st<com.byazt.vmi.st> {
    public static volatile boolean ix = true;
    public static volatile boolean st = false;
    public int l = 0;
    public int k = 0;

    private byte[] ix(List<com.byazt.vmi.st> list) {
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONObject l = l(list);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        try {
            try {
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                } catch (IOException e) {
                    ax.st(e);
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            gZIPOutputStream.write(l.toString().getBytes());
            gZIPOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            gZIPOutputStream2 = gZIPOutputStream;
            st("buildAdEventV3BodyRaw", "exception: " + e.toString());
            ax.st(e);
            if (gZIPOutputStream2 != null) {
                gZIPOutputStream2.close();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream2 = gZIPOutputStream;
            if (gZIPOutputStream2 != null) {
                try {
                    gZIPOutputStream2.close();
                } catch (IOException e4) {
                    ax.st(e4);
                }
            }
            throw th;
        }
        return byteArrayOutputStream.toByteArray();
    }

    private byte[] k(List<com.byazt.vmi.st> list) {
        try {
            return st(l.st(l(list)).toString());
        } catch (Throwable th) {
            st("buildAdEventV3Body2", "exception: " + th.toString());
            ax.st(th);
            return null;
        }
    }

    private JSONObject l(List<com.byazt.vmi.st> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("http_user_agent", x.ab());
            jSONObject.put("client_ip", x.i());
            jSONObject.put("header", p.ix());
            JSONArray jSONArray = new JSONArray();
            Iterator<com.byazt.vmi.st> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().ix);
            }
            jSONObject.put("event_v3", jSONArray);
            jSONObject.put("magic_tag", "ss_app_log");
            jSONObject.put("_gen_time", System.currentTimeMillis());
        } catch (JSONException e) {
            st("getAdEventV3Json", "exception: " + e.toString());
            ax.st(e);
        }
        return jSONObject;
    }

    @Override // com.byazt.gfm.st
    public boolean st() {
        com.byazt.ze.st re = y.re();
        return (com.byazt.cm.ix.ix().ix() || re == null || !re.getArmorLoadStatus()) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.byazt.vmi.eb st(java.lang.String r4, byte[] r5, boolean r6) {
        /*
            r3 = this;
            com.byazt.fvo.ix r0 = com.byazt.fvo.ix.st()
            com.byazt.kf.st r0 = r0.ix()
            com.byazt.rf.eb r0 = r0.ix()
            r0.st(r4)
            com.byazt.cm.st r4 = com.byazt.cm.st.v()
            java.lang.String r4 = r4.dm()
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            if (r1 != 0) goto L29
            java.lang.String r1 = "X-Tt-Env"
            r0.ix(r1, r4)
            java.lang.String r4 = "x-use-ppe"
            java.lang.String r1 = "1"
            r0.ix(r4, r1)
        L29:
            if (r6 == 0) goto L3c
            java.lang.String r4 = "x-pglcypher"
            java.lang.String r6 = "4"
            r0.ix(r4, r6)
            java.lang.String r4 = "Content-Encoding"
            java.lang.String r6 = "union_sdk_encode"
            r0.ix(r4, r6)
            java.lang.String r4 = "application/octet-stream"
            goto L3e
        L3c:
            java.lang.String r4 = "application/octet-stream;tt-data=a"
        L3e:
            java.lang.String r6 = "User-Agent"
            java.lang.String r1 = com.byazt.esl.ix.st
            r0.ix(r6, r1)
            r0.st(r4, r5)
            com.byazt.kf.ix r4 = r0.st()
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L99
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L61
            java.lang.String r1 = r4.eb()     // Catch: org.json.JSONException -> L61
            r0.<init>(r1)     // Catch: org.json.JSONException -> L61
            boolean r0 = r3.st(r0)     // Catch: org.json.JSONException -> L61
            if (r0 == 0) goto L99
            r0 = r5
            goto L9a
        L61:
            r0 = move-exception
            int r1 = r3.k
            int r2 = r1 + 1
            r3.k = r2
            r2 = 20
            if (r1 >= r2) goto L7f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "exception: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "doUploadApplogAdEvent"
            st(r2, r1)
        L7f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ignore:"
            r1.<init>(r2)
            java.lang.String r2 = r0.toString()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "uploadEvent"
            com.byazt.orw.ix.k(r2, r1)
            com.byazt.hd.ax.st(r0)
        L99:
            r0 = r6
        L9a:
            if (r4 == 0) goto La1
            int r1 = r4.ix()
            goto La2
        La1:
            r1 = r6
        La2:
            if (r0 != 0) goto Lab
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != r2) goto Lab
            java.lang.String r4 = "server say not success"
            goto Ld2
        Lab:
            if (r4 == 0) goto Lcf
            java.lang.String r5 = r4.l()
            if (r0 != 0) goto Lcd
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r5)
            java.lang.String r5 = "::"
            r2.append(r5)
            java.lang.String r4 = r4.eb()
            r2.append(r4)
            java.lang.String r4 = r2.toString()
        Lcb:
            r5 = r6
            goto Ld2
        Lcd:
            r4 = r5
            goto Lcb
        Lcf:
            java.lang.String r4 = "error unknown"
            goto Lcb
        Ld2:
            com.byazt.vmi.eb r6 = new com.byazt.vmi.eb
            r6.<init>(r0, r1, r4, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.gfm.ix.st(java.lang.String, byte[], boolean):com.byazt.vmi.eb");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.byazt.vmi.eb st(java.lang.String r5, byte[] r6) {
        /*
            r4 = this;
            com.byazt.fvo.ix r0 = com.byazt.fvo.ix.st()
            com.byazt.kf.st r0 = r0.ix()
            com.byazt.rf.eb r0 = r0.ix()
            r0.st(r5)
            com.byazt.cm.st r5 = com.byazt.cm.st.v()
            java.lang.String r5 = r5.dm()
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            if (r1 != 0) goto L29
            java.lang.String r1 = "X-Tt-Env"
            r0.ix(r1, r5)
            java.lang.String r5 = "x-use-ppe"
            java.lang.String r1 = "1"
            r0.ix(r5, r1)
        L29:
            java.lang.String r5 = "User-Agent"
            java.lang.String r1 = com.byazt.esl.ix.st
            r0.ix(r5, r1)
            java.lang.String r5 = "Content-Encoding"
            java.lang.String r1 = "union_sdk_encode"
            r0.ix(r5, r1)
            java.lang.String r5 = "application/json; charset=utf-8"
            r0.st(r5, r6)
            com.byazt.kf.ix r5 = r0.st()
            r6 = 1
            r0 = 0
            if (r5 == 0) goto L8d
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L55
            java.lang.String r2 = r5.eb()     // Catch: org.json.JSONException -> L55
            r1.<init>(r2)     // Catch: org.json.JSONException -> L55
            boolean r1 = r4.st(r1)     // Catch: org.json.JSONException -> L55
            if (r1 == 0) goto L8d
            r1 = r6
            goto L8e
        L55:
            r1 = move-exception
            int r2 = r4.k
            int r3 = r2 + 1
            r4.k = r3
            r3 = 20
            if (r2 >= r3) goto L73
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "exception: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "doUploadApplogAdEventV3"
            st(r3, r2)
        L73:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "ignore:"
            r2.<init>(r3)
            java.lang.String r3 = r1.toString()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "uploadEvent"
            com.byazt.orw.ix.k(r3, r2)
            com.byazt.hd.ax.st(r1)
        L8d:
            r1 = r0
        L8e:
            if (r5 == 0) goto L95
            int r2 = r5.ix()
            goto L96
        L95:
            r2 = r0
        L96:
            if (r1 != 0) goto L9f
            r3 = 200(0xc8, float:2.8E-43)
            if (r2 != r3) goto L9f
            java.lang.String r5 = "server say not success"
            goto Lc6
        L9f:
            if (r5 == 0) goto Lc3
            java.lang.String r6 = r5.l()
            if (r1 != 0) goto Lc1
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r6)
            java.lang.String r6 = "::"
            r3.append(r6)
            java.lang.String r5 = r5.eb()
            r3.append(r5)
            java.lang.String r5 = r3.toString()
        Lbf:
            r6 = r0
            goto Lc6
        Lc1:
            r5 = r6
            goto Lbf
        Lc3:
            java.lang.String r5 = "error unknown"
            goto Lbf
        Lc6:
            com.byazt.vmi.eb r0 = new com.byazt.vmi.eb
            r0.<init>(r1, r2, r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.gfm.ix.st(java.lang.String, byte[]):com.byazt.vmi.eb");
    }

    @Override // com.byazt.gfm.st
    public eb st(List<com.byazt.vmi.st> list) {
        eb st2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (list == null) {
            return null;
        }
        boolean z = true;
        try {
            if (list.isEmpty()) {
                return null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "--==-- v3: " + list.size());
            boolean st3 = st();
            byte[] st4 = st(list, st3);
            if (st4 != null && st4.length > 0) {
                st2 = st(com.byazt.cm.l.ix(), st4, st3);
            } else {
                st2 = st(com.byazt.cm.l.ix(), k(list));
            }
            if (list.size() < com.byazt.cm.ix.ix().ab()) {
                z = false;
            }
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            qj.st(st2.st, list.size(), st(z), elapsedRealtime2, st2.ix + "::" + st2.l);
            return st2;
        } catch (Throwable th) {
            int i = this.l;
            this.l = i + 1;
            if (i < 20) {
                st("uploadEvent", "exception: " + th.toString());
            }
            com.byazt.orw.ix.k("ReportNetApiImpl", "uploadEvent error:");
            ax.st(th);
            long elapsedRealtime3 = SystemClock.elapsedRealtime() - elapsedRealtime;
            qj.st(false, 0, st(z), elapsedRealtime3, "-1::" + th);
            return new eb(false, 509, "service_busy", false);
        }
    }

    private String st(boolean z) {
        if (ix) {
            ix = false;
            return "1";
        }
        if (st) {
            st = false;
            return "4";
        }
        if (z) {
            return "3";
        }
        return "2";
    }

    private byte[] st(List<com.byazt.vmi.st> list, boolean z) {
        byte[] st2;
        byte[] ix2 = ix(list);
        if (ix2 == null) {
            st("buildAdEventV3Body", "zipData is null");
        } else if (ix2.length <= 0) {
            st("buildAdEventV3Body", "zipData len 0");
        }
        com.byazt.ze.st re = y.re();
        if (z) {
            st2 = re.encrypt(ix2);
        } else {
            st2 = st(ix2, ix2.length);
        }
        if (st2 == null) {
            st("buildAdEventV3Body", "data is null");
        } else if (st2.length <= 0) {
            st("buildAdEventV3Body", "data len 0");
        }
        return st2;
    }

    private byte[] st(String str) {
        try {
            return str == null ? new byte[0] : str.getBytes(s.b);
        } catch (UnsupportedEncodingException unused) {
            return new byte[0];
        }
    }

    private byte[] st(byte[] bArr, int i) {
        if (bArr != null && i > 0) {
            try {
                if (bArr.length == i) {
                    return ek.st(bArr, i);
                }
            } catch (Throwable th) {
                st("encrypt", "exception: " + th.toString());
                ax.st(th);
                return null;
            }
        }
        StringBuilder sb = new StringBuilder("inputData is ");
        sb.append(bArr == null ? b.m : "0");
        st("encrypt", sb.toString());
        return null;
    }

    public static void st(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("ts", Long.valueOf(System.currentTimeMillis()));
            jSONObject.putOpt("v3_Id", str);
            jSONObject.putOpt("v3_err_msg", str2);
            qj.st(jSONObject);
        } catch (Throwable unused) {
        }
    }

    private boolean st(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.optInt("code") != 20000) {
                    return "success".equals(jSONObject.optString("message"));
                }
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
