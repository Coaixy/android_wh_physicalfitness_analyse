package com.byazt.jt;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.lx.ax;
import com.byazt.lx.e;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.tencent.smtt.sdk.TbsListener;
import java.net.InetAddress;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 664, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public k dm;
    public ix eb;
    public boolean k;
    public st l;
    public Context mi;
    public int q;
    public long ix = 0;
    public boolean re = false;
    public int lg = 0;
    public long m = 19700101000L;
    public int v = 0;
    public HashMap<String, Integer> sl = new HashMap<>();
    public HashMap<String, Integer> t = new HashMap<>();
    public int ax = 0;
    public HashMap<String, Integer> ek = new HashMap<>();
    public HashMap<String, Integer> e = new HashMap<>();
    public boolean iy = true;
    public Map<String, Integer> f = new HashMap();
    public Handler st = new Handler(Looper.getMainLooper()) { // from class: com.byazt.jt.eb.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 10000) {
                return;
            }
            eb.this.ix(message.arg1 != 0);
        }
    };

    private eb() {
    }

    private void lg() {
        SharedPreferences ix = com.byazt.nt.ix.ix(this.mi, st(), 0);
        this.lg = ix.getInt("tnc_probe_cmd", 0);
        this.m = ix.getLong("tnc_probe_version", 19700101000L);
    }

    private void m() {
        com.byazt.fa.l.ix("TNCManager", "resetTNCControlState");
        this.v = 0;
        this.sl.clear();
        this.t.clear();
        this.ax = 0;
        this.ek.clear();
        this.e.clear();
    }

    private boolean st(int i) {
        return i >= 200 && i < 400;
    }

    public k dm() {
        return this.dm;
    }

    public void eb() {
        this.f.clear();
    }

    public st ix() {
        return this.l;
    }

    public ix k() {
        return this.eb;
    }

    public boolean l() {
        return this.k;
    }

    public Map<String, String> mi() {
        l re = re();
        if (re != null) {
            return re.k;
        }
        return null;
    }

    public l re() {
        k kVar = this.dm;
        if (kVar != null) {
            return kVar.l();
        }
        return null;
    }

    private void ix(String str) {
        Map<String, String> mi;
        if (TextUtils.isEmpty(str) || (mi = mi()) == null || !mi.containsValue(str)) {
            return;
        }
        if (this.f.get(str) == null) {
            this.f.put(str, 1);
        } else {
            this.f.put(str, Integer.valueOf(this.f.get(str).intValue() + 1));
        }
    }

    private boolean k(String str) {
        Map<String, String> mi = mi();
        if (mi == null) {
            return false;
        }
        String str2 = mi.get(str);
        if (TextUtils.isEmpty(str2) || this.f.get(str2) == null || this.f.get(str2).intValue() < 3) {
            return false;
        }
        com.byazt.fa.l.ix("TNCManager", "handleHostMapping, TNC host faild num over limit: ".concat(String.valueOf(str)));
        return true;
    }

    private void l(String str) {
        if (!TextUtils.isEmpty(str) && this.f.containsKey(str)) {
            this.f.put(str, 0);
        }
    }

    public String st() {
        return "ttnet_tnc_config" + this.q;
    }

    public void st(boolean z) {
        this.k = z;
    }

    public void st(ix ixVar) {
        this.eb = ixVar;
    }

    public synchronized void st(Context context, boolean z) {
        try {
            if (!this.re) {
                this.mi = context;
                this.iy = z;
                this.dm = new k(context, z, this.q);
                if (z) {
                    lg();
                }
                com.byazt.fa.l.ix("TNCManager", "initTnc, isMainProc: " + z + " probeCmd: " + this.lg + " probeVersion: " + this.m);
                this.l = mi.st().st(this.q, this.mi);
                this.re = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(boolean z) {
        if (re() == null) {
            return;
        }
        com.byazt.fa.l.ix("TNCManager", "doUpdateRemote, ".concat(String.valueOf(z)));
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!z && this.ix + (r0.v * 1000) > elapsedRealtime) {
            com.byazt.fa.l.ix("TNCManager", "doUpdateRemote, time limit");
        } else {
            this.ix = elapsedRealtime;
            mi.st().st(this.q, this.mi).l();
        }
    }

    public eb(int i) {
        this.q = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String st(java.lang.String r7) {
        /*
            r6 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto Ld8
            java.lang.String r0 = "/network/get_network"
            boolean r0 = r7.contains(r0)
            if (r0 != 0) goto Ld8
            java.lang.String r0 = "/get_domains/v4"
            boolean r0 = r7.contains(r0)
            if (r0 != 0) goto Ld8
            java.lang.String r0 = "/ies/speed"
            boolean r0 = r7.contains(r0)
            if (r0 == 0) goto L20
            goto Ld8
        L20:
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L31
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = r1.getProtocol()     // Catch: java.lang.Throwable -> L31
            java.lang.String r0 = r1.getHost()     // Catch: java.lang.Throwable -> L2f
            goto L36
        L2f:
            r1 = move-exception
            goto L33
        L31:
            r1 = move-exception
            r2 = r0
        L33:
            com.byazt.hd.ax.st(r1)
        L36:
            boolean r1 = android.text.TextUtils.isEmpty(r2)
            if (r1 != 0) goto Ld8
            java.lang.String r1 = "http"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L4c
            java.lang.String r1 = "https"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto Ld8
        L4c:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L54
            goto Ld8
        L54:
            boolean r1 = r6.k(r0)
            java.lang.String r3 = "TNCManager"
            if (r1 == 0) goto L6a
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "handleHostMapping, TNC host faild num over limit: "
            java.lang.String r0 = r1.concat(r0)
            com.byazt.fa.l.ix(r3, r0)
            return r7
        L6a:
            java.util.Map r1 = r6.mi()
            if (r1 == 0) goto Lcb
            boolean r4 = r1.containsKey(r0)
            if (r4 != 0) goto L77
            goto Lcb
        L77:
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            boolean r4 = android.text.TextUtils.isEmpty(r1)
            if (r4 == 0) goto L84
            return r7
        L84:
            java.lang.String r4 = "handleHostMapping, match, origin: "
            java.lang.String r4 = r4.concat(r7)
            com.byazt.fa.l.ix(r3, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            java.lang.String r5 = "://"
            r4.append(r5)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            boolean r2 = r7.startsWith(r0)
            if (r2 == 0) goto Lbd
            java.lang.String r7 = r7.replaceFirst(r0, r1)
        Lbd:
            java.lang.String r0 = java.lang.String.valueOf(r7)
            java.lang.String r1 = "handleHostMapping, target: "
            java.lang.String r0 = r1.concat(r0)
            com.byazt.fa.l.ix(r3, r0)
            return r7
        Lcb:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "handleHostMapping, nomatch: "
            java.lang.String r0 = r1.concat(r0)
            com.byazt.fa.l.ix(r3, r0)
        Ld8:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.jt.eb.st(java.lang.String):java.lang.String");
    }

    private boolean ix(int i) {
        if (i < 100 || i >= 1000) {
            return true;
        }
        l re = re();
        return (re == null || TextUtils.isEmpty(re.t) || !re.t.contains(String.valueOf(i))) ? false : true;
    }

    public synchronized void st(ax axVar, e eVar) {
        URL url;
        if (axVar == null || eVar == null) {
            return;
        }
        if (this.iy) {
            if (com.byazt.fa.re.st(this.mi)) {
                try {
                    url = axVar.ix().st();
                } catch (Exception unused) {
                    url = null;
                }
                if (url == null) {
                    return;
                }
                String protocol = url.getProtocol();
                String host = url.getHost();
                String path = url.getPath();
                String st = st(axVar);
                int l = eVar.l();
                if ("http".equals(protocol) || "https".equals(protocol)) {
                    if (TextUtils.isEmpty(st)) {
                        return;
                    }
                    com.byazt.fa.l.ix("TNCManager", "onResponse, url: " + protocol + "://" + host + "#" + st + "#" + l);
                    l re = re();
                    if (re != null && re.ix) {
                        st(eVar, host);
                    }
                    if (re == null) {
                        return;
                    }
                    com.byazt.fa.l.ix("TNCManager", "onResponse, url matched: " + protocol + "://" + host + "#" + st + "#" + l + PPSLabelView.Code + this.v + "#" + this.sl.size() + "#" + this.t.size() + PPSLabelView.Code + this.ax + "#" + this.ek.size() + "#" + this.e.size());
                    if (l > 0) {
                        if (st(l)) {
                            if (this.v > 0 || this.ax > 0) {
                                m();
                            }
                            l(host);
                            return;
                        }
                        if (!ix(l)) {
                            this.ax++;
                            this.ek.put(path, 0);
                            this.e.put(st, 0);
                            if (this.ax >= re.dm && this.ek.size() >= re.lg && this.e.size() >= re.m) {
                                com.byazt.fa.l.ix("TNCManager", "onResponse, url doUpdate: " + protocol + "://" + host + "#" + st + "#" + l);
                                st(false, 0L);
                                m();
                            }
                            ix(host);
                        }
                    }
                }
            }
        }
    }

    private String st(ax axVar) {
        if (axVar == null || axVar.ix() == null || axVar.ix().st() == null) {
            return "";
        }
        try {
            return InetAddress.getByName(axVar.ix().st().getHost()).getHostAddress();
        } catch (Exception unused) {
            return "";
        }
    }

    public synchronized void st(ax axVar, Exception exc) {
        URL url;
        if (axVar != null) {
            if (axVar.ix() != null && exc != null) {
                if (this.iy) {
                    if (com.byazt.fa.re.st(this.mi)) {
                        try {
                            url = axVar.ix().st();
                        } catch (Exception unused) {
                            url = null;
                        }
                        if (url == null) {
                            return;
                        }
                        String protocol = url.getProtocol();
                        String host = url.getHost();
                        String path = url.getPath();
                        String st = st(axVar);
                        if ("http".equals(protocol) || "https".equals(protocol)) {
                            l re = re();
                            if (re == null) {
                                return;
                            }
                            com.byazt.fa.l.ix("TNCManager", "onError, url matched: " + protocol + "://" + host + "#" + st + "# " + this.v + "#" + this.sl.size() + "#" + this.t.size() + PPSLabelView.Code + this.ax + "#" + this.ek.size() + "#" + this.e.size());
                            this.v = this.v + 1;
                            this.sl.put(path, 0);
                            this.t.put(st, 0);
                            if (this.v >= re.eb && this.sl.size() >= re.re && this.t.size() >= re.mi) {
                                com.byazt.fa.l.ix("TNCManager", "onError, url doUpate: " + protocol + "://" + host + "#" + st);
                                st(false, 0L);
                                m();
                            }
                            ix(host);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0090 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void st(com.byazt.lx.e r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.jt.eb.st(com.byazt.lx.e, java.lang.String):void");
    }

    private void st(boolean z, long j) {
        if (this.st.hasMessages(10000)) {
            return;
        }
        Message obtainMessage = this.st.obtainMessage();
        obtainMessage.what = 10000;
        obtainMessage.arg1 = z ? 1 : 0;
        if (j > 0) {
            this.st.sendMessageDelayed(obtainMessage, j);
        } else {
            this.st.sendMessage(obtainMessage);
        }
    }
}
