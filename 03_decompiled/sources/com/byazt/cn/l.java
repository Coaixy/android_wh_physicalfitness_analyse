package com.byazt.cn;

import com.tencent.smtt.sdk.TbsListener;
import okhttp3.internal.http2.Header;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class l {
    public final com.byazt.iq.re dm;
    public final int lg;
    public final com.byazt.iq.re mi;
    public static final com.byazt.iq.re st = com.byazt.iq.re.st(":");
    public static final com.byazt.iq.re ix = com.byazt.iq.re.st(Header.RESPONSE_STATUS_UTF8);
    public static final com.byazt.iq.re l = com.byazt.iq.re.st(Header.TARGET_METHOD_UTF8);
    public static final com.byazt.iq.re k = com.byazt.iq.re.st(Header.TARGET_PATH_UTF8);
    public static final com.byazt.iq.re eb = com.byazt.iq.re.st(Header.TARGET_SCHEME_UTF8);
    public static final com.byazt.iq.re re = com.byazt.iq.re.st(Header.TARGET_AUTHORITY_UTF8);

    public l(String str, String str2) {
        this(com.byazt.iq.re.st(str), com.byazt.iq.re.st(str2));
    }

    public boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.mi.equals(lVar.mi) && this.dm.equals(lVar.dm)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.mi.hashCode() + 527) * 31) + this.dm.hashCode();
    }

    public String toString() {
        return com.byazt.jj.l.st("%s: %s", this.mi.st(), this.dm.st());
    }

    public l(com.byazt.iq.re reVar, String str) {
        this(reVar, com.byazt.iq.re.st(str));
    }

    public l(com.byazt.iq.re reVar, com.byazt.iq.re reVar2) {
        this.mi = reVar;
        this.dm = reVar2;
        this.lg = reVar.mi() + 32 + reVar2.mi();
    }
}
