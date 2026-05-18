package com.byazt.iv;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.byazt.qc.SSWebView;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, 477})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class tp {
    public static float dm = 0.0f;
    public static volatile int eb = -1;
    public static volatile float ix = -1.0f;
    public static volatile float k = -1.0f;
    public static volatile int l = -1;
    public static int mi = 13;
    public static volatile int re = -1;
    public static volatile int st = -1;

    public interface st {
        void st(View view);
    }

    public static boolean ax(Context context) {
        String sl = uh.sl("com.kllk.feature.screen.heteromorphism");
        if (context == null || context.getPackageManager() == null) {
            return false;
        }
        try {
            return context.getPackageManager().hasSystemFeature(sl);
        } catch (Throwable unused) {
            return true;
        }
    }

    public static int dm(Context context) {
        st(context);
        return l;
    }

    public static boolean e(Context context) {
        return Build.MANUFACTURER.equals("samsung");
    }

    public static int eb(Context context) {
        st(context);
        return re;
    }

    public static boolean ek(Context context) {
        String ix2 = v.ix();
        return ix2.equals("IN2010") || ix2.equals("IN2020") || ix2.equals("KB2000");
    }

    public static int f(Context context) {
        int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static int ix(float f, float f2) {
        if (f <= 0.0f) {
            f = 1.0f;
        }
        return (int) ((f2 / f) + 0.5f);
    }

    public static TextView iy(Context context) {
        if (context == null) {
            return null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#CC000000"));
        gradientDrawable.setCornerRadius(com.byazt.pep.st.ix().st(context, 4.0f));
        TextView textView = new TextView(context);
        textView.setClickable(false);
        textView.setFocusable(false);
        textView.setBackground(gradientDrawable);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.topMargin = (int) (eb(context) * (-0.3d));
        int l2 = l(context, 20.0f);
        int l3 = l(context, 11.0f);
        textView.setPadding(l2, l3, l2, l3);
        textView.setLayoutParams(layoutParams);
        textView.setTextColor(-1);
        textView.setTextSize(mi);
        textView.setGravity(17);
        return textView;
    }

    private static boolean k() {
        return ix < 0.0f || l < 0 || k < 0.0f || eb < 0 || re < 0;
    }

    public static int l(Context context, float f) {
        st(context);
        return (int) ((f * q(context)) + 0.5f);
    }

    public static int lg(Context context) {
        if (context == null) {
            context = com.byazt.hv.jf.getContext();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static int m(Context context) {
        if (context == null) {
            context = com.byazt.hv.jf.getContext();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public static float mi(Context context) {
        st(context);
        return k;
    }

    private static float q(Context context) {
        if (context == null) {
            context = com.byazt.hv.jf.getContext();
        }
        return context.getResources().getDisplayMetrics().density;
    }

    public static float re(Context context) {
        st(context);
        return ix;
    }

    public static boolean sl(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) loadClass.getMethod("hasNotchInScreen", null).invoke(loadClass, null)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int st(float f, float f2) {
        return (int) ((f2 * f) + 0.5f);
    }

    public static boolean t(Context context) {
        try {
            if ("V1938CT".equals(v.ix())) {
                return false;
            }
            Class<?> loadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            return ((Boolean) loadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(loadClass, 32)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static float v(Context context) {
        if (context == null) {
            context = com.byazt.hv.jf.getContext();
        }
        try {
            if (context.getApplicationContext().getResources().getIdentifier("status_bar_height", "dimen", "android") > 0) {
                return context.getApplicationContext().getResources().getDimensionPixelSize(r1);
            }
            return 0.0f;
        } catch (Throwable th) {
            com.byazt.hd.ax.ix("TTUtils", "Get StatusBarHeight failed:" + th.getMessage());
            return 0.0f;
        }
    }

    public static int ix(Context context, float f) {
        st(context);
        float mi2 = mi(context);
        if (mi2 <= 0.0f) {
            mi2 = 1.0f;
        }
        return (int) ((f / mi2) + 0.5f);
    }

    public static int k(Context context, float f) {
        st(context);
        float q = q(context);
        if (q <= 0.0f) {
            q = 1.0f;
        }
        return (int) ((f / q) + 0.5f);
    }

    private static boolean st(int i) {
        return i == 0 || i == 8 || i == 4;
    }

    public static void dm(Activity activity) {
        try {
            Class<?> cls = null;
            for (Class<?> cls2 : Activity.class.getDeclaredClasses()) {
                if (cls2.getSimpleName().contains("TranslucentConversionListener")) {
                    cls = cls2;
                }
            }
            Method declaredMethod = Activity.class.getDeclaredMethod("convertToTranslucent", cls);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(activity, null);
        } catch (Throwable unused) {
        }
    }

    public static void eb(final View view) {
        if (view == null) {
            return;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.iv.tp.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                tp.st(view, 8);
                ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration(0L).start();
            }
        });
        ofFloat.setDuration(800L);
        ofFloat.start();
    }

    public static int[] l(Context context) {
        st(context);
        return new int[]{eb, re};
    }

    public static Bitmap mi(View view) {
        if (view == null) {
            return null;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        view.draw(canvas);
        canvas.save();
        return createBitmap;
    }

    public static void re(View view) {
        if (view == null) {
            return;
        }
        st(view, 0);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.iv.tp.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationEnd(animator);
            }
        });
        ofFloat.setDuration(300L);
        ofFloat.start();
    }

    public static void st(Context context) {
        Resources resources;
        if (context == null) {
            context = com.byazt.hv.jf.getContext();
        }
        if (context == null || (resources = context.getResources()) == null) {
            return;
        }
        if (k()) {
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            ix = displayMetrics.density;
            l = displayMetrics.densityDpi;
            k = displayMetrics.scaledDensity;
            eb = displayMetrics.widthPixels;
            re = displayMetrics.heightPixels;
        }
        if (resources.getConfiguration() != null) {
            if (resources.getConfiguration().orientation == 1) {
                if (eb > re) {
                    int i = eb;
                    eb = re;
                    re = i;
                    return;
                }
                return;
            }
            if (eb < re) {
                int i2 = eb;
                eb = re;
                re = i2;
            }
        }
    }

    public static int[] ix(Context context) {
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        WindowManager windowManager = null;
        if (context == null) {
            return null;
        }
        try {
            windowManager = (WindowManager) context.getSystemService("window");
        } catch (Exception unused) {
        }
        int[] iArr = new int[2];
        if (windowManager != null) {
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                    bounds = currentWindowMetrics.getBounds();
                    iArr[0] = bounds.width();
                    iArr[1] = bounds.height();
                } else {
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                    iArr[0] = displayMetrics.widthPixels;
                    iArr[1] = displayMetrics.heightPixels;
                }
            } catch (Throwable unused2) {
            }
        }
        if (iArr[0] <= 0 || iArr[1] <= 0) {
            DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
            iArr[0] = displayMetrics2.widthPixels;
            iArr[1] = displayMetrics2.heightPixels;
        }
        return iArr;
    }

    public static int k(Context context) {
        st(context);
        return eb;
    }

    public static int[] l(View view) {
        if (view != null) {
            return new int[]{view.getWidth(), view.getHeight()};
        }
        return null;
    }

    private static void v(Activity activity) {
        Object obj;
        try {
            Method declaredMethod = Activity.class.getDeclaredMethod("getActivityOptions", null);
            declaredMethod.setAccessible(true);
            obj = declaredMethod.invoke(activity, null);
        } catch (Throwable unused) {
            obj = null;
        }
        try {
            Class<?> cls = null;
            for (Class<?> cls2 : Activity.class.getDeclaredClasses()) {
                if (cls2.getSimpleName().startsWith("TranslucentConversionListener")) {
                    cls = cls2;
                }
            }
            Method declaredMethod2 = Activity.class.getDeclaredMethod("convertToTranslucent", cls, ActivityOptions.class);
            declaredMethod2.setAccessible(true);
            declaredMethod2.invoke(activity, null, obj);
        } catch (Throwable unused2) {
        }
    }

    public static boolean k(View view) {
        return view != null && view.getVisibility() == 0;
    }

    public static void eb(@ForbidWrapParam Activity activity) {
        if (l()) {
            return;
        }
        try {
            final WeakReference weakReference = new WeakReference(activity);
            activity.getWindow().getDecorView().post(new Runnable() { // from class: com.byazt.iv.tp.4
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.nf.mi.st(new com.byazt.id.lg("check_notch") { // from class: com.byazt.iv.tp.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Activity activity2 = (Activity) weakReference.get();
                                if (activity2 != null && !tp.l()) {
                                    tp.st = tp.k(activity2) ? 1 : 0;
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static boolean k(Activity activity) {
        return re(activity) || st("ro.miui.notch", activity) == 1 || sl(activity) || t(activity) || ek(activity) || e(activity) || m(activity) || ax(activity);
    }

    public static boolean lg(Activity activity) {
        return (activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    private static boolean m(Activity activity) {
        try {
            if (activity.getWindow().getDecorView().getHeight() > 0 && activity.getWindow().getDecorView().getWidth() > 0) {
                if (lg((Context) activity) - activity.getWindow().getDecorView().getHeight() <= 0) {
                    return m((Context) activity) - activity.getWindow().getDecorView().getWidth() > 0;
                }
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static void l(Activity activity) {
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(com.umeng.analytics.pro.k.b);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public static boolean re(Activity activity) {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        try {
            WindowInsets rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
            return (rootWindowInsets != null ? rootWindowInsets.getDisplayCutout() : null) != null;
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            return false;
        }
    }

    public static void dm(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
    }

    public static boolean l() {
        return st != -1;
    }

    public static void mi(Activity activity) {
        try {
            v(activity);
        } catch (Throwable unused) {
        }
    }

    public static int[] ix(View view) {
        if (view == null) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    public static void ix(View view, int i, int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        st(view, (ViewGroup.MarginLayoutParams) layoutParams, i, i2, i3, i4);
    }

    public static float st(Context context, float f) {
        st(context);
        return TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }

    public static void st(View view, int i, int i2, int i3, int i4) {
        Rect rect = new Rect();
        view.getHitRect(rect);
        rect.top -= i;
        rect.bottom += i2;
        rect.left -= i3;
        rect.right += i4;
        ((View) view.getParent()).setTouchDelegate(new com.byazt.hd.dm(rect, view));
    }

    public static void ix(Activity activity) {
        try {
            l(activity);
            activity.getWindow().addFlags(134217728);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public static boolean ix() {
        return st == 1 || st == -1;
    }

    public static void ix(View view, final float f) {
        if (view != null && f > 0.0f) {
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.byazt.iv.tp.7
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view2, Outline outline) {
                    if (outline == null) {
                        return;
                    }
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), f);
                }
            });
            view.setClipToOutline(true);
        }
    }

    public static int[] st(View view) {
        if (view == null || view.getVisibility() != 0) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    public static void st(View view, int i) {
        if (view == null || view.getVisibility() == i || !st(i)) {
            return;
        }
        view.setVisibility(i);
    }

    public static void st(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
    }

    public static boolean st(SSWebView sSWebView) {
        if (sSWebView == null || !sSWebView.canGoBack()) {
            return false;
        }
        sSWebView.goBack();
        return true;
    }

    public static void st(final com.byazt.pn.l lVar) {
        if (lVar == null) {
            return;
        }
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.iv.tp.1
            @Override // java.lang.Runnable
            public void run() {
                WebSettings settings;
                WebView webView = com.byazt.pn.l.this.getWebView();
                if (webView == null || (settings = webView.getSettings()) == null) {
                    return;
                }
                settings.setTextZoom(100);
            }
        });
    }

    public static void st(TextView textView, CharSequence charSequence) {
        if (textView == null || TextUtils.isEmpty(charSequence)) {
            return;
        }
        textView.setText(charSequence);
    }

    private static void st(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3, int i4) {
        if (view == null || marginLayoutParams == null) {
            return;
        }
        if (marginLayoutParams.leftMargin == i && marginLayoutParams.topMargin == i2 && marginLayoutParams.rightMargin == i3 && marginLayoutParams.bottomMargin == i4) {
            return;
        }
        if (i != -3) {
            marginLayoutParams.leftMargin = i;
        }
        if (i2 != -3) {
            marginLayoutParams.topMargin = i2;
        }
        if (i3 != -3) {
            marginLayoutParams.rightMargin = i3;
        }
        if (i4 != -3) {
            marginLayoutParams.bottomMargin = i4;
        }
        view.setLayoutParams(marginLayoutParams);
    }

    public static boolean st() {
        try {
            return !((KeyguardManager) com.byazt.hv.jf.getContext().getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static JSONObject st(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!jSONObject.has("app_scene")) {
                jSONObject.put("app_scene", com.byazt.hv.dm.iy().st() ? 1 : 0);
            }
            if (!jSONObject.has("lock_scene")) {
                jSONObject.put("lock_scene", !st() ? 1 : 0);
            }
            if (str != null && !str.isEmpty() && !jSONObject.has("auto_show_check")) {
                jSONObject.put("auto_show_check", str);
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.l("addShowScene error " + th.toString());
        }
        return jSONObject;
    }

    public static void st(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(3846);
            ix(activity);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public static void st(View view, View view2) {
        int safeInsetTop;
        if (view == null || view2 == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 28 && dm == 0.0f) {
                WindowInsets rootWindowInsets = view.getRootWindowInsets();
                DisplayCutout displayCutout = rootWindowInsets != null ? rootWindowInsets.getDisplayCutout() : null;
                if (displayCutout != null) {
                    safeInsetTop = displayCutout.getSafeInsetTop();
                    dm = safeInsetTop;
                }
            }
            if (dm == 0.0f) {
                return;
            }
            float max = Math.max(v(view2.getContext()), dm);
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).topMargin = (int) (r1.topMargin + max);
            }
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) layoutParams).topMargin = (int) (r1.topMargin + max);
            }
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) (r1.topMargin + max);
            }
            view2.setLayoutParams(layoutParams);
        } catch (Throwable unused) {
        }
    }

    public static int st(String str, Activity activity) {
        com.byazt.ze.iy iyVar;
        if (!qj.e() || (iyVar = (com.byazt.ze.iy) com.byazt.zx.l.st("system_info")) == null) {
            return 0;
        }
        return iyVar.getInt(str);
    }

    public static void st(View view, View.OnClickListener onClickListener, String str) {
        if (view == null) {
            com.byazt.hd.ax.k("OnclickListener ", str + " is null , can not set OnClickListener !!!");
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    public static void st(View view, View.OnTouchListener onTouchListener, String str) {
        if (view == null) {
            com.byazt.hd.ax.k("OnTouchListener ", str + " is null , can not set OnTouchListener !!!");
            return;
        }
        view.setOnTouchListener(onTouchListener);
    }

    public static void st(final View view, final st stVar) {
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.iv.tp.5
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                view.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                st stVar2 = stVar;
                if (stVar2 != null) {
                    stVar2.st(view);
                }
            }
        });
    }

    public static void st(View view, final com.byazt.tmb.zw zwVar) {
        if (view == null || zwVar == null) {
            return;
        }
        view.setClickable(true);
        view.setFocusable(true);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.iv.tp.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                mi.st(com.byazt.hv.jf.getContext(), com.byazt.tmb.zw.this);
            }
        });
    }

    public static void st(TextView textView, String str, Context context) {
        if (textView == null || TextUtils.isEmpty(str) || context == null) {
            return;
        }
        textView.setText(str);
        textView.setTextSize(2, 8.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#1F161823"));
        gradientDrawable.setCornerRadius(l(context, 3.0f));
        textView.setBackgroundDrawable(gradientDrawable);
        textView.setTextColor(com.byazt.hd.i.lg(context, "tt_adx_logo_desc"));
        textView.setGravity(17);
        textView.setPadding(l(context, 2.0f), l(context, 3.0f), l(context, 2.0f), l(context, 3.0f));
    }

    public static void st(TextView textView, com.byazt.tmb.zw zwVar) {
        if (textView != null && zwVar != null) {
            String ht = zwVar.ht();
            if (TextUtils.isEmpty(ht)) {
                st(textView);
                st((View) textView, zwVar);
                return;
            } else {
                st(textView, ht, com.byazt.hv.jf.getContext());
                return;
            }
        }
        st(textView);
    }

    public static void st(TextView textView, com.byazt.tmb.zw zwVar, int i, int i2) {
        if (textView != null && zwVar != null) {
            String ht = zwVar.ht();
            if (TextUtils.isEmpty(ht)) {
                st(textView, i, i2);
                st((View) textView, zwVar);
                return;
            } else {
                st(textView, ht, com.byazt.hv.jf.getContext());
                return;
            }
        }
        st(textView, i, i2);
    }

    private static void st(TextView textView) {
        if (textView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        layoutParams.width = l(com.byazt.hv.jf.getContext(), 32.0f);
        layoutParams.height = l(com.byazt.hv.jf.getContext(), 14.0f);
        textView.setLayoutParams(layoutParams);
    }

    private static void st(TextView textView, int i, int i2) {
        if (i <= 0) {
            i = 32;
        }
        if (i2 <= 0) {
            i2 = 14;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        layoutParams.width = l(com.byazt.hv.jf.getContext(), i);
        layoutParams.height = l(com.byazt.hv.jf.getContext(), i2);
        textView.setLayoutParams(layoutParams);
    }

    @Deprecated
    public static void st(Context context, String str, int i) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        Toast toast = new Toast(context);
        LinearLayout linearLayout = new LinearLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#CC000000"));
        gradientDrawable.setCornerRadius(com.byazt.pep.st.ix().st(context, 4.0f));
        linearLayout.setBackground(gradientDrawable);
        TextView textView = new TextView(context);
        textView.setClickable(false);
        textView.setFocusable(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        int l2 = l(context, 20.0f);
        int l3 = l(context, 11.0f);
        textView.setPadding(l2, l3, l2, l3);
        textView.setLayoutParams(layoutParams);
        textView.setTextColor(-1);
        textView.setTextSize(mi);
        textView.setGravity(17);
        textView.setText(str);
        linearLayout.addView(textView);
        toast.setView(linearLayout);
        toast.setGravity(17, 0, 0);
        toast.setDuration(i);
        toast.show();
    }
}
