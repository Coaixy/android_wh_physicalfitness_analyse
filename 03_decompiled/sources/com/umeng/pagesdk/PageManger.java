package com.umeng.pagesdk;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import com.efs.sdk.base.EfsReporter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class PageManger {
    public static final String TAG = "PageManger";

    /* renamed from: a, reason: collision with root package name */
    private static Context f11439a = null;
    private static boolean b = false;
    private static EfsReporter c = null;
    private static PageConfigManger d = null;
    private static boolean e = true;
    private static float f = 0.0f;
    public static boolean isDebug = true;

    public static Context getApplicationContext() {
        return f11439a;
    }

    public static PageConfigManger getPageConfigManger() {
        return d;
    }

    public static float getRefreshRate() {
        return f;
    }

    public static EfsReporter getReporter() {
        return c;
    }

    public static void init(Context context, EfsReporter efsReporter) {
        if (context == null || efsReporter == null) {
            try {
                if (isDebug) {
                    Log.e(TAG, "init page manager error! parameter is null!");
                    return;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        if (isInit()) {
            if (isDebug) {
                Log.e(TAG, "invalid init ！");
            }
        } else {
            f11439a = context.getApplicationContext();
            c = efsReporter;
            d = new PageConfigManger(context, efsReporter);
            b = true;
        }
    }

    public static boolean isControlMainThread() {
        return e;
    }

    public static boolean isInit() {
        return b;
    }

    public static void onTracePageBegin(Activity activity, String str) {
        try {
            onTracePageBegin(activity, str, false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void onTracePageEnd(Activity activity, String str) {
        try {
            onTracePageEnd(activity, str, false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void setControlMainThread(boolean z) {
        e = z;
    }

    public static void onTracePageBegin(Activity activity, String str, boolean z) {
        float refreshRate;
        Display display;
        if (activity != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (z || (!str.equals("onCreate") && !str.equals("onStart") && !str.equals("onResume") && !str.equals("onPause"))) {
                        if (str.length() > 10) {
                            if (isDebug) {
                                Log.e(TAG, "tracePageBegin. method name is " + str + "method name over length !");
                                return;
                            }
                            return;
                        }
                        if (e && !e.a(activity.getApplicationContext()) && isDebug) {
                            Log.e(TAG, "tracePageBegin. Non main process !");
                        }
                        String name = activity.getClass().getName();
                        if (f <= 0.0f) {
                            if (Build.VERSION.SDK_INT >= 30) {
                                display = activity.getDisplay();
                                refreshRate = display.getRefreshRate();
                            } else {
                                refreshRate = activity.getWindowManager().getDefaultDisplay().getRefreshRate();
                            }
                            f = refreshRate;
                        }
                        d.a(name, str, z);
                        return;
                    }
                    if (isDebug) {
                        Log.e(TAG, "tracePageBegin. parameter illegality!");
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        if (isDebug) {
            Log.e(TAG, "tracePageBegin. parameter null!");
        }
    }

    public static void onTracePageEnd(Activity activity, String str, boolean z) {
        if (activity != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (z || (!str.equals("onCreate") && !str.equals("onStart") && !str.equals("onResume") && !str.equals("onPause"))) {
                        if (str.length() <= 10) {
                            if (e && !e.a(activity.getApplicationContext()) && isDebug) {
                                Log.e(TAG, "tracePageBegin. Non main process !");
                            }
                            d.b(activity.getClass().getName(), str, z);
                            return;
                        }
                        if (isDebug) {
                            Log.e(TAG, "tracePageEnd. method name is " + str + "method name over length !");
                            return;
                        }
                        return;
                    }
                    if (isDebug) {
                        Log.e(TAG, "tracePageEnd. parameter illegality!");
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        if (isDebug) {
            Log.e(TAG, "tracePageEnd. parameter null!");
        }
    }
}
