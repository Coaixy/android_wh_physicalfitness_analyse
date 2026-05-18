package com.byazt.uzz;

import android.text.TextUtils;
import androidx.annotation.NonNull;

@com.byazt.od.st(st = {0, 1, 216, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {

    public interface st<T> {
        T ix();
    }

    public static <T> T st(boolean z, String str, @NonNull st<T> stVar) {
        try {
            return stVar.ix();
        } catch (Throwable th) {
            if (th instanceof com.byazt.uzz.st) {
                throw th;
            }
            l.st().st(z, th, str);
            if (TextUtils.isEmpty(str)) {
                throw th;
            }
            return null;
        }
    }

    public static <T> T st(st<T> stVar) {
        return (T) st(true, null, stVar);
    }

    public static void st(final Runnable runnable) {
        st(new st<Void>() { // from class: com.byazt.uzz.ix.1
            @Override // com.byazt.uzz.ix.st
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Void ix() {
                runnable.run();
                return null;
            }
        });
    }
}
