package com.byazt.cvx;

import android.annotation.TargetApi;
import android.os.AsyncTask;

@com.byazt.od.st(st = {0, 1, 294, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static final st st = new C0143ix();

    @com.byazt.od.st(st = {0, 1, 294, 293})
    @TargetApi(11)
    /* renamed from: com.byazt.cvx.ix$ix, reason: collision with other inner class name */
    public static class C0143ix extends st {
        private C0143ix() {
            super();
        }

        @Override // com.byazt.cvx.ix.st
        public <T> void st(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
            try {
                asyncTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, tArr);
            } catch (Throwable unused) {
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 294, 29})
    public static class st {
        private st() {
        }

        public <T> void st(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
            try {
                asyncTask.executeOnExecutor(com.byazt.yo.ix.st, tArr);
            } catch (Throwable unused) {
            }
        }
    }

    public static <T> void st(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
        st.st(asyncTask, tArr);
    }
}
