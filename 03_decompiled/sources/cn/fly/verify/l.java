package cn.fly.verify;

import android.net.Network;
import android.text.TextUtils;
import android.util.SparseArray;
import cn.fly.commons.CSCenter;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.verify.common.exception.VerifyErr;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.util.dh;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class l extends j {
    private SparseArray<String> h;
    private String i;
    private boolean j;
    private q k;

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        q qVar = new q(this.b, this.c);
        qVar.c("https://config2.cmpassport.com/client/uniConfig");
        qVar.b("POST");
        qVar.a(str);
        new s().a(qVar, 4);
    }

    private int h() {
        String h = dh.h();
        if (!TextUtils.isEmpty(h) && !"none".equalsIgnoreCase(h)) {
            int c = cn.fly.verify.util.h.c(cn.fly.verify.util.a.c());
            boolean z = c == 1 || c == -1;
            if (NetworkUtil.NETWORK_TYPE_WIFI.equalsIgnoreCase(h) && z) {
                return 3;
            }
            if (NetworkUtil.NETWORK_TYPE_WIFI.equalsIgnoreCase(h) && !z) {
                return 2;
            }
            if (z) {
                return 1;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        q qVar = new q(this.b, this.c);
        qVar.b("POST");
        qVar.c("https://log2.cmpassport.com:9443/log/logReport");
        qVar.a(str);
        new s().a(qVar, 5);
    }

    @Override // cn.fly.verify.j
    public Object a(boolean z) {
        int h = h();
        this.k.a();
        boolean a2 = cn.fly.verify.util.h.a(cn.fly.verify.util.a.c());
        this.k.a();
        VerifyException verifyException = !a2 ? new VerifyException(200010, this.h.get(200010)) : h == 0 ? new VerifyException(102101, this.h.get(102101)) : (h == 2 && z) ? new VerifyException(102103, this.h.get(102103)) : null;
        this.k.a();
        return verifyException;
    }

    @Override // cn.fly.verify.j
    public void a(String str, String str2, String str3, d dVar) {
        super.a(str, str2, str3, dVar);
        q qVar = new q(this.b, this.c);
        this.k = qVar;
        qVar.a();
        SparseArray<String> sparseArray = new SparseArray<>();
        this.h = sparseArray;
        sparseArray.put(200010, "no sim");
        this.h.put(102101, "no network");
        this.h.put(102103, "no mobile data");
        this.k.a();
    }

    @Override // cn.fly.verify.j
    public void a(boolean z, Network network, Object obj, cn.fly.verify.common.callback.b bVar, d dVar) {
        if (obj != null && (obj instanceof VerifyException)) {
            if (bVar != null) {
                bVar.onFailure((VerifyException) obj);
                return;
            }
            return;
        }
        try {
            if (cn.fly.verify.util.h.f()) {
                boolean isIpAddressEnable = CSCenter.getInstance().isIpAddressEnable();
                this.k.a(isIpAddressEnable);
                if (!isIpAddressEnable && dVar != null) {
                    dVar.a("mcc_ipv4", CSCenter.getInstance().getCellIpv4());
                    dVar.a("mcc_ipv6", CSCenter.getInstance().getCellIpv6());
                }
            }
            s sVar = new s();
            this.k.b("POST");
            this.k.f("quick_login_android_5.9.11");
            this.k.a(network);
            this.k.c("https://rcs.cmpassport.com/unisdk/rs/scripAndTokenForHttpsBx");
            sVar.a(dVar);
            if (z) {
                sVar.a(this.e == 0);
            } else {
                sVar.a(true);
                this.k.d(this.i);
                if (dVar != null) {
                    dVar.b("cm_tokenRequest_start");
                }
            }
            HashMap<String, Object> a2 = sVar.a(this.k, 1 ^ (z ? 1 : 0));
            if (!z && dVar != null) {
                dVar.b("cm_tokenRequest");
                HashMap<String, Object> a3 = sVar.a();
                if (a3 != null && "CMCC".equals(this.f1605a)) {
                    a3.put("subId", Integer.valueOf(cn.fly.verify.util.h.e()));
                    a3.put("clientId", this.b);
                    af.b(this.f1605a + "_cache", HashonHelper.fromHashMap(a3));
                }
            }
            if (a2 == null) {
                if (bVar != null) {
                    bVar.onFailure(new VerifyException(200025, "result null"));
                }
            } else if (a2.containsKey("error")) {
                if (bVar != null) {
                    bVar.onFailure(new VerifyException(a2.containsKey("code") ? ((Integer) a2.get("code")).intValue() : 200025, (String) a2.get("error")));
                }
            } else {
                if (bVar != null) {
                    bVar.onSuccess(a2);
                }
                (z ? new cn.fly.verify.util.g() { // from class: cn.fly.verify.l.1
                    @Override // cn.fly.verify.util.g
                    public void safeRun() {
                        l lVar = l.this;
                        lVar.c(lVar.k.b());
                    }
                } : new cn.fly.verify.util.g() { // from class: cn.fly.verify.l.2
                    @Override // cn.fly.verify.util.g
                    public void safeRun() {
                        l lVar = l.this;
                        lVar.b(lVar.k.b());
                    }
                }).newThreadStart();
            }
        } catch (Throwable th) {
            if (bVar != null) {
                bVar.onFailure(new VerifyException(200025, cn.fly.verify.util.h.b(th)));
            }
        }
    }

    @Override // cn.fly.verify.j
    public void a(boolean z, final cn.fly.verify.common.callback.b bVar) {
        if (z) {
            super.a(true, bVar);
            return;
        }
        this.g = cn.fly.verify.util.h.b(this.d);
        HashMap<String, Object> b = b();
        if (b == null) {
            if (this.j) {
                if (bVar != null) {
                    bVar.onFailure(new VerifyException(VerifyErr.INNER_OTHER_EXCEPTION_ERR));
                    return;
                }
                return;
            } else {
                d dVar = this.f;
                if (dVar != null) {
                    dVar.b("no_upc");
                }
                b(true, new cn.fly.verify.common.callback.b() { // from class: cn.fly.verify.l.3
                    @Override // cn.fly.verify.common.callback.b
                    public void onFailure(VerifyException verifyException) {
                        cn.fly.verify.common.callback.b bVar2 = bVar;
                        if (bVar2 != null) {
                            bVar2.onFailure(verifyException);
                        }
                    }

                    @Override // cn.fly.verify.common.callback.b
                    public void onSuccess(Object obj) {
                        if (obj != null) {
                            l.this.j = true;
                            l.this.b(bVar);
                        } else {
                            cn.fly.verify.common.callback.b bVar2 = bVar;
                            if (bVar2 != null) {
                                bVar2.onFailure(new VerifyException(VerifyErr.INNER_OTHER_EXCEPTION_ERR.getCode(), "result null"));
                            }
                        }
                    }
                });
                return;
            }
        }
        String str = b.containsKey("phone") ? (String) b.get("phone") : null;
        long longValue = b.containsKey("expired") ? ((Long) b.get("expired")).longValue() : 0L;
        d dVar2 = this.f;
        if (dVar2 != null) {
            dVar2.d(str);
            this.f.b("upc");
        }
        ah.a().b(2);
        ah.a().a(longValue);
        this.i = b.containsKey("optoken") ? (String) b.get("optoken") : null;
        b(false, null, a(false), bVar, this.f);
    }

    @Override // cn.fly.verify.j
    public boolean a() {
        return !"CMCC".equals(this.f1605a);
    }
}
