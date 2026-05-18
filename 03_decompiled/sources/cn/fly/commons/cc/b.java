package cn.fly.commons.cc;

import java.util.concurrent.CountDownLatch;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class b implements s<cn.fly.commons.t> {
    @Override // cn.fly.commons.cc.s
    public boolean a(cn.fly.commons.t tVar, Class<cn.fly.commons.t> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if (cn.fly.commons.x.b("004Idi^eh%ek").equals(str)) {
            objArr2[0] = tVar.a();
        } else if (cn.fly.commons.x.b("008^ehAehYedQchbg").equals(str) && objArr != null && objArr.length == 1) {
            objArr2[0] = tVar.a((CountDownLatch) objArr[0]);
        } else {
            if (!cn.fly.commons.x.b("005Gchehdk:ih").equals(str)) {
                return false;
            }
            objArr2[0] = Boolean.valueOf(tVar.b());
        }
        return true;
    }
}
