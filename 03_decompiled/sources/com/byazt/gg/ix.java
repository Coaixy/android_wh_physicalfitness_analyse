package com.byazt.gg;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.gg.l;
import com.byazt.hd.ax;
import com.byazt.mr.ek;
import com.byazt.mr.i;
import com.byazt.mr.q;
import com.byazt.mr.qj;
import com.kwad.sdk.core.imageloader.core.ImageLoader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1014, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements i, Function {
    public volatile re st;

    private ix() {
    }

    private void ix(Context context, q qVar) {
        if (this.st != null) {
            ax.ix(ImageLoader.TAG, "already init!");
        }
        if (qVar == null) {
            qVar = eb.st(context);
        }
        this.st = new re(context, qVar);
    }

    public static i st(Context context, q qVar) {
        ix ixVar = new ix();
        ixVar.ix(context, qVar);
        return ixVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                com.byazt.mr.ax from = from((String) sparseArray.get(1));
                return from != null ? new ek(from) : from;
            case 2:
                st(((Double) sparseArray.get(1)).doubleValue());
                return null;
            case 3:
                clearMemoryCache(((Double) sparseArray.get(1)).doubleValue());
                return null;
            case 4:
                ix(((Double) sparseArray.get(1)).doubleValue());
                return null;
            case 5:
                st();
                return null;
            case 6:
                return getCacheStream((String) sparseArray.get(1), (String) sparseArray.get(2));
            case 7:
                return st((String) sparseArray.get(1), (String) sparseArray.get(2), (String) sparseArray.get(3));
            case 8:
                return Boolean.valueOf(ix((String) sparseArray.get(1), (String) sparseArray.get(2), (String) sparseArray.get(3)));
            default:
                return null;
        }
    }

    @Override // com.byazt.mr.i
    public void clearMemoryCache(double d) {
        if (this.st != null) {
            st(this.st.st(), d);
            st(this.st.ix(), d);
        }
    }

    @Override // com.byazt.mr.i
    public com.byazt.mr.ax from(String str) {
        return new l.ix(this.st).from(str);
    }

    @Override // com.byazt.mr.i
    public InputStream getCacheStream(String str, String str2) {
        if (this.st != null) {
            if (TextUtils.isEmpty(str2)) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                str2 = com.byazt.mo.l.st(str);
            }
            Collection<qj> ix = this.st.ix();
            if (ix != null) {
                Iterator<qj> it = ix.iterator();
                while (it.hasNext()) {
                    byte[] st = it.next().st((qj) str2);
                    if (st != null) {
                        return new ByteArrayInputStream(st);
                    }
                }
            }
            Collection<com.byazt.mr.k> l = this.st.l();
            if (l != null) {
                Iterator<com.byazt.mr.k> it2 = l.iterator();
                while (it2.hasNext()) {
                    InputStream st2 = it2.next().st(str2);
                    if (st2 != null) {
                        return st2;
                    }
                }
            }
        }
        return null;
    }

    public void st(double d) {
        clearMemoryCache(d);
        ix(d);
    }

    private void st(Collection<? extends com.byazt.mr.st> collection, double d) {
        if (collection == null) {
            return;
        }
        Iterator<? extends com.byazt.mr.st> it = collection.iterator();
        while (it.hasNext()) {
            it.next().st(d);
        }
    }

    public void ix(double d) {
        if (this.st != null) {
            st(this.st.l(), d);
        }
    }

    public boolean ix(String str, String str2, String str3) {
        if (this.st == null || TextUtils.isEmpty(str3)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            str2 = com.byazt.mo.l.st(str);
        }
        com.byazt.mr.k st = this.st.st(str3);
        if (st != null) {
            return st.ix(str2);
        }
        return false;
    }

    public void st() {
        ix(0.0d);
        clearMemoryCache(0.0d);
    }

    public InputStream st(String str, String str2, String str3) {
        if (this.st == null || TextUtils.isEmpty(str3)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            str2 = com.byazt.mo.l.st(str);
        }
        com.byazt.mr.k st = this.st.st(str3);
        if (st != null) {
            return st.st(str2);
        }
        return null;
    }
}
