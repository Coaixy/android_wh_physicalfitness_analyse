package cn.fly.verify;

import android.text.TextUtils;
import cn.fly.verify.common.callback.OperationCallback;
import cn.fly.verify.common.exception.VerifyErr;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.pure.entity.PreVerifyResult;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private PreVerifyResult f1611a;
    private cn.fly.verify.util.i b;
    private cn.fly.verify.util.i c;

    public cn.fly.verify.util.i a(boolean z) {
        if (z) {
            if (this.b == null) {
                this.b = new cn.fly.verify.util.i("preVerify");
            }
            return this.b;
        }
        if (this.c == null) {
            this.c = new cn.fly.verify.util.i("verify");
        }
        return this.c;
    }

    public String b() {
        PreVerifyResult preVerifyResult;
        String b = cn.fly.verify.util.h.b();
        try {
            return ("UNKNOWN".equals(b) && ah.a().k().booleanValue() && (preVerifyResult = this.f1611a) != null) ? preVerifyResult.getOperator() : b;
        } catch (Throwable unused) {
            return b;
        }
    }

    public Object a(d dVar) {
        try {
            int i = 0;
            boolean z = dVar.b() == f.PREVERIFY;
            if (!z) {
                if (ah.a().w() != 0) {
                    Object b = a(true).b();
                    Object a2 = a(false).a();
                    if (b != null || a2 != null) {
                        dVar.a(1);
                        dVar.b("end_wait");
                        return null;
                    }
                }
                dVar.a(0);
                return null;
            }
            int v = ah.a().v();
            if (v != 0) {
                if (v == 1) {
                    return a(dVar, z);
                }
                if (v != 2) {
                    return null;
                }
                Object a3 = a(true).a();
                if (a3 != null) {
                    dVar.b("end_wait");
                }
                if (a3 != null) {
                    i = 2;
                }
            }
            dVar.d(Integer.valueOf(i));
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public j[] b(d dVar) {
        try {
            if (!"UNKNOWN".equals(cn.fly.verify.util.h.a()) || !ah.a().k().booleanValue()) {
                return null;
            }
            String[] strArr = {"CMCC", "CTCC", "CUCC"};
            j[] jVarArr = new j[3];
            for (int i = 0; i < 3; i++) {
                cn.fly.verify.pure.core.a aVar = cn.fly.verify.pure.core.a.c().get(strArr[i]);
                if (aVar != null) {
                    jVarArr[i] = cn.fly.verify.util.h.a(strArr[i], aVar.b, aVar.c, aVar.f(), aVar.a(), aVar.g(), aVar.h(), dVar).b(true);
                }
            }
            dVar.b("unknown_try");
            return jVarArr;
        } catch (Throwable unused) {
            return null;
        }
    }

    private Object a(d dVar, boolean z) {
        Object a2 = a(z).a();
        if (a2 == null) {
            dVar.d((Integer) 0);
            return null;
        }
        dVar.d((Integer) 1);
        dVar.b("end_wait");
        d c = a(z).c();
        if (c != null) {
            dVar.d(c.g());
            dVar.a(c.f());
            dVar.c(c.h());
        }
        return a2;
    }

    public void a() {
        try {
            if (("CMCC".equals(cn.fly.verify.util.h.a()) && ah.a().n() == 1) || ("CUCC".equals(cn.fly.verify.util.h.a()) && ah.a().o() == 1)) {
                new ai().a();
            }
        } catch (Throwable unused) {
        }
    }

    public void a(Object obj, d dVar) {
        try {
            boolean z = dVar.b() == f.PREVERIFY;
            a(z).a(obj);
            a(z).a(dVar);
        } catch (Throwable unused) {
        }
    }

    public void a(final String str, final d dVar) {
        cn.fly.verify.util.j.a(cn.fly.verify.util.a.c()).a();
        if (dVar.f()) {
            return;
        }
        final HashMap<String, cn.fly.verify.pure.core.a> c = cn.fly.verify.pure.core.a.c();
        HashMap<String, cn.fly.verify.pure.core.a> e = cn.fly.verify.pure.core.a.e();
        if (c != null) {
            try {
                cn.fly.verify.pure.core.a aVar = c.get(str);
                if (aVar != null) {
                    String str2 = aVar.b;
                    String str3 = aVar.c;
                    int A = ah.a().A();
                    e.a().a("getCheckAppId=" + A);
                    if (A == 1 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !e.get(str).b.equals(str2)) {
                        j a2 = cn.fly.verify.util.h.a(str, str2, str3, aVar.f(), aVar.a(), aVar.g(), aVar.h(), dVar);
                        cn.fly.verify.pure.core.a.a(c);
                        cn.fly.verify.pure.core.d.a().a(new OperationCallback<PreVerifyResult>() { // from class: cn.fly.verify.k.1
                            @Override // cn.fly.verify.common.callback.OperationCallback
                            /* renamed from: a, reason: merged with bridge method [inline-methods] */
                            public void onComplete(PreVerifyResult preVerifyResult) {
                                b c2 = dVar.c("pre_2_s");
                                c2.d(((cn.fly.verify.pure.core.a) c.get(str)).b);
                                c2.e(preVerifyResult.getChannel());
                                dVar.a(c2);
                                dVar.d();
                                cn.fly.verify.util.j.a(cn.fly.verify.util.a.c()).a();
                            }

                            @Override // cn.fly.verify.common.callback.OperationCallback
                            public void onFailure(VerifyException verifyException) {
                                b c2 = dVar.c("pre_2_f");
                                c2.d(((cn.fly.verify.pure.core.a) c.get(str)).b);
                                c2.e(str);
                                dVar.a(c2);
                                dVar.d();
                                cn.fly.verify.util.j.a(cn.fly.verify.util.a.c()).a();
                            }
                        }, a2);
                        return;
                    }
                }
            } catch (Throwable th) {
                cn.fly.verify.util.h.b(th);
                b c2 = dVar.c("pre_2_f");
                c2.d(e.get(str).b);
                c2.e(str);
                dVar.a(c2);
                dVar.d();
                return;
            }
        }
        b c3 = dVar.c("pre_2_no");
        c3.d(e.get(str).b);
        c3.e(str);
        dVar.a(c3);
        dVar.d();
    }

    public boolean a(d dVar, Object obj) {
        try {
            if (!"UNKNOWN".equals(cn.fly.verify.util.h.a()) || !ah.a().k().booleanValue()) {
                return false;
            }
            this.f1611a = null;
            if (!(obj instanceof PreVerifyResult)) {
                dVar.a(new VerifyException(VerifyErr.INNER_UNKNOWN_OPERATOR_TRIED));
                return true;
            }
            this.f1611a = (PreVerifyResult) obj;
            b c = dVar.c("preVerify");
            c.b(201);
            dVar.a(c);
            dVar.d();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
