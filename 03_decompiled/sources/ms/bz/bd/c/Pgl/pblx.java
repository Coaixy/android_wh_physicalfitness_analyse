package ms.bz.bd.c.Pgl;

import ms.bz.bd.c.Pgl.pblz;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public abstract class pblx extends pblz.pgla {
    private static pblx st;

    public static class pgla {
        private String ix;
        private long st;

        public final void ix(String str, int i) {
            pblx st = pblx.st();
            if (st == null) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            long j = this.st;
            st.ix(currentTimeMillis - j, j, this.ix, str, i);
        }

        public final void st(String str) {
            this.ix = str;
            this.st = System.currentTimeMillis();
        }

        public final void st(String str, int i) {
            pblx st = pblx.st();
            if (st == null) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            long j = this.st;
            st.st(currentTimeMillis - j, j, this.ix, str, i);
        }
    }

    public abstract void ix(long j, long j2, String str, String str2, int i);

    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    public final Object st(int i, int i2, long j, String str, Object obj) throws Throwable {
        if (i == 131073) {
            if (str == null || !st(str)) {
                return null;
            }
            return (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "5838bc", new byte[]{11, 17});
        }
        if (i == 131074) {
            String[] strArr = (String[]) obj;
            if (str != null && strArr != null && strArr.length != 0) {
                st(str, new JSONObject(strArr[0]), new JSONObject(strArr[1]), new JSONObject(strArr[2]));
            }
        }
        return null;
    }

    public abstract void st(long j, long j2, String str, String str2, int i);

    public abstract void st(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    public abstract boolean st(String str);

    public static synchronized pblx st() {
        pblx pblxVar;
        synchronized (pblx.class) {
            pblxVar = st;
        }
        return pblxVar;
    }

    public static synchronized void st(pblx pblxVar) {
        synchronized (pblx.class) {
            st = pblxVar;
        }
    }
}
