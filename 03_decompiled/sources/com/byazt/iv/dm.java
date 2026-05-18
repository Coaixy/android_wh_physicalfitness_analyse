package com.byazt.iv;

import android.text.TextUtils;
import com.byazt.hv.ax;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 111, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public static com.byazt.hv.ax ix;
    public static final Map<String, st> st = Collections.synchronizedMap(new HashMap());

    public interface st {
        void onDenied(String str);

        void onGranted();
    }

    private static st ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return st.remove(str);
    }

    public static void st(String str, String[] strArr, st stVar) {
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
            return;
        }
        st(str, stVar);
        TTDelegateActivity.st(str, strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.byazt.hv.ax ix() {
        if (ix == null) {
            ix = ax.st.st(com.byazt.ch.st.st(com.byazt.hv.jf.getContext()).st(4));
        }
        return ix;
    }

    public static void st(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (com.byazt.zq.ix.l()) {
            com.byazt.id.mi.l().execute(new com.byazt.id.lg("handleYes", 5) { // from class: com.byazt.iv.dm.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        dm.ix().st(str, (String) null);
                    } catch (Throwable unused) {
                    }
                }
            });
            return;
        }
        st ix2 = ix(str);
        if (ix2 == null) {
            return;
        }
        ix2.onGranted();
    }

    public static void st(final String str, final String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (com.byazt.zq.ix.l()) {
            com.byazt.id.mi.l().execute(new com.byazt.id.lg("handleNo", 5) { // from class: com.byazt.iv.dm.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        dm.ix().st(str, str2);
                    } catch (Throwable unused) {
                    }
                }
            });
            return;
        }
        st ix2 = ix(str);
        if (ix2 == null) {
            return;
        }
        ix2.onDenied(str2);
    }

    private static void st(final String str, final st stVar) {
        if (TextUtils.isEmpty(str) || stVar == null) {
            return;
        }
        if (com.byazt.zq.ix.l()) {
            com.byazt.id.mi.ix(new com.byazt.id.lg("addListener") { // from class: com.byazt.iv.dm.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.byazt.hd.ax.k("MultiProcess", "getListenerManager().registerPermissionListener...");
                        dm.ix().st(str, new com.byazt.wv.ix(stVar));
                    } catch (Throwable th) {
                        com.byazt.hd.ax.st(th);
                        com.byazt.hd.ax.k("MultiProcess", th.toString());
                    }
                }
            }, 5);
        } else {
            st.put(str, stVar);
        }
    }
}
