package com.byazt.hv;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import java.util.HashSet;

@com.byazt.od.st(st = {0, 1, 26, 420})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class by {
    public static final HashSet<String> dm;
    public static final HashSet<String> mi;
    public static final boolean st = com.byazt.iv.qj.e();
    public static final boolean ix = st();
    public static int l = -1;
    public static int k = -1;
    public static int eb = -1;
    public static Handler re = null;

    static {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("HUAWEI C8812");
        hashSet.add("HUAWEI C8812E");
        hashSet.add("HUAWEI C8825D");
        hashSet.add("HUAWEI U8825D");
        hashSet.add("HUAWEI C8950D");
        hashSet.add("HUAWEI U8950D");
        mi = hashSet;
        HashSet<String> hashSet2 = new HashSet<>();
        hashSet2.add("ZTE V955");
        hashSet2.add("ZTE N881E");
        hashSet2.add("ZTE N881F");
        hashSet2.add("ZTE N880G");
        hashSet2.add("ZTE N880F");
        hashSet2.add("ZTE V889F");
        dm = hashSet2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(com.byazt.pn.l lVar) {
        if (lVar == null) {
            return;
        }
        lVar.setWebChromeClient(null);
        lVar.setWebViewClient(null);
        View view = lVar.getView();
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(view);
        }
        lVar.removeAllViews();
        try {
            lVar.destroy();
        } catch (Throwable unused) {
        }
    }

    public static void st(final Context context, final com.byazt.pn.l lVar) {
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.hv.by.1
            @Override // java.lang.Runnable
            public void run() {
                by.ix(context, lVar);
            }
        });
    }

    public static void ix(Context context, com.byazt.pn.l lVar) {
        if (context == null || lVar == null || !(context instanceof Activity)) {
            return;
        }
        Activity activity = (Activity) context;
        if (activity.isFinishing()) {
            try {
                lVar.loadUrl("about:blank");
                if (eb > 0) {
                    View rootView = lVar.getView().getRootView();
                    if (rootView instanceof ViewGroup) {
                        View childAt = ((ViewGroup) rootView).getChildAt(0);
                        childAt.setDrawingCacheEnabled(true);
                        Bitmap createBitmap = Bitmap.createBitmap(childAt.getDrawingCache());
                        childAt.setDrawingCacheEnabled(false);
                        ImageView imageView = new ImageView(activity);
                        imageView.setImageBitmap(createBitmap);
                        imageView.setVisibility(0);
                        ((ViewGroup) rootView).addView(imageView, new ViewGroup.LayoutParams(-1, -1));
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    private static boolean st() {
        return st;
    }

    public static void st(final com.byazt.pn.l lVar) {
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.hv.by.2
            @Override // java.lang.Runnable
            public void run() {
                by.l(com.byazt.pn.l.this);
            }
        });
    }
}
