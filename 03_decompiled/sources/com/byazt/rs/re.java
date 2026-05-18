package com.byazt.rs;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 708, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class re {
    public static final String st = "re";
    public Looper ix = Looper.getMainLooper();
    public final Set<String> l = new HashSet(1);

    @com.byazt.od.st(st = {0, 1, 708, 689})
    /* renamed from: com.byazt.rs.re$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[k.values().length];
            st = iArr;
            try {
                iArr[k.GRANTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[k.DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                st[k.NOT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public synchronized boolean ix(String str) {
        com.byazt.orw.ix.ix(st, "permission not found:".concat(String.valueOf(str)));
        return true;
    }

    public abstract void st();

    public abstract void st(String str);

    public final synchronized boolean st(@NonNull String str, int i) {
        if (i == 0) {
            return st(str, k.GRANTED);
        }
        return st(str, k.DENIED);
    }

    public final synchronized boolean st(@NonNull final String str, k kVar) {
        this.l.remove(str);
        int i = AnonymousClass5.st[kVar.ordinal()];
        if (i != 1) {
            if (i == 2) {
                new Handler(this.ix).post(new Runnable() { // from class: com.byazt.rs.re.2
                    @Override // java.lang.Runnable
                    public void run() {
                        re.this.st(str);
                    }
                });
                return true;
            }
            if (i == 3) {
                if (ix(str)) {
                    if (this.l.isEmpty()) {
                        new Handler(this.ix).post(new Runnable() { // from class: com.byazt.rs.re.3
                            @Override // java.lang.Runnable
                            public void run() {
                                re.this.st();
                            }
                        });
                        return true;
                    }
                } else {
                    new Handler(this.ix).post(new Runnable() { // from class: com.byazt.rs.re.4
                        @Override // java.lang.Runnable
                        public void run() {
                            re.this.st(str);
                        }
                    });
                    return true;
                }
            }
        } else if (this.l.isEmpty()) {
            new Handler(this.ix).post(new Runnable() { // from class: com.byazt.rs.re.1
                @Override // java.lang.Runnable
                public void run() {
                    re.this.st();
                }
            });
            return true;
        }
        return false;
    }

    public final synchronized void st(@NonNull String[] strArr) {
        Collections.addAll(this.l, strArr);
    }
}
