package com.byazt.zx;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.SparseArray;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.ze.v;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1042, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements v, Function {
    public static File ix;
    public static final Set<String> l = new HashSet();
    public Map<String, com.byazt.yk.l> st = new ConcurrentHashMap();

    public k() {
        l.add("sp_bidding_opt_libra");
    }

    private com.byazt.xs.st ix() {
        return com.byazt.gv.eb.st() ? new com.byazt.gv.eb(null) : new com.byazt.gv.re(null);
    }

    private static File k() {
        String name;
        File filesDir = jf.getContext().getFilesDir();
        do {
            name = filesDir.getName();
            if (name == null) {
                break;
            }
            filesDir = filesDir.getParentFile();
        } while (!name.equals("files"));
        return new File(filesDir, "shared_prefs");
    }

    private com.byazt.yk.l l(String str) {
        int yb = jf.ix().yb();
        com.byazt.kl.re xr = jf.ix().xr();
        if (yb != 3 || Build.VERSION.SDK_INT == 27) {
            return new com.byazt.gv.k(jf.getContext().getSharedPreferences(k(str), 0));
        }
        File ix2 = ix(str);
        return new com.byazt.gv.l(ix2, st(ix2, str), st(str, xr.st), xr.ix);
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int intValue = ((Integer) sparseArray.get(0)).intValue();
        if (intValue == 1) {
            com.byazt.yk.l lVar = get((String) sparseArray.get(1));
            return lVar != null ? new com.byazt.yk.k(lVar) : lVar;
        }
        if (intValue == 2) {
            com.byazt.yk.l st = st((String) sparseArray.get(1), ((Integer) sparseArray.get(2)).intValue());
            return st != null ? new com.byazt.yk.k(st) : st;
        }
        if (intValue == 3) {
            com.byazt.yk.st encrypt = getEncrypt(((Integer) sparseArray.get(1)).intValue());
            return encrypt != null ? new com.byazt.yk.ix(encrypt) : encrypt;
        }
        if (intValue == 4) {
            store();
            return null;
        }
        if (intValue != 5) {
            return null;
        }
        st();
        return null;
    }

    @Override // com.byazt.ze.v
    public com.byazt.yk.l get(String str) {
        if (str == null) {
            str = "tt_sp";
        }
        com.byazt.yk.l lVar = this.st.get(str);
        if (lVar != null) {
            return lVar;
        }
        synchronized (this.st) {
            try {
                com.byazt.yk.l lVar2 = this.st.get(str);
                if (lVar2 != null) {
                    return lVar2;
                }
                com.byazt.yk.l l2 = l(str);
                this.st.put(str, l2);
                return l2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.ze.v
    public com.byazt.yk.st getEncrypt(int i) {
        if (i != 32) {
            return null;
        }
        return new com.byazt.om.st();
    }

    public com.byazt.yk.l st(String str, int i) {
        return get(str);
    }

    @Override // com.byazt.ze.v
    public void store() {
        Iterator<String> it = this.st.keySet().iterator();
        while (it.hasNext()) {
            com.byazt.yk.l lVar = this.st.get(it.next());
            if (lVar != null) {
                lVar.apply();
            }
        }
    }

    private com.byazt.xs.st st(File file, String str) {
        if (l.contains(str)) {
            return ix();
        }
        if (z.k < 6900) {
            return ix();
        }
        st(file);
        return new com.byazt.gv.st(null);
    }

    public static File ix(String str) {
        if (ix == null) {
            ix = k();
        }
        return new File(ix, k(str) + ".xml");
    }

    private static String k(String str) {
        return !str.startsWith("pangle_") ? "pangle_com.byted.pangle_".concat(str) : str;
    }

    private com.byazt.xs.ix st(String str, boolean z) {
        if (l.contains(str)) {
            return l();
        }
        com.byazt.om.st stVar = z ? new com.byazt.om.st() : null;
        if (Build.VERSION.SDK_INT != 27 && z.k >= 6900) {
            return new com.byazt.gv.st(stVar);
        }
        return l();
    }

    private com.byazt.xs.ix l() {
        if (com.byazt.gv.eb.st()) {
            return new com.byazt.gv.eb(null);
        }
        return new com.byazt.gv.re(null);
    }

    private void st(File file) {
        File file2 = new File(file.getParent(), file.getName() + ".prop");
        if (!file2.exists() || file2.length() <= 0) {
            return;
        }
        file.delete();
    }

    public void st() {
        synchronized (this.st) {
            this.st.clear();
        }
    }

    public static com.byazt.yk.l st(String str) {
        return ((v) l.st("kv_store_factory")).get(str);
    }

    public static SharedPreferences st(@ForbidWrapParam Context context, String str, int i) {
        return st(str);
    }
}
