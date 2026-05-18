package cn.fly.verify;

import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import cn.fly.tools.proguard.ClassKeeper;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.verify.common.exception.VerifyErr;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.pure.entity.PreVerifyResult;
import cn.fly.verify.pure.entity.UiElement;
import cn.fly.verify.pure.entity.VerifyResult;
import cn.fly.verify.util.dh;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public String f1605a;
    public String b;
    public String c;
    public Context d;
    protected int e = 1;
    protected d f;
    protected boolean g;
    private int h;
    private boolean i;
    private int j;
    private Integer k;
    private String l;

    public static /* synthetic */ int e(j jVar) {
        int i = jVar.h;
        jVar.h = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int h() {
        String h = dh.h();
        if (this.g && NetworkUtil.NETWORK_TYPE_WIFI.equalsIgnoreCase(h)) {
            return 0;
        }
        if (this.g) {
            return 1;
        }
        if (NetworkUtil.NETWORK_TYPE_WIFI.equalsIgnoreCase(h)) {
            return 2;
        }
        return "none".equalsIgnoreCase(h) ? 4 : 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i() {
        d dVar = this.f;
        return dVar != null && dVar.f();
    }

    public abstract Object a(boolean z);

    public abstract void a(boolean z, Network network, Object obj, cn.fly.verify.common.callback.b bVar, d dVar);

    public d c() {
        return this.f;
    }

    public int d() {
        return this.j;
    }

    public String f() {
        return this.l;
    }

    public String g() {
        return this.f1605a + "_cache";
    }

    public j b(boolean z) {
        this.i = z;
        return this;
    }

    public Integer e() {
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PreVerifyResult a(String str, long j, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || !this.f1605a.equals("CMCC")) {
            String str5 = this.f1605a;
            return new PreVerifyResult(str, str5, j, str5);
        }
        UiElement uiElement = new UiElement();
        uiElement.setPrivacyUrl(str2);
        uiElement.setPrivacyName(str3);
        uiElement.setSlogan(str4);
        String str6 = this.f1605a;
        return new PreVerifyResult(str, str6, j, str6, uiElement);
    }

    public HashMap<String, Object> b() {
        return a(0L);
    }

    private VerifyResult a(String str, String str2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5) || !this.f1605a.equals("CMCC")) {
            return new VerifyResult(str, str2, this.f1605a);
        }
        UiElement uiElement = new UiElement();
        uiElement.setPrivacyUrl(str3);
        uiElement.setPrivacyName(str4);
        uiElement.setSlogan(str5);
        return new VerifyResult(str, str2, null, this.f1605a, uiElement);
    }

    public void b(int i) {
        this.j = i;
    }

    public HashMap<String, Object> a(long j) {
        e a2;
        String str;
        String a3 = af.a(g());
        if (a3 != null) {
            HashMap<String, Object> fromJson = HashonHelper.fromJson(a3);
            long longValue = fromJson.containsKey("expired") ? ((Long) fromJson.get("expired")).longValue() : 0L;
            int intValue = fromJson.containsKey("subId") ? ((Integer) fromJson.get("subId")).intValue() : -1;
            String str2 = fromJson.containsKey("clientId") ? (String) fromJson.get("clientId") : "";
            if (intValue == cn.fly.verify.util.h.e()) {
                boolean z = str2 == null || str2.equals(this.b);
                boolean z2 = longValue + j < System.currentTimeMillis();
                if (z && !z2) {
                    return fromJson;
                }
                a2 = e.a();
                str = "cache invalid, expired = " + z2;
            } else {
                a2 = e.a();
                str = "subid changed, cache invalid";
            }
            a2.a(str);
            af.b(g(), (String) null);
        }
        return null;
    }

    public void b(final cn.fly.verify.common.callback.b<VerifyResult> bVar) {
        cn.fly.verify.util.h.a(new cn.fly.verify.util.g() { // from class: cn.fly.verify.j.2
            @Override // cn.fly.verify.util.g
            public void safeRun() {
                j.this.a(false, (cn.fly.verify.common.callback.b) new cn.fly.verify.common.callback.b<VerifyResult>() { // from class: cn.fly.verify.j.2.1
                    @Override // cn.fly.verify.common.callback.b
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(VerifyResult verifyResult) {
                        if (j.this.a()) {
                            af.b(j.this.g(), (String) null);
                        }
                        j jVar = j.this;
                        d dVar = jVar.f;
                        if (dVar != null) {
                            dVar.a("cell_wifi", String.valueOf(jVar.h()));
                        }
                        cn.fly.verify.common.callback.b bVar2 = bVar;
                        if (bVar2 != null) {
                            bVar2.onSuccess(verifyResult);
                        }
                    }

                    @Override // cn.fly.verify.common.callback.b
                    public void onFailure(VerifyException verifyException) {
                        af.b(j.this.g(), (String) null);
                        j jVar = j.this;
                        d dVar = jVar.f;
                        if (dVar != null) {
                            dVar.a("cell_wifi", String.valueOf(jVar.h()));
                        }
                        cn.fly.verify.common.callback.b bVar2 = bVar;
                        if (bVar2 != null) {
                            bVar2.onFailure(verifyException);
                        }
                    }
                });
            }

            @Override // cn.fly.verify.util.g
            public void tryCatch(Throwable th) {
                af.b(j.this.g(), (String) null);
                cn.fly.verify.common.callback.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.onFailure(new VerifyException(VerifyErr.INNER_OTHER_EXCEPTION_ERR.getCode(), cn.fly.verify.util.h.b(th)));
                }
            }
        });
    }

    public void a(final cn.fly.verify.common.callback.b<PreVerifyResult> bVar) {
        cn.fly.verify.util.h.a(new cn.fly.verify.util.g() { // from class: cn.fly.verify.j.1
            @Override // cn.fly.verify.util.g
            public void safeRun() {
                j.this.a(true, (cn.fly.verify.common.callback.b) new cn.fly.verify.common.callback.b<PreVerifyResult>() { // from class: cn.fly.verify.j.1.1
                    @Override // cn.fly.verify.common.callback.b
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(PreVerifyResult preVerifyResult) {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        if (bVar != null) {
                            j jVar = j.this;
                            d dVar = jVar.f;
                            if (dVar != null) {
                                dVar.a("success_retry_count", String.valueOf(jVar.h));
                                j jVar2 = j.this;
                                jVar2.f.a("cell_wifi", String.valueOf(jVar2.h()));
                            }
                            bVar.onSuccess(preVerifyResult);
                        }
                    }

                    @Override // cn.fly.verify.common.callback.b
                    public void onFailure(VerifyException verifyException) {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        if (bVar != null) {
                            j jVar = j.this;
                            if (jVar.e <= 0 || jVar.i() || j.this.i) {
                                j jVar2 = j.this;
                                d dVar = jVar2.f;
                                if (dVar != null) {
                                    dVar.a("failure_retry_count", String.valueOf(jVar2.h));
                                    j jVar3 = j.this;
                                    jVar3.f.a("cell_wifi", String.valueOf(jVar3.h()));
                                }
                                bVar.onFailure(verifyException);
                                return;
                            }
                            r5.e--;
                            j.e(j.this);
                            e.a().a("retry count = " + j.this.h);
                            j jVar4 = j.this;
                            d dVar2 = jVar4.f;
                            if (dVar2 != null) {
                                dVar2.a("retry", String.valueOf(jVar4.h));
                                j jVar5 = j.this;
                                jVar5.f.a("cell_wifi", String.valueOf(jVar5.h()));
                            }
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            j.this.a(bVar);
                        }
                    }
                });
            }

            @Override // cn.fly.verify.util.g
            public void tryCatch(Throwable th) {
                cn.fly.verify.common.callback.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.onFailure(new VerifyException(VerifyErr.INNER_OTHER_EXCEPTION_ERR.getCode(), cn.fly.verify.util.h.b(th)));
                }
            }
        });
    }

    public void b(final boolean z, Network network, Object obj, final cn.fly.verify.common.callback.b bVar, final d dVar) {
        if (dVar != null) {
            dVar.b("request_start");
        }
        a(z, network, obj, new cn.fly.verify.common.callback.b() { // from class: cn.fly.verify.j.3
            @Override // cn.fly.verify.common.callback.b
            public void onFailure(VerifyException verifyException) {
                cn.fly.verify.common.callback.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.onFailure(verifyException);
                }
            }

            @Override // cn.fly.verify.common.callback.b
            public void onSuccess(Object obj2) {
                d dVar2 = dVar;
                if (dVar2 != null) {
                    dVar2.b("request_end");
                }
                if (obj2 == null || !(obj2 instanceof HashMap)) {
                    return;
                }
                HashMap hashMap = (HashMap) obj2;
                String str = hashMap.containsKey("phone") ? (String) hashMap.get("phone") : "";
                long longValue = hashMap.containsKey("expired") ? ((Long) hashMap.get("expired")).longValue() : 0L;
                String str2 = hashMap.containsKey("agreement") ? (String) hashMap.get("agreement") : null;
                String str3 = hashMap.containsKey("privacyName") ? (String) hashMap.get("privacyName") : null;
                String str4 = hashMap.containsKey("slogan") ? (String) hashMap.get("slogan") : null;
                d dVar3 = dVar;
                if (dVar3 != null) {
                    dVar3.d(str);
                }
                if (z) {
                    hashMap.put("subId", Integer.valueOf(cn.fly.verify.util.h.e()));
                    hashMap.put("clientId", j.this.b);
                    af.b(j.this.g(), HashonHelper.fromHashMap(hashMap));
                } else {
                    ah.a().b(0);
                    ah.a().a(longValue);
                }
                cn.fly.verify.common.callback.b bVar2 = bVar;
                if (bVar2 != null) {
                    if (z) {
                        bVar2.onSuccess(j.this.a(str, longValue, str2, str3, str4));
                    } else {
                        bVar.onSuccess(new VerifyResult(str, hashMap.containsKey("optoken") ? (String) hashMap.get("optoken") : "", j.this.f1605a));
                    }
                }
            }
        }, dVar);
    }

    public void a(Integer num) {
        this.k = num;
    }

    public void b(boolean z, cn.fly.verify.common.callback.b bVar) {
        Network network = null;
        try {
            String h = dh.h();
            int c = cn.fly.verify.util.h.c(this.d);
            if (NetworkUtil.NETWORK_TYPE_WIFI.equalsIgnoreCase(h) && (c == 1 || c == -1)) {
                d dVar = this.f;
                if (dVar != null) {
                    dVar.b("switch_s");
                }
                network = new ai().d();
                d dVar2 = this.f;
                if (dVar2 != null) {
                    dVar2.b("switch_e");
                }
            }
        } catch (VerifyException e) {
            d dVar3 = this.f;
            if (dVar3 != null) {
                b c2 = dVar3.c("switch_e");
                c2.b(e.getCode());
                c2.c(e.getMessage());
                this.f.a(c2);
            }
            if (a(e, bVar)) {
                return;
            }
            if (ah.a().u() == 0) {
                if (bVar != null) {
                    bVar.onFailure(e);
                    return;
                }
                return;
            }
        }
        b(z, network, a(z), bVar, this.f);
    }

    public void a(String str) {
        this.l = str;
    }

    public void a(String str, String str2, String str3, d dVar) {
        this.f1605a = str3;
        this.d = cn.fly.verify.util.a.c();
        this.b = str.trim();
        this.c = str2.trim();
        this.f = dVar;
    }

    public void a(boolean z, cn.fly.verify.common.callback.b bVar) {
        ClassKeeper a2;
        this.g = cn.fly.verify.util.h.b(this.d);
        HashMap<String, Object> b = b();
        if (b == null) {
            d dVar = this.f;
            if (dVar != null) {
                dVar.b("no_upc");
            }
            b(z, bVar);
            return;
        }
        String str = b.containsKey("phone") ? (String) b.get("phone") : null;
        long longValue = b.containsKey("expired") ? ((Long) b.get("expired")).longValue() : 0L;
        String str2 = b.containsKey("agreement") ? (String) b.get("agreement") : null;
        String str3 = b.containsKey("privacyName") ? (String) b.get("privacyName") : null;
        String str4 = b.containsKey("slogan") ? (String) b.get("slogan") : null;
        d dVar2 = this.f;
        if (dVar2 != null) {
            dVar2.d(str);
            this.f.b("upc");
        }
        if (!z) {
            af.b(g(), (String) null);
            ah.a().b(2);
            ah.a().a(longValue);
        }
        if (bVar != null) {
            if (z) {
                a2 = a(str, longValue, str2, str3, str4);
            } else {
                a2 = a(str, b.containsKey("optoken") ? (String) b.get("optoken") : null, str2, str3, str4);
            }
            bVar.onSuccess(a2);
        }
    }

    public boolean a() {
        return true;
    }

    public boolean a(int i) {
        return false;
    }

    public boolean a(VerifyException verifyException, cn.fly.verify.common.callback.b bVar) {
        return false;
    }
}
