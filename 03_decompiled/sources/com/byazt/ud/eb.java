package com.byazt.ud;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 240, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile eb st;
    public k eb;
    public Context ix;
    public ix k;
    public Map<com.byazt.ku.l, l> l = new HashMap();

    @com.byazt.od.st(st = {0, 1, 240, 210})
    /* renamed from: com.byazt.ud.eb$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[com.byazt.ku.l.values().length];
            st = iArr;
            try {
                iArr[com.byazt.ku.l.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[com.byazt.ku.l.ANR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                st[com.byazt.ku.l.CUSTOM_JAVA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private eb(@NonNull Context context) {
        this.ix = context;
        this.k = new ix(this.ix);
        this.eb = new k(this.ix);
    }

    public static eb st() {
        if (st != null) {
            return st;
        }
        throw new IllegalArgumentException("CrashContextAssembly not init");
    }

    public static void st(Context context) {
        if (st == null) {
            st = new eb(context);
        }
    }

    @Nullable
    private l st(com.byazt.ku.l lVar) {
        l lVar2 = this.l.get(lVar);
        if (lVar2 != null) {
            return lVar2;
        }
        int i = AnonymousClass1.st[lVar.ordinal()];
        if (i == 1) {
            lVar2 = new mi(this.ix, this.k, this.eb);
        } else if (i == 2) {
            lVar2 = new st(this.ix, this.k, this.eb);
        } else if (i == 3) {
            lVar2 = new re(this.ix, this.k, this.eb);
        }
        if (lVar2 != null) {
            this.l.put(lVar, lVar2);
        }
        return lVar2;
    }

    public com.byazt.ja.st st(com.byazt.ku.l lVar, com.byazt.ja.st stVar) {
        l st2;
        return (lVar == null || (st2 = st(lVar)) == null) ? stVar : st2.st(stVar);
    }
}
