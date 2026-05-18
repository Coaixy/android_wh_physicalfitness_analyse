package cn.fly.verify.pure.core;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import cn.fly.commons.FLYVERIFY;
import cn.fly.tools.utils.UIHandler;
import cn.fly.verify.ag;
import cn.fly.verify.ah;
import cn.fly.verify.common.callback.OperationCallback;
import cn.fly.verify.common.exception.VerifyErr;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.j;
import cn.fly.verify.k;
import cn.fly.verify.pure.entity.PreVerifyResult;
import cn.fly.verify.pure.entity.VerifyResult;
import cn.fly.verify.util.dh;
import cn.fly.verify.util.g;
import cn.fly.verify.util.h;
import com.google.android.exoplayer2.ExoPlayer;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static volatile e f1627a;
    private k b = new k();

    private e() {
        new FLYVERIFY().init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b() {
        boolean a2 = h.a(cn.fly.verify.util.a.c());
        return (a2 ? 10 : 0) + (h.e() > -1 ? 1 : 0);
    }

    public static e a() {
        if (f1627a == null) {
            synchronized (e.class) {
                try {
                    if (f1627a == null) {
                        f1627a = new e();
                    }
                } finally {
                }
            }
        }
        return f1627a;
    }

    public void a(OperationCallback<PreVerifyResult> operationCallback) {
        a(operationCallback, true);
    }

    public void b(final OperationCallback<VerifyResult> operationCallback) {
        cn.fly.verify.e.a().b("[FlyVerify] ==>%s", "start verify");
        new g() { // from class: cn.fly.verify.pure.core.e.4
            @Override // cn.fly.verify.util.g
            public void safeRun() {
                cn.fly.verify.d dVar = new cn.fly.verify.d(cn.fly.verify.f.VERIFY);
                ag.d = dVar;
                try {
                    if (cn.fly.verify.util.a.b()) {
                        e.this.a(operationCallback, new VerifyException(VerifyErr.C_PRIVACY_NOT_ACCEPTED_ERROR), dVar);
                        return;
                    }
                    dVar.b("start");
                    if (cn.fly.verify.util.a.d()) {
                        e.this.b.a(dVar);
                        e.this.a(dVar, operationCallback);
                        return;
                    }
                    cn.fly.verify.e.a().a("not main process");
                    VerifyException verifyException = new VerifyException(VerifyErr.C_VERIFY_CATCH.getCode(), "not main process");
                    if (e.this.a(operationCallback, verifyException, dVar)) {
                        dVar.a(verifyException);
                    }
                } catch (Throwable th) {
                    VerifyException verifyException2 = new VerifyException(VerifyErr.C_VERIFY_CATCH.getCode(), h.b(th));
                    if (e.this.a(operationCallback, verifyException2, dVar)) {
                        dVar.a(verifyException2);
                    }
                }
            }
        }.newThreadStart();
    }

    public void a(OperationCallback<PreVerifyResult> operationCallback, boolean z) {
        a(operationCallback, z, false);
    }

    public void a(final OperationCallback<PreVerifyResult> operationCallback, final boolean z, final boolean z2) {
        cn.fly.verify.e.a().b("[FlyVerify] ==>%s", "start preVerify");
        new g() { // from class: cn.fly.verify.pure.core.e.1
            @Override // cn.fly.verify.util.g
            public void safeRun() {
                cn.fly.verify.d dVar = new cn.fly.verify.d(cn.fly.verify.f.PREVERIFY);
                ag.d = dVar;
                try {
                    if (cn.fly.verify.util.a.b()) {
                        e.this.a(operationCallback, new VerifyException(VerifyErr.C_PRIVACY_NOT_ACCEPTED_ERROR), dVar);
                        return;
                    }
                    dVar.b(Integer.valueOf(z2 ? 1 : 0));
                    dVar.b("start");
                    if (!cn.fly.verify.util.a.d()) {
                        cn.fly.verify.e.a().a("not main process");
                        VerifyException verifyException = new VerifyException(VerifyErr.C_PREVERIFY_CATCH.getCode(), "not main process");
                        if (e.this.a(operationCallback, verifyException, dVar)) {
                            dVar.a(verifyException);
                            return;
                        }
                        return;
                    }
                    Object a2 = e.this.b.a(dVar);
                    if (a2 == null) {
                        e.this.a(dVar, operationCallback, z);
                        return;
                    }
                    if (e.this.a(operationCallback, a2, dVar)) {
                        if (a2 instanceof VerifyException) {
                            dVar.a((VerifyException) a2);
                        } else if (a2 instanceof PreVerifyResult) {
                            dVar.c();
                        }
                    }
                } catch (Throwable th) {
                    cn.fly.verify.e.a().a(th);
                    VerifyException verifyException2 = new VerifyException(VerifyErr.C_PREVERIFY_CATCH.getCode(), h.b(th));
                    if (e.this.a(operationCallback, verifyException2, dVar)) {
                        dVar.a(verifyException2);
                    }
                }
            }
        }.newThreadStart();
    }

    public void a(final cn.fly.verify.d dVar, final OperationCallback<VerifyResult> operationCallback) {
        dh.a(new g() { // from class: cn.fly.verify.pure.core.e.5
            /* JADX WARN: Removed duplicated region for block: B:30:0x00f2  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x010b  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x00a9  */
            @Override // cn.fly.verify.util.g
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void safeRun() {
                /*
                    Method dump skipped, instructions count: 414
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: cn.fly.verify.pure.core.e.AnonymousClass5.safeRun():void");
            }

            @Override // cn.fly.verify.util.g
            public void tryCatch(Throwable th) {
                VerifyException verifyException = new VerifyException(VerifyErr.C_VERIFY_CATCH.getCode(), h.b(th));
                if (e.this.a(operationCallback, verifyException, dVar)) {
                    dVar.a(verifyException);
                }
            }
        }, true, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final cn.fly.verify.d dVar, final OperationCallback operationCallback, String str, boolean z) {
        ah a2 = ah.a();
        long x = z ? a2.x() : a2.y();
        Long l = ag.b;
        if (l != null && z) {
            long longValue = l.longValue();
            if (longValue < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                longValue = 5000;
            }
            x = longValue;
            if (dVar != null) {
                dVar.a("timeout", String.valueOf(ag.b));
            }
        } else if ("CTCC".equals(str)) {
            x *= 2;
        }
        UIHandler.sendEmptyMessageDelayed(0, x, new Handler.Callback() { // from class: cn.fly.verify.pure.core.e.2
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                new g() { // from class: cn.fly.verify.pure.core.e.2.1
                    @Override // cn.fly.verify.util.g
                    public void safeRun() {
                        cn.fly.verify.d dVar2 = dVar;
                        VerifyException i = dVar2 != null ? dVar2.i() : null;
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        if (e.this.a(operationCallback, i, dVar)) {
                            cn.fly.verify.d dVar3 = dVar;
                            if (dVar3 != null) {
                                dVar3.a(i);
                            }
                            cn.fly.verify.e.a().b("[FlyVerify] ==>%s", "handleTimeout");
                        }
                    }

                    @Override // cn.fly.verify.util.g
                    public void tryCatch(Throwable th) {
                        super.tryCatch(th);
                    }
                }.newThreadStart();
                return false;
            }
        });
    }

    public void a(final cn.fly.verify.d dVar, final OperationCallback<PreVerifyResult> operationCallback, boolean z) {
        dh.a(new g() { // from class: cn.fly.verify.pure.core.e.3
            @Override // cn.fly.verify.util.g
            public void safeRun() {
                cn.fly.verify.d dVar2;
                int i;
                h.a(true);
                e.this.b.a();
                HashMap<String, a> c = a.c();
                if (c == null) {
                    c = b.a();
                    if (c != null) {
                        ah.a().a(0);
                        dVar.b("use_ca");
                        cn.fly.verify.e.a().b("[FlyVerify] ==>%s", "use cache config");
                    }
                } else {
                    ah.a().a(2);
                    dVar.b("use_cdn");
                    cn.fly.verify.e.a().b("[FlyVerify] ==>%s", "use server config");
                }
                if (c == null && (c = c.a(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, 4000L, dVar)) != null) {
                    ah.a().a(2);
                    cn.fly.verify.e.a().b("[FlyVerify] ==>%s", "use server config");
                }
                if (c == null) {
                    VerifyException verifyException = new VerifyException(VerifyErr.INNER_NO_INIT_RETRY);
                    if (e.this.a(operationCallback, verifyException, dVar)) {
                        dVar.a(verifyException);
                        return;
                    }
                    return;
                }
                final String b = h.b();
                String c2 = dh.c();
                if (b != "UNKNOWN" && (TextUtils.isEmpty(c2) || "-1".equalsIgnoreCase(c2))) {
                    dVar.b("dh_carrier_error");
                }
                a.a(c);
                e.this.a(dVar, operationCallback, b, true);
                dVar.a("get_cc", String.valueOf(e.this.b()));
                if (!h.a(cn.fly.verify.util.a.c())) {
                    VerifyException verifyException2 = new VerifyException(VerifyErr.INNER_NO_SIM);
                    if (e.this.a(operationCallback, verifyException2, dVar)) {
                        dVar.a(verifyException2);
                        return;
                    }
                    return;
                }
                if (!h.d()) {
                    VerifyException verifyException3 = new VerifyException(VerifyErr.C_NO_NETWORK_ERROR);
                    if (e.this.a(operationCallback, verifyException3, dVar)) {
                        dVar.a(verifyException3);
                        return;
                    }
                    return;
                }
                j[] b2 = e.this.b.b(dVar);
                if (b2 == null) {
                    if (b.equals("UNKNOWN")) {
                        cn.fly.verify.e.a().c("[FlyVerify] ==>%s", "carrier unknown");
                        VerifyException verifyException4 = new VerifyException(VerifyErr.INNER_UNKNOWN_OPERATOR);
                        if (e.this.a(operationCallback, verifyException4, dVar)) {
                            dVar.a(verifyException4);
                            return;
                        }
                        return;
                    }
                    a aVar = c.get("CMHK".equals(b) ? "CMCC" : b);
                    if (aVar == null) {
                        cn.fly.verify.e.a().c("[FlyVerify] ==>%s", "no operator config");
                        VerifyException verifyException5 = new VerifyException(VerifyErr.INNER_NO_OPERATOR_CONFIG);
                        if (e.this.a(operationCallback, verifyException5, dVar)) {
                            dVar.a(verifyException5);
                            return;
                        }
                        return;
                    }
                    if (b.equals("CMHK") || b.equals("CMCC")) {
                        if (aVar.b() == 3) {
                            dVar2 = dVar;
                            i = 1;
                        } else if (aVar.b() == 4) {
                            dVar2 = dVar;
                            i = 0;
                        }
                        dVar2.a(i);
                    }
                    if (TextUtils.isEmpty(aVar.b)) {
                        cn.fly.verify.e.a().c("[FlyVerify] ==>%s", "no appid");
                        VerifyException verifyException6 = new VerifyException(VerifyErr.C_APPID_NULL);
                        if (e.this.a(operationCallback, verifyException6, dVar)) {
                            dVar.a(verifyException6);
                            return;
                        }
                        return;
                    }
                    dVar.a(b);
                    dVar.e(aVar.b);
                    dVar.c(Integer.valueOf(aVar.f()));
                    j a2 = h.a(b, aVar.b, aVar.c, aVar.f(), aVar.a(), aVar.g(), aVar.h(), dVar);
                    if (h.c(cn.fly.verify.util.a.c()) == 0 && a2.a(30000L) == null) {
                        VerifyException verifyException7 = new VerifyException(VerifyErr.C_CELLULAR_DISABLED);
                        if (e.this.a(operationCallback, verifyException7, dVar)) {
                            dVar.a(verifyException7);
                            return;
                        }
                        return;
                    }
                    b2 = new j[]{a2};
                    dVar.b("get_ci");
                }
                d.a().a(new OperationCallback<PreVerifyResult>() { // from class: cn.fly.verify.pure.core.e.3.1
                    @Override // cn.fly.verify.common.callback.OperationCallback
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onComplete(PreVerifyResult preVerifyResult) {
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        if (!e.this.a(operationCallback, preVerifyResult, dVar)) {
                            dVar.b("timeout_success");
                            dVar.d();
                        } else {
                            if (e.this.b.a(dVar, preVerifyResult)) {
                                return;
                            }
                            dVar.c();
                            e.this.b.a(b, dVar);
                        }
                    }

                    @Override // cn.fly.verify.common.callback.OperationCallback
                    public void onFailure(VerifyException verifyException8) {
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        if (e.this.a(operationCallback, verifyException8, dVar)) {
                            if (e.this.b.a(dVar, verifyException8)) {
                                return;
                            }
                            dVar.a(verifyException8);
                            e.this.b.a(b, dVar);
                            return;
                        }
                        cn.fly.verify.b c3 = dVar.c("timeout_error");
                        c3.b(verifyException8.getCode());
                        c3.c(verifyException8.getMessage());
                        dVar.a(c3);
                        dVar.d();
                    }
                }, b2);
            }

            @Override // cn.fly.verify.util.g
            public void tryCatch(Throwable th) {
                cn.fly.verify.e.a().a(th);
                VerifyException verifyException = new VerifyException(VerifyErr.C_PREVERIFY_CATCH.getCode(), h.b(th));
                if (e.this.a(operationCallback, verifyException, dVar)) {
                    dVar.a(verifyException);
                }
            }
        }, true, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(j jVar, OperationCallback<VerifyResult> operationCallback, cn.fly.verify.d dVar, String str) {
        a(jVar, dVar, operationCallback, str);
    }

    private void a(final j jVar, final cn.fly.verify.d dVar, final OperationCallback<VerifyResult> operationCallback, final String str) {
        jVar.b(new cn.fly.verify.common.callback.b<VerifyResult>() { // from class: cn.fly.verify.pure.core.e.7
            @Override // cn.fly.verify.common.callback.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final VerifyResult verifyResult) {
                h.a(new g() { // from class: cn.fly.verify.pure.core.e.7.1
                    @Override // cn.fly.verify.util.g
                    public void safeRun() {
                        try {
                            String[] a2 = f.a().a(verifyResult.getOpToken(), verifyResult.getOperator(), jVar, verifyResult.getOpToken());
                            verifyResult.setToken(a2[0]);
                            AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                            if (e.this.a(operationCallback, verifyResult, dVar)) {
                                cn.fly.verify.b c = dVar.c("verify");
                                c.c(a2[1]);
                                dVar.a(c);
                                cn.fly.verify.b c2 = dVar.c("verifyToken");
                                c2.d(str);
                                c2.e(verifyResult.getOperator());
                                c2.b(cn.fly.verify.util.a.c(verifyResult.getOpToken()));
                                dVar.a(c2);
                                dVar.d();
                            }
                        } catch (Throwable th) {
                            if (th instanceof VerifyException) {
                                VerifyException verifyException = th;
                                AnonymousClass7 anonymousClass72 = AnonymousClass7.this;
                                if (e.this.a(operationCallback, verifyException, dVar)) {
                                    dVar.a(verifyException);
                                    return;
                                }
                                return;
                            }
                            VerifyException verifyException2 = new VerifyException(VerifyErr.INNER_OTHER_EXCEPTION_ERR.getCode(), h.b(th));
                            AnonymousClass7 anonymousClass73 = AnonymousClass7.this;
                            if (e.this.a(operationCallback, verifyException2, dVar)) {
                                dVar.a(verifyException2);
                            }
                        }
                    }
                });
            }

            @Override // cn.fly.verify.common.callback.b
            public void onFailure(final VerifyException verifyException) {
                h.a(new g() { // from class: cn.fly.verify.pure.core.e.7.2
                    @Override // cn.fly.verify.util.g
                    public void safeRun() {
                        AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                        if (e.this.a(operationCallback, verifyException, dVar)) {
                            dVar.a(verifyException);
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(final OperationCallback operationCallback, final Object obj, cn.fly.verify.d dVar) {
        cn.fly.verify.util.j.a(cn.fly.verify.util.a.c()).a();
        if (obj == null) {
            return false;
        }
        if (operationCallback != null && operationCallback.isCanceled()) {
            cn.fly.verify.e.a().b("[FlyVerify] ==>%s", "get result , but already canceled");
            return false;
        }
        if ((obj instanceof VerifyException) && dVar != null) {
            obj = dVar.b((VerifyException) obj);
        }
        this.b.a(obj, dVar);
        if (operationCallback == null) {
            return false;
        }
        operationCallback.setCanceled(true);
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.pure.core.e.6
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                Object obj2 = obj;
                if (obj2 instanceof VerifyException) {
                    operationCallback.onFailure((VerifyException) obj2);
                    return false;
                }
                operationCallback.onComplete(obj2);
                return false;
            }
        });
        cn.fly.verify.e.a().b("[FlyVerify] ==>%s", "get result , cancel timeout");
        return true;
    }
}
