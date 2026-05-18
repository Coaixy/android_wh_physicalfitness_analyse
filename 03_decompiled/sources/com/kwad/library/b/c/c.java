package com.kwad.library.b.c;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.utils.ab;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {
    private static final String CLAZZ_NAME = "com.kwad.library.b.c.c";
    private static final ThreadLocal<a> sAutoUnWrapModelTL = new ThreadLocal<>();
    private static final List<String> sAutoUnWrapStackList = new ArrayList();
    private static final Map<String, WeakReference<Context>> sResContextCache = new HashMap();

    public static class a {
        private WeakReference<Context> aDr;
        private int aDs;
        private StackTraceElement[] aDt;
        private int aDu;
        private long aDv;

        private a() {
            this.aDr = new WeakReference<>(null);
            this.aDs = 0;
            this.aDt = null;
            this.aDu = 0;
        }

        public static /* synthetic */ int c(a aVar) {
            int i = aVar.aDs;
            aVar.aDs = i + 1;
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clear() {
            this.aDr = new WeakReference<>(null);
            this.aDs = 0;
            this.aDt = null;
            this.aDu = 0;
            this.aDv = 0L;
        }

        public static /* synthetic */ int g(a aVar) {
            int i = aVar.aDu;
            aVar.aDu = i + 1;
            return i;
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    @Nullable
    private static Context a(String str, Context context) {
        WeakReference<Context> weakReference = sResContextCache.get(str + System.identityHashCode(context));
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private static boolean b(String str, Context context) {
        ThreadLocal<a> threadLocal = sAutoUnWrapModelTL;
        a aVar = threadLocal.get();
        byte b = 0;
        if (aVar == null) {
            threadLocal.set(new a(b));
        } else if (aVar.aDr.get() != context || Math.abs(System.currentTimeMillis() - aVar.aDv) >= 150) {
            aVar.clear();
            aVar.aDr = new WeakReference(context);
            aVar.aDv = System.currentTimeMillis();
        } else {
            a.c(aVar);
            if (aVar.aDs >= (context instanceof Application ? 15 : 5) && a(str, context, aVar)) {
                aVar.clear();
                return true;
            }
        }
        return false;
    }

    private static Context bb(Context context) {
        return context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Context bc(Context context) {
        return ((d) context).getDelegatedContext();
    }

    private static boolean bd(Context context) {
        return context instanceof d;
    }

    public static Application c(Application application, String str) {
        Objects.toString(application);
        if (application == null) {
            return null;
        }
        com.kwad.library.b.a ct = ct(str);
        Objects.toString(ct);
        if (ct == null || !ct.isLoaded() || (application instanceof d) || b(str, application)) {
            return application;
        }
        try {
            return new com.kwad.library.b.c.a(application, str);
        } catch (Throwable th) {
            th.getMessage();
            th.printStackTrace();
            return null;
        }
    }

    private static com.kwad.library.b.a ct(String str) {
        return com.kwad.library.solder.a.a.n(null, str);
    }

    private static List<String> getAutoUnWrapStackList() {
        List<String> list = sAutoUnWrapStackList;
        if (list.isEmpty()) {
            list.add("com.sensorsdata.analytics.android.sdk");
        }
        return list;
    }

    public static int getThemeResId(Context context) {
        if (!(context instanceof ContextThemeWrapper)) {
            if (context instanceof androidx.appcompat.view.ContextThemeWrapper) {
                return ((androidx.appcompat.view.ContextThemeWrapper) context).getThemeResId();
            }
            return 0;
        }
        Object a2 = ab.a((Object) context, "android.view.ContextThemeWrapper", "getThemeResId");
        if (a2 != null) {
            return ((Integer) a2).intValue();
        }
        return 0;
    }

    @NonNull
    public static Context m(Context context, String str) {
        if (context == null) {
            return null;
        }
        com.kwad.library.b.a ct = ct(str);
        if (ct == null || !ct.isLoaded() || (context instanceof d) || b(str, context)) {
            return context;
        }
        Context a2 = a(str, context);
        if (a2 != null) {
            return a2;
        }
        Context eVar = context instanceof ContextThemeWrapper ? new e((ContextThemeWrapper) context, str) : context instanceof androidx.appcompat.view.ContextThemeWrapper ? new f((androidx.appcompat.view.ContextThemeWrapper) context, str) : context instanceof ContextWrapper ? new g(context, str) : new g(context, str);
        a(str, context, eVar);
        return eVar;
    }

    public static Context unwrapContextIfNeed(Context context) {
        if (bd(context)) {
            context = bc(context);
        }
        if (!bd(context)) {
            return context;
        }
        for (int i = 0; i < 10; i++) {
            context = bc(context);
            if (!bd(context)) {
                return context;
            }
        }
        return context;
    }

    public static Object wrapSystemService(Object obj, String str, Context context) {
        if (!"layout_inflater".equals(str) || !(obj instanceof LayoutInflater)) {
            return obj;
        }
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        return layoutInflater.getContext() instanceof d ? layoutInflater : layoutInflater.cloneInContext(context);
    }

    private static void a(String str, Context context, Context context2) {
        sResContextCache.put(str + System.identityHashCode(context), new WeakReference<>(context2));
    }

    private static boolean a(String str, Context context, a aVar) {
        Context a2 = a(str, context);
        String name = a2 != null ? a2.getClass().getName() : "";
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (Arrays.equals(stackTrace, aVar.aDt)) {
            a.g(aVar);
            aVar.aDt = stackTrace;
            return aVar.aDu >= 5;
        }
        if (aVar.aDt == null) {
            aVar.aDt = stackTrace;
            int i = 0;
            int i2 = 0;
            while (i < stackTrace.length) {
                StackTraceElement stackTraceElement = stackTrace[i];
                String className = stackTraceElement.getClassName();
                Iterator<String> it = getAutoUnWrapStackList().iterator();
                while (it.hasNext()) {
                    if (className.contains(it.next())) {
                        return true;
                    }
                }
                String methodName = stackTraceElement.getMethodName();
                i++;
                if (i < stackTrace.length && CLAZZ_NAME.equals(className) && "wrapContextIfNeed".equals(methodName)) {
                    StackTraceElement stackTraceElement2 = stackTrace[i];
                    if (TextUtils.equals(name, stackTraceElement2.getClassName()) && "getBaseContext".equals(stackTraceElement2.getMethodName()) && (i2 = i2 + 1) >= 5) {
                        return true;
                    }
                }
            }
            return false;
        }
        aVar.clear();
        return false;
    }

    public static LayoutInflater a(LayoutInflater layoutInflater, String str) {
        com.kwad.library.b.a ct = ct(str);
        if (ct == null || !ct.isLoaded()) {
            return layoutInflater;
        }
        Context context = layoutInflater.getContext();
        if (context instanceof d) {
            return layoutInflater;
        }
        Context m = m(context, str);
        return m instanceof d ? layoutInflater.cloneInContext(m) : layoutInflater;
    }

    public static LayoutInflater a(Context context, Context context2) {
        LayoutInflater cloneInContext = LayoutInflater.from(bb(context)).cloneInContext(context2);
        a(cloneInContext);
        return cloneInContext;
    }

    private static void a(LayoutInflater layoutInflater) {
        ab.a(layoutInflater, "mFactory", (Object) null);
        ab.a(layoutInflater, "mFactory2", (Object) null);
    }

    public static Resources a(Resources resources, String str) {
        com.kwad.library.b.a ct = ct(str);
        if (ct != null && ct.isLoaded()) {
            Resources resources2 = ct.getResources();
            Objects.toString(resources2);
            return resources2 != null ? resources2 : resources;
        }
        Objects.toString(ct);
        return resources;
    }

    public static Resources.Theme a(Resources.Theme theme, Resources.Theme theme2, int i, String str) {
        Resources resources;
        com.kwad.library.b.a ct = ct(str);
        if (ct == null || !ct.isLoaded() || (resources = ct.getResources()) == null) {
            return theme;
        }
        if (theme2 != null) {
            return theme2;
        }
        Resources.Theme newTheme = resources.newTheme();
        newTheme.applyStyle(i, true);
        return newTheme;
    }

    public static ClassLoader a(ClassLoader classLoader, String str) {
        com.kwad.library.b.a.b DF;
        com.kwad.library.b.a ct = ct(str);
        return (ct == null || !ct.isLoaded() || (DF = ct.DF()) == null) ? classLoader : DF;
    }
}
