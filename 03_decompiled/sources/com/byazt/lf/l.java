package com.byazt.lf;

import android.util.SparseArray;
import com.byazt.hd.ax;
import com.bytedance.sdk.openadsdk.TTC;
import com.bytedance.sdk.openadsdk.TTILog;
import com.bytedance.sdk.openadsdk.TTM;
import java.lang.reflect.Method;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1401, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {

    public interface st {
        void eb(String str, String str2);

        void ix(String str, String str2);

        void ix(String str, String str2, Throwable th);

        void k(String str, String str2);

        void l(String str, String str2);

        void st();

        void st(String str, String str2);

        void st(String str, String str2, Throwable th);

        void st(String str, Throwable th);
    }

    public static boolean ix(Object obj) {
        Boolean bool;
        if (obj == null || !(obj instanceof Function)) {
            return false;
        }
        try {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, -99999986);
            sparseArray.put(-99999985, SparseArray.class);
            SparseArray sparseArray2 = (SparseArray) ((Function) obj).apply(sparseArray);
            if (sparseArray2 != null && (bool = (Boolean) sparseArray2.get(-99999978)) != null) {
                if (bool.booleanValue()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            ax.st(e);
        }
        return false;
    }

    private static String k(Object obj) {
        if (obj == null) {
            return "";
        }
        TTC ttc = obj instanceof Class ? (TTC) ((Class) obj).getAnnotation(TTC.class) : (TTC) obj.getClass().getAnnotation(TTC.class);
        return ttc == null ? "" : ttc.value();
    }

    public static void l(Object obj) {
        String str = "";
        try {
            if (ix(obj)) {
                SparseArray sparseArray = new SparseArray();
                sparseArray.put(-99999987, -8999923);
                sparseArray.put(-99999985, String.class);
                str = (String) ((Function) obj).apply(sparseArray);
            } else {
                TTC ttc = (TTC) obj.getClass().getAnnotation(TTC.class);
                if (ttc != null) {
                    str = k(ttc);
                }
            }
        } catch (Throwable unused) {
        }
        str.hashCode();
        if (str.equals("net")) {
            com.byazt.rr.l.st = null;
        }
    }

    public static void st(Object obj) {
        try {
            if (!ix(obj)) {
                if (obj != null) {
                    st(null, obj, k(obj), false);
                    return;
                }
                return;
            }
            Function function = (Function) obj;
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, -8999924);
            sparseArray.put(-99999985, Object.class);
            Object apply = function.apply(sparseArray);
            if (apply != null) {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(-99999987, -8999923);
                sparseArray2.put(-99999985, String.class);
                st(function, apply, (String) function.apply(sparseArray2), true);
            }
        } catch (Throwable th) {
            ax.ix("HookObject", "register object  " + obj + " failed for: " + th.getMessage());
        }
    }

    @com.byazt.od.st(st = {0, 1, 1401, 877})
    public static class ix implements st {
        public Function ix;
        public Object st;

        public ix(Object obj) {
            this.st = obj;
        }

        @Override // com.byazt.lf.l.st
        public void eb(String str, String str2) {
            if (this.ix != null) {
                st(-8999905, str, str2, null);
            }
            Object obj = this.st;
            if (obj != null) {
                ((TTILog) obj).e(str, str2);
            }
        }

        @Override // com.byazt.lf.l.st
        public void ix(String str, String str2) {
            if (this.ix != null) {
                st(-8999901, str, str2, null);
            }
            Object obj = this.st;
            if (obj != null) {
                ((TTILog) obj).d(str, str2);
            }
        }

        @Override // com.byazt.lf.l.st
        public void k(String str, String str2) {
            if (this.ix != null) {
                st(-8999903, str, str2, null);
            }
            Object obj = this.st;
            if (obj != null) {
                ((TTILog) obj).w(str, str2);
            }
        }

        @Override // com.byazt.lf.l.st
        public void l(String str, String str2) {
            if (this.ix != null) {
                st(-8999902, str, str2, null);
            }
            Object obj = this.st;
            if (obj != null) {
                ((TTILog) obj).i(str, str2);
            }
        }

        @Override // com.byazt.lf.l.st
        public void st(String str, String str2) {
            if (this.ix != null) {
                st(-8999900, str, str2, null);
            }
            Object obj = this.st;
            if (obj != null) {
                ((TTILog) obj).v(str, str2);
            }
        }

        public ix(Function<SparseArray<Object>, Object> function) {
            this.ix = function;
        }

        @Override // com.byazt.lf.l.st
        public void ix(String str, String str2, Throwable th) {
            if (this.ix != null) {
                st(-8999905, str, str2, th);
            }
            Object obj = this.st;
            if (obj != null) {
                ((TTILog) obj).e(str, str2, th);
            }
        }

        @Override // com.byazt.lf.l.st
        public void st(String str, String str2, Throwable th) {
            if (this.ix != null) {
                st(-8999903, str, str2, th);
            }
            Object obj = this.st;
            if (obj != null) {
                ((TTILog) obj).w(str, str2, th);
            }
        }

        @Override // com.byazt.lf.l.st
        public void st(String str, Throwable th) {
            if (this.ix != null) {
                st(-8999905, str, null, th);
            }
            Object obj = this.st;
            if (obj != null) {
                ((TTILog) obj).e(str, th);
            }
        }

        @Override // com.byazt.lf.l.st
        public void st() {
            if (this.ix != null) {
                SparseArray sparseArray = new SparseArray();
                sparseArray.put(-99999987, -8999907);
                sparseArray.put(-99999985, Void.class);
                this.ix.apply(sparseArray);
            }
            Object obj = this.st;
            if (obj != null) {
                ((TTILog) obj).flush();
            }
        }

        private void st(int i, String str, String str2, Throwable th) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, Integer.valueOf(i));
            sparseArray.put(-99999985, Void.class);
            sparseArray.put(-8999920, str);
            sparseArray.put(-8999921, str2);
            sparseArray.put(-8999922, th);
            this.ix.apply(sparseArray);
        }
    }

    private static void ix(Function<SparseArray<Object>, Object> function, Object obj, boolean z) {
        if (ax.l()) {
            com.byazt.rr.l lVar = new com.byazt.rr.l();
            com.byazt.rr.l.st = lVar;
            try {
                for (Method method : obj.getClass().getDeclaredMethods()) {
                    if (z) {
                        SparseArray<Object> sparseArray = new SparseArray<>();
                        sparseArray.put(-99999987, -8999909);
                        sparseArray.put(-99999985, Integer.class);
                        sparseArray.put(-8999925, method);
                        Integer num = (Integer) function.apply(sparseArray);
                        if (num != null) {
                            method.setAccessible(true);
                            lVar.st(num.intValue(), method);
                        }
                    } else {
                        TTM ttm = (TTM) method.getAnnotation(TTM.class);
                        if (ttm != null) {
                            method.setAccessible(true);
                            lVar.st(ttm.value(), method);
                        }
                    }
                }
            } catch (Throwable th) {
                ax.st(th);
            }
            lVar.st(obj);
        }
    }

    private static void st(Function<SparseArray<Object>, Object> function, Object obj, String str, boolean z) {
        if (obj == null) {
            return;
        }
        str.hashCode();
        if (str.equals("log")) {
            st(function, obj, z);
        } else if (str.equals("net")) {
            ix(function, obj, z);
        }
        ax.ix("HookObject", "register object  " + obj + " successed~ ");
    }

    private static void st(Function<SparseArray<Object>, Object> function, Object obj, boolean z) {
        try {
            if (z) {
                com.byazt.br.ix.st((st) new ix(function), true);
            } else if (obj instanceof TTILog) {
                com.byazt.br.ix.st((st) new ix(obj), true);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public static com.byazt.rr.ix st(String str) {
        str.hashCode();
        if (str.equals("net")) {
            return com.byazt.rr.l.st;
        }
        return null;
    }
}
