package com.opos.cmn.biz.ststrategy.impl;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.pw.BaseConstants;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.net.HttpHeaders;
import com.opos.cmn.an.c.c;
import com.opos.cmn.an.j.a;
import com.opos.cmn.an.j.b;
import com.opos.cmn.biz.a.e;
import com.opos.cmn.biz.ststrategy.StStrategyManager;
import com.opos.cmn.biz.ststrategy.UpdateParams;
import com.opos.cmn.biz.ststrategy.entity.DataEntity;
import com.opos.cmn.biz.ststrategy.entity.MetaEntity;
import com.opos.cmn.biz.ststrategy.entity.STConfigEntity;
import com.opos.cmn.biz.ststrategy.listener.UpdateSTConfigListener;
import com.opos.cmn.biz.ststrategy.utils.d;
import com.opos.cmn.biz.ststrategy.utils.f;
import com.opos.cmn.func.a.a.d;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a implements com.opos.cmn.biz.ststrategy.interfaces.a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f7352a = "a";
    private static ConcurrentHashMap<String, AtomicBoolean> c = new ConcurrentHashMap<>();
    private static volatile com.opos.cmn.an.j.a d = null;
    private static final byte[] e = new byte[1];
    private Context b;

    public a(Context context) {
        this.b = context;
    }

    private Map<String, String> c() {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-type", "application/json");
        hashMap.put(HttpHeaders.ACCEPT_CHARSET, "UTF-8");
        hashMap.put("Connection", HttpHeaders.KEEP_ALIVE);
        hashMap.put("Route-Data", e.a(this.b));
        return hashMap;
    }

    private void d() {
        if (d == null) {
            synchronized (e) {
                try {
                    if (d == null) {
                        d = new a.C0843a().a(1).b(1).a("cmn_strategy_single").a();
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(Context context, String str) {
        boolean z = (context == null || TextUtils.isEmpty(str) || d.d(context, str) != 0) ? false : true;
        com.opos.cmn.an.f.a.b(f7352a, "isFirstSupplyReq result:" + z);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(JSONObject jSONObject) {
        int i = -1;
        if (jSONObject != null && jSONObject.has("code") && !jSONObject.isNull("code")) {
            try {
                int i2 = jSONObject.getInt("code");
                if (i2 == 0) {
                    i = 0;
                } else if (-3 == i2) {
                    i = -3;
                }
            } catch (JSONException e2) {
                com.opos.cmn.an.f.a.c(f7352a, "", e2);
            }
        }
        String str = f7352a;
        StringBuilder sb = new StringBuilder();
        sb.append("isResponseOKByCode result ");
        sb.append(i == 0);
        com.opos.cmn.an.f.a.b(str, sb.toString());
        return i;
    }

    private synchronized AtomicBoolean b(String str) {
        AtomicBoolean atomicBoolean;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (c.containsKey(str)) {
                atomicBoolean = c.get(str);
            } else {
                AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                c.put(str, atomicBoolean2);
                atomicBoolean = atomicBoolean2;
            }
            return atomicBoolean;
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean d(Context context, String str) {
        boolean z = false;
        if (context != null && !TextUtils.isEmpty(str)) {
            long e2 = d.e(context, str);
            if (0 != e2) {
                if (System.currentTimeMillis() - e2 < d.c(context) * 60000) {
                    z = true;
                }
            }
            com.opos.cmn.an.f.a.b(f7352a, "isWithinDTLimitTime firstInDTLimit:" + e2 + ", result :" + z);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(UpdateSTConfigListener updateSTConfigListener) {
        if (updateSTConfigListener != null) {
            updateSTConfigListener.onNotNeedUpdate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(UpdateSTConfigListener updateSTConfigListener) {
        if (updateSTConfigListener != null) {
            updateSTConfigListener.onSuccess();
        }
    }

    private boolean c(Context context, String str) {
        boolean z;
        if (context != null && !TextUtils.isEmpty(str)) {
            long d2 = d.d(context, str);
            if (0 != d2) {
                if (System.currentTimeMillis() - d2 > d.d(context) * 60000) {
                    z = true;
                    com.opos.cmn.an.f.a.b(f7352a, "isInBlackList :" + z + ",dataType :" + str);
                    return z;
                }
            }
        }
        z = false;
        com.opos.cmn.an.f.a.b(f7352a, "isInBlackList :" + z + ",dataType :" + str);
        return z;
    }

    @Override // com.opos.cmn.biz.ststrategy.interfaces.a
    public STConfigEntity a() {
        return com.opos.cmn.biz.ststrategy.utils.e.a(this.b);
    }

    private com.opos.cmn.func.a.a.d a(String str, String str2, boolean z) {
        try {
            return new d.a().b(str2).a(c()).a("POST").a(a(str, z)).a();
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.c(f7352a, "getSTConfigNetRequest fail", e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final String str, final UpdateSTConfigListener updateSTConfigListener) {
        String str2 = f7352a;
        com.opos.cmn.an.f.a.a(str2, "update STConfigs by dataType begin======" + str);
        if (TextUtils.isEmpty(str)) {
            com.opos.cmn.an.f.a.b(str2, "updateSTConfigsByDataType Params dataType is null");
            a(updateSTConfigListener);
            return;
        }
        AtomicBoolean b = b(str);
        if (b == null || !b.compareAndSet(false, true)) {
            com.opos.cmn.an.f.a.a(str2, "already update stConfig by dataType, do nothing!!!");
            c(updateSTConfigListener);
        } else {
            com.opos.cmn.an.f.a.b(str2, "has no initted.init!!!");
            try {
                if (a(this.b, str)) {
                    a(str, false, new com.opos.cmn.biz.ststrategy.listener.a() { // from class: com.opos.cmn.biz.ststrategy.impl.a.3
                        @Override // com.opos.cmn.biz.ststrategy.listener.a
                        public void a() {
                            a.this.a(updateSTConfigListener);
                        }

                        @Override // com.opos.cmn.biz.ststrategy.listener.a
                        public void a(com.opos.cmn.func.a.a.e eVar) {
                            JSONObject a2 = com.opos.cmn.biz.ststrategy.utils.e.a(a.this.b, eVar);
                            int a3 = a.this.a(a2);
                            if (a3 == 0) {
                                if (com.opos.cmn.biz.ststrategy.utils.e.b(a.this.b, a2)) {
                                    a.this.b(updateSTConfigListener);
                                    return;
                                }
                            } else if (a3 == -3) {
                                long currentTimeMillis = System.currentTimeMillis();
                                a aVar = a.this;
                                if (aVar.e(aVar.b, str)) {
                                    com.opos.cmn.an.f.a.b(a.f7352a, "set first Req dataType:" + str + ",currTime=" + currentTimeMillis);
                                    com.opos.cmn.biz.ststrategy.utils.d.c(a.this.b, str, currentTimeMillis);
                                }
                                com.opos.cmn.biz.ststrategy.utils.d.d(a.this.b, str, currentTimeMillis);
                            }
                            a.this.a(updateSTConfigListener);
                        }
                    });
                } else {
                    a(updateSTConfigListener);
                }
                b.set(false);
            } catch (Throwable th) {
                b.set(false);
                throw th;
            }
        }
        com.opos.cmn.an.f.a.b(str2, "update STConfigs by dataType end:" + str);
    }

    private boolean b(Context context, String str) {
        STConfigEntity a2;
        DataEntity dataEntity;
        Map<String, MetaEntity> map;
        boolean z = (context == null || TextUtils.isEmpty(str) || (a2 = com.opos.cmn.biz.ststrategy.utils.e.a()) == null || (dataEntity = a2.dataEntity) == null || (map = dataEntity.metaEntityMap) == null || !map.containsKey(str)) ? false : true;
        com.opos.cmn.an.f.a.b(f7352a, " dataType:" + str + " is included in strategy result:" + z);
        return z;
    }

    @Override // com.opos.cmn.biz.ststrategy.interfaces.a
    public void a(final UpdateParams updateParams, final UpdateSTConfigListener updateSTConfigListener) {
        String str;
        String str2 = f7352a;
        com.opos.cmn.an.f.a.a(str2, "begin update STConfigs by PkgName======" + updateParams);
        if (updateParams == null) {
            str = "update Params is null";
        } else {
            if (!TextUtils.isEmpty(updateParams.pkgName)) {
                final AtomicBoolean b = b(updateParams.pkgName);
                if (b == null || !b.compareAndSet(false, true)) {
                    com.opos.cmn.an.f.a.a(str2, "already update stConfig by pkgName, do nothing!!!");
                    c(updateSTConfigListener);
                    return;
                } else {
                    com.opos.cmn.an.f.a.b(str2, "has no initted.init!!!");
                    b.a().execute(new Runnable() { // from class: com.opos.cmn.biz.ststrategy.impl.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (a.this.a(updateParams.pkgName)) {
                                    a.this.a(updateParams.pkgName, true, new com.opos.cmn.biz.ststrategy.listener.a() { // from class: com.opos.cmn.biz.ststrategy.impl.a.1.1
                                        @Override // com.opos.cmn.biz.ststrategy.listener.a
                                        public void a() {
                                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                            a.this.a(updateSTConfigListener);
                                        }

                                        @Override // com.opos.cmn.biz.ststrategy.listener.a
                                        public void a(com.opos.cmn.func.a.a.e eVar) {
                                            long currentTimeMillis = System.currentTimeMillis();
                                            com.opos.cmn.biz.ststrategy.utils.d.a(a.this.b, updateParams.pkgName, currentTimeMillis);
                                            com.opos.cmn.an.f.a.b(a.f7352a, "set pkgName:" + updateParams.pkgName + ",lastTime=" + currentTimeMillis);
                                            JSONObject a2 = com.opos.cmn.biz.ststrategy.utils.e.a(a.this.b, eVar);
                                            if (a.this.a(a2) != 0 || !com.opos.cmn.biz.ststrategy.utils.e.b(a.this.b, a2)) {
                                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                                a.this.a(updateSTConfigListener);
                                                return;
                                            }
                                            com.opos.cmn.biz.ststrategy.utils.d.e(a.this.b);
                                            com.opos.cmn.biz.ststrategy.utils.d.b(a.this.b, updateParams.pkgName, com.opos.cmn.biz.ststrategy.utils.e.a(a.this.b, a2));
                                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                            a.this.b(updateSTConfigListener);
                                        }
                                    });
                                } else {
                                    com.opos.cmn.an.f.a.a(a.f7352a, "don't need update stConfigs,no overdue");
                                    a.this.c(updateSTConfigListener);
                                }
                                b.set(false);
                            } catch (Throwable th) {
                                b.set(false);
                                throw th;
                            }
                        }
                    });
                    return;
                }
            }
            str = "update Params pkgName is null";
        }
        com.opos.cmn.an.f.a.c(str2, str);
        a(updateSTConfigListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(UpdateSTConfigListener updateSTConfigListener) {
        if (updateSTConfigListener != null) {
            updateSTConfigListener.onFail();
        }
    }

    @Override // com.opos.cmn.biz.ststrategy.interfaces.a
    public void a(final String str, final UpdateSTConfigListener updateSTConfigListener) {
        d();
        com.opos.cmn.an.j.a aVar = d;
        if (aVar != null) {
            try {
                aVar.execute(new Runnable() { // from class: com.opos.cmn.biz.ststrategy.impl.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.b(str, updateSTConfigListener);
                    }
                });
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.c("ThreadPoolTool", "executeSingleTask", e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00c2, code lost:
    
        if (r22 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00c4, code lost:
    
        r22.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0125, code lost:
    
        if (r22 != null) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012a A[Catch: Exception -> 0x00c9, TRY_ENTER, TryCatch #4 {Exception -> 0x00c9, blocks: (B:6:0x0016, B:19:0x00c4, B:35:0x012a, B:36:0x012d), top: B:5:0x0016 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r24, boolean r25, com.opos.cmn.biz.ststrategy.listener.a r26) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.cmn.biz.ststrategy.impl.a.a(java.lang.String, boolean, com.opos.cmn.biz.ststrategy.listener.a):void");
    }

    private boolean a(Context context, String str) {
        boolean z = false;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                if (!b(context, str) && !c(context, str)) {
                    if (!d(context, str)) {
                        z = true;
                    }
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.c(f7352a, "", e2);
            }
        }
        com.opos.cmn.an.f.a.a(f7352a, "isLegalReq :" + z + ",dataType :" + str);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str) {
        boolean f = com.opos.cmn.biz.ststrategy.utils.d.f(this.b);
        long b = com.opos.cmn.biz.ststrategy.utils.d.b(this.b, str);
        long a2 = com.opos.cmn.biz.ststrategy.utils.d.a(this.b);
        boolean c2 = com.opos.cmn.biz.ststrategy.utils.e.c(this.b);
        boolean z = (c2 && 0 != b && System.currentTimeMillis() < (60000 * a2) + b && f.b(this.b) && f) ? false : true;
        com.opos.cmn.an.f.a.a(f7352a, "needUpdateStConfigs," + z + ",pkgName =" + str + c2 + ",ntLimit=" + a2 + ",lastTime=" + b + ",nowTime=" + System.currentTimeMillis());
        return z;
    }

    private byte[] a(String str, boolean z) {
        String str2;
        String str3 = f7352a;
        com.opos.cmn.an.f.a.b(str3, "getReqConfigContent");
        byte[] bArr = null;
        if (this.b == null || TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("model", c.a());
            jSONObject2.put(CacheDataUtils.DEVICE_KEY_OS_VERSION, com.opos.cmn.an.c.d.a());
            jSONObject2.put("ptoVer", StStrategyManager.getStVerCode());
            jSONObject2.put("region", com.opos.cmn.biz.a.d.a(this.b));
            jSONObject2.put("brand", com.opos.cmn.biz.a.b.a(this.b));
            jSONObject2.put("duId", com.opos.cmn.g.a.b.b(this.b));
            jSONObject2.put("ouId", com.opos.cmn.g.a.b.a(this.b));
            jSONObject2.put("anId", com.opos.cmn.an.c.e.a(this.b));
            jSONObject2.put("ouIdStatus", com.opos.cmn.g.a.b.g(this.b));
            jSONObject2.put("from", "client");
            JSONObject jSONObject3 = new JSONObject();
            if (z) {
                if (com.opos.cmn.biz.ststrategy.utils.a.c.equals(str)) {
                    str2 = com.opos.cmn.biz.ststrategy.utils.a.b;
                } else if (com.opos.cmn.biz.ststrategy.utils.a.d.equals(str)) {
                    str2 = BaseConstants.KLLK_PROMOTION_NORMAL_PKG_INFO;
                } else if ("com.opos.st.demo".equals(str)) {
                    str2 = com.opos.cmn.biz.ststrategy.utils.a.b;
                } else {
                    jSONObject3.put("pkgName", str);
                }
                jSONObject3.put("pkgName", str2);
            } else {
                jSONObject3.put("dataType", str);
            }
            if (!f.b(this.b) || !z) {
                jSONObject3.put("currTime", 0);
            } else if (z) {
                jSONObject3.put("currTime", com.opos.cmn.biz.ststrategy.utils.d.c(this.b, str));
            }
            jSONObject.put(TtmlNode.TAG_HEAD, jSONObject2);
            jSONObject.put(TtmlNode.TAG_BODY, jSONObject3);
            bArr = jSONObject.toString().getBytes("UTF-8");
            com.opos.cmn.an.f.a.b(str3, "req st config content=" + jSONObject.toString());
            return bArr;
        } catch (UnsupportedEncodingException e2) {
            e = e2;
            com.opos.cmn.an.f.a.c(f7352a, "", e);
            return bArr;
        } catch (JSONException e3) {
            e = e3;
            com.opos.cmn.an.f.a.c(f7352a, "", e);
            return bArr;
        }
    }
}
