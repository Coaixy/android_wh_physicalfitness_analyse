package com.byazt.ixa;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.iv.qj;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

@com.byazt.od.st(st = {0, 1, 684, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static volatile eb eb = null;
    public static final String st = "eb";
    public final CopyOnWriteArraySet<String> ix = new CopyOnWriteArraySet<>();
    public final List<WeakReference<re>> l = new ArrayList(1);
    public final List<re> k = new ArrayList(1);

    private eb() {
        ix();
    }

    private void ix() {
        l();
    }

    private void l() {
        PackageInfo packageInfo;
        String[] strArr;
        Context context = jf.getContext();
        if (context == null) {
            return;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(packageName, 4096)) != null && (strArr = packageInfo.requestedPermissions) != null && strArr.length != 0) {
                for (int i = 0; i < strArr.length; i++) {
                    if (!TextUtils.isEmpty(strArr[i])) {
                        this.ix.add(strArr[i]);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static eb st() {
        if (eb == null) {
            synchronized (eb.class) {
                try {
                    if (eb == null) {
                        eb = new eb();
                    }
                } finally {
                }
            }
        }
        return eb;
    }

    public boolean ix(Context context, String str) {
        if (context == null) {
            return false;
        }
        return qj.e() ? l.st(context, str) && ix.st(context, str) == 0 : ix.st(context, str) == 0;
    }

    private void ix(Activity activity, String[] strArr, re reVar) {
        boolean st2;
        for (String str : strArr) {
            if (reVar != null) {
                try {
                    if (!this.ix.contains(str)) {
                        st2 = reVar.st(str, k.NOT_FOUND);
                    } else if (ix.st(activity, str) != 0) {
                        st2 = reVar.st(str, k.DENIED);
                    } else {
                        st2 = reVar.st(str, k.GRANTED);
                    }
                    if (st2) {
                        break;
                    }
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        }
        st(reVar);
    }

    private synchronized void st(String[] strArr, re reVar) {
        if (reVar == null) {
            return;
        }
        reVar.st(strArr);
        this.k.add(reVar);
        this.l.add(new WeakReference<>(reVar));
    }

    private List<String> l(Activity activity, String[] strArr, re reVar) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (this.ix.contains(str)) {
                if (!st(activity, str)) {
                    arrayList.add(str);
                } else if (reVar != null) {
                    reVar.st(str, k.GRANTED);
                }
            } else if (reVar != null) {
                reVar.st(str, k.NOT_FOUND);
            }
        }
        return arrayList;
    }

    private synchronized void st(re reVar) {
        try {
            Iterator<WeakReference<re>> it = this.l.iterator();
            while (it.hasNext()) {
                WeakReference<re> next = it.next();
                if (next.get() != reVar && next.get() != null) {
                }
                it.remove();
            }
            Iterator<re> it2 = this.k.iterator();
            while (it2.hasNext()) {
                if (it2.next() == reVar) {
                    it2.remove();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean st(Context context, String str) {
        if (context == null) {
            return false;
        }
        return qj.e() ? l.st(context, str) && ix.st(context, str) == 0 : ix.st(context, str) == 0;
    }

    public synchronized void st(Activity activity, String[] strArr, re reVar) {
        if (activity == null) {
            return;
        }
        try {
            st(strArr, reVar);
            List<String> l = l(activity, strArr, reVar);
            if (l.isEmpty()) {
                st(reVar);
            } else {
                ix.requestPermissions(activity, (String[]) l.toArray(new String[l.size()]), 1);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public synchronized void st(Activity activity, String[] strArr, int[] iArr) {
        try {
            new ArrayList(3);
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                String str = strArr[i];
                if (iArr[i] != -1) {
                    if (qj.e() && !l.st(activity, str)) {
                    }
                }
                if (iArr[i] != -1) {
                    iArr[i] = -1;
                }
            }
            st(strArr, iArr, (String[]) null);
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    private void st(String[] strArr, int[] iArr, String[] strArr2) {
        int i;
        try {
            int length = strArr.length;
            if (iArr.length < length) {
                length = iArr.length;
            }
            Iterator<WeakReference<re>> it = this.l.iterator();
            while (it.hasNext()) {
                re reVar = it.next().get();
                while (i < length) {
                    i = (reVar == null || reVar.st(strArr[i], iArr[i])) ? 0 : i + 1;
                    it.remove();
                    break;
                }
            }
            Iterator<re> it2 = this.k.iterator();
            while (it2.hasNext()) {
                it2.next();
                it2.remove();
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }
}
