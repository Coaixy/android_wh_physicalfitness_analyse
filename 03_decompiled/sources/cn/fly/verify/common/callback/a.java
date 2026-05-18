package cn.fly.verify.common.callback;

import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.j;
import cn.fly.verify.pure.entity.PreVerifyResult;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private boolean f1597a;
    private int b;
    private final OperationCallback<PreVerifyResult> c;

    public a(OperationCallback<PreVerifyResult> operationCallback, j... jVarArr) {
        int i = 0;
        for (j jVar : jVarArr) {
            if (jVar != null) {
                i++;
            }
        }
        this.b = i;
        this.c = operationCallback;
    }

    public void a(VerifyException verifyException) {
        if (this.f1597a) {
            cn.fly.verify.util.j.a(cn.fly.verify.util.a.c()).a();
            return;
        }
        if (this.b == 1) {
            this.c.onFailure(verifyException);
        }
        this.b--;
    }

    public boolean a(PreVerifyResult preVerifyResult) {
        if (this.f1597a) {
            cn.fly.verify.util.j.a(cn.fly.verify.util.a.c()).a();
            return false;
        }
        this.f1597a = true;
        this.c.onComplete(preVerifyResult);
        cn.fly.verify.util.j.a(cn.fly.verify.util.a.c()).a();
        return true;
    }
}
