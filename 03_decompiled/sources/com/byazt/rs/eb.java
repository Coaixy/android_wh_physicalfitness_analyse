package com.byazt.rs;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.hd.ax;
import com.byazt.ys.gi;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 708, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static eb k;
    public final Set<String> st = new HashSet(1);
    public final List<re> ix = new ArrayList(1);
    public final List<WeakReference<re>> l = new ArrayList(1);

    private eb() {
        ix();
    }

    private void ix() {
        PackageInfo packageInfo;
        String[] strArr;
        Context context = com.byazt.cm.ix.getContext();
        if (context == null) {
            return;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(packageName, 4096)) != null && (strArr = packageInfo.requestedPermissions) != null && strArr.length != 0) {
                for (int i = 0; i < strArr.length; i++) {
                    if (!TextUtils.isEmpty(strArr[i])) {
                        this.st.add(strArr[i]);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    @NonNull
    private List<String> l(@NonNull Activity activity, @NonNull String[] strArr, @Nullable re reVar) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (this.st.contains(str)) {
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

    public static eb st() {
        if (k == null) {
            k = new eb();
        }
        return k;
    }

    private synchronized void st(@NonNull String[] strArr, @Nullable re reVar) {
        if (reVar != null) {
            reVar.st(strArr);
            this.ix.add(reVar);
            this.l.add(new WeakReference<>(reVar));
        }
    }

    private synchronized void st(@Nullable re reVar) {
        try {
            Iterator<WeakReference<re>> it = this.l.iterator();
            while (it.hasNext()) {
                WeakReference<re> next = it.next();
                if (next.get() != reVar && next.get() != null) {
                }
                it.remove();
            }
            Iterator<re> it2 = this.ix.iterator();
            while (it2.hasNext()) {
                if (it2.next() == reVar) {
                    it2.remove();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void ix(@NonNull Activity activity, @NonNull String[] strArr, @Nullable re reVar) {
        boolean st;
        for (String str : strArr) {
            if (reVar != null) {
                try {
                    if (!this.st.contains(str)) {
                        st = reVar.st(str, k.NOT_FOUND);
                    } else if (l.st(activity, str) != 0) {
                        st = reVar.st(str, k.DENIED);
                    } else {
                        st = reVar.st(str, k.GRANTED);
                    }
                    if (st) {
                        break;
                    }
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        }
        st(reVar);
    }

    public synchronized boolean st(@Nullable Context context, @NonNull String str) {
        if (context != null) {
            return gi.eb() ? ix.st(context, str) && (l.st(context, str) == 0 || !this.st.contains(str)) : l.st(context, str) == 0 || !this.st.contains(str);
        }
        return false;
    }

    public synchronized void st(@Nullable Activity activity, @NonNull String[] strArr, @Nullable re reVar) {
        if (activity != null) {
            try {
                st(strArr, reVar);
                List<String> l = l(activity, strArr, reVar);
                if (l.isEmpty()) {
                    st(reVar);
                } else {
                    l.requestPermissions(activity, (String[]) l.toArray(new String[l.size()]), 1);
                }
            } catch (Throwable th) {
                ax.st(th);
            }
        }
    }

    public synchronized void st(@NonNull Activity activity, @NonNull String[] strArr, @NonNull int[] iArr) {
        try {
            new ArrayList(3);
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                String str = strArr[i];
                if (iArr[i] != -1) {
                    if (gi.eb() && !ix.st(activity, str)) {
                    }
                }
                if (iArr[i] != -1) {
                    iArr[i] = -1;
                }
            }
            st(strArr, iArr);
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    private void st(@NonNull String[] strArr, @NonNull int[] iArr) {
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
            Iterator<re> it2 = this.ix.iterator();
            while (it2.hasNext()) {
                it2.next();
                it2.remove();
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }
}
