package com.byazt.zq;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.hv.jf;
import com.byazt.lf.k;
import com.hihonor.adsdk.base.mediation.adn.AdnConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 859, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements k.st {
    public static WeakReference<Context> ix;
    public static List<k.st> l;
    public static volatile re st;

    static {
        List<k.st> synchronizedList = Collections.synchronizedList(new ArrayList());
        l = synchronizedList;
        synchronizedList.add(new l());
        l.add(new com.byazt.ma.ix());
        l.add(new com.byazt.tk.st());
        l.add(new st(new com.byazt.ej.st(AdnConfig.a.hnadsb)));
        Iterator<k.st> it = l.iterator();
        while (it.hasNext()) {
            it.next().init();
        }
    }

    private re() {
    }

    private Context getContext() {
        WeakReference<Context> weakReference = ix;
        return (weakReference == null || weakReference.get() == null) ? jf.getContext() : ix.get();
    }

    private boolean ix(Uri uri) {
        return true;
    }

    public static re st(Context context) {
        if (context != null) {
            ix = new WeakReference<>(context.getApplicationContext());
        }
        if (st == null) {
            synchronized (re.class) {
                try {
                    if (st == null) {
                        st = new re();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    @Override // com.byazt.lf.k.st
    public int delete(Uri uri, String str, String[] strArr) {
        try {
            k.st st2 = st(uri);
            if (st2 != null) {
                return st2.delete(uri, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.byazt.lf.k.st
    public String getTableName() {
        return "";
    }

    @Override // com.byazt.lf.k.st
    public String getType(Uri uri) {
        try {
            k.st st2 = st(uri);
            if (st2 != null) {
                return st2.getType(uri);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.byazt.lf.k.st
    public void init() {
    }

    @Override // com.byazt.lf.k.st
    public void injectContext(Context context) {
        Iterator<k.st> it = l.iterator();
        while (it.hasNext()) {
            it.next().injectContext(context);
        }
    }

    @Override // com.byazt.lf.k.st
    public Uri insert(Uri uri, ContentValues contentValues) {
        try {
            k.st st2 = st(uri);
            if (st2 != null) {
                return st2.insert(uri, contentValues);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.byazt.lf.k.st
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        try {
            k.st st2 = st(uri);
            if (st2 != null) {
                return st2.query(uri, strArr, str, strArr2, str2);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.byazt.lf.k.st
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        try {
            k.st st2 = st(uri);
            if (st2 != null) {
                return st2.update(uri, contentValues, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    private k.st st(Uri uri) {
        if (uri == null || !ix(uri)) {
            return null;
        }
        String[] split = uri.getPath().split("/");
        if (split.length < 2) {
            return null;
        }
        String str = split[1];
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (k.st stVar : l) {
            if (str.equals(stVar.getTableName())) {
                return stVar;
            }
        }
        return null;
    }
}
