package com.vivo.push.util;

import android.content.Context;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ContextDelegate {
    private static final String TAG = "ContextDelegate";
    private static Context mContext = null;
    private static volatile Method mCreateCredentialProtectedStorageContext = null;
    private static volatile Method mCreateDeviceProtectedStorageContext = null;
    private static boolean mDelegateEnable = false;
    private static volatile Boolean mIsFbeProject;
    private static volatile Boolean mIsFdeProject;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static ContextDelegate f11709a = new ContextDelegate();
    }

    private static synchronized Context createCredentialProtectedStorageContext(Context context) {
        Context context2;
        synchronized (ContextDelegate.class) {
            try {
                try {
                    if (mCreateCredentialProtectedStorageContext == null) {
                        mCreateCredentialProtectedStorageContext = Context.class.getMethod("createCredentialProtectedStorageContext", null);
                    }
                    context2 = (Context) mCreateCredentialProtectedStorageContext.invoke(context, null);
                } catch (Exception e) {
                    e.printStackTrace();
                    return context;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return context2;
    }

    private static synchronized Context createDeviceProtectedStorageContext(Context context) {
        Context context2;
        synchronized (ContextDelegate.class) {
            try {
                try {
                    if (mCreateDeviceProtectedStorageContext == null) {
                        mCreateDeviceProtectedStorageContext = Context.class.getMethod("createDeviceProtectedStorageContext", null);
                    }
                    context2 = (Context) mCreateDeviceProtectedStorageContext.invoke(context, null);
                } catch (Exception e) {
                    e.printStackTrace();
                    return context;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return context2;
    }

    public static Context getContext(Context context) {
        if ((!isFBEProject() && !isFDEProject()) || context == null) {
            return context;
        }
        Context context2 = mContext;
        if (context2 != null) {
            return context2;
        }
        setContext(context);
        return mContext;
    }

    public static ContextDelegate getInstance() {
        return a.f11709a;
    }

    public static synchronized boolean isFBEProject() {
        synchronized (ContextDelegate.class) {
            if (mIsFbeProject == null) {
                try {
                    mIsFbeProject = Boolean.valueOf("file".equals(m.a("ro.crypto.type", "unknow")));
                    t.b(TAG, "mIsFbeProject = " + mIsFbeProject.toString());
                } catch (Exception e) {
                    t.a(TAG, "mIsFbeProject = " + e.getMessage());
                }
            }
            if (mIsFbeProject == null) {
                return false;
            }
            return mIsFbeProject.booleanValue();
        }
    }

    private static synchronized boolean isFDEProject() {
        synchronized (ContextDelegate.class) {
            if (mIsFdeProject == null) {
                try {
                    mIsFdeProject = Boolean.valueOf("block".equals(m.a("ro.crypto.type", "unknow")));
                    t.b(TAG, "mIsFdeProject = " + mIsFdeProject.toString());
                } catch (Exception e) {
                    t.a(TAG, "mIsFdeProject = " + e.getMessage());
                }
            }
            if (mIsFdeProject == null) {
                return false;
            }
            return mIsFdeProject.booleanValue();
        }
    }

    private static void setAppContext() {
        Context context = mContext;
        if (context == null) {
            return;
        }
        setContext(context);
    }

    private static void setContext(Context context) {
        mContext = !mDelegateEnable ? createCredentialProtectedStorageContext(context) : createDeviceProtectedStorageContext(context);
    }

    public static void setEnable(boolean z) {
        mDelegateEnable = z;
        setAppContext();
    }
}
