package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class hz extends ContextThemeWrapper {
    private static final String[] f = {"android.widget", "android.webkit", "android.app"};

    /* renamed from: a, reason: collision with root package name */
    private Resources f2742a;
    private Resources.Theme b;
    private LayoutInflater c;
    private ClassLoader d;
    private int e;
    private a g;
    private LayoutInflater.Factory h;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public HashSet<String> f2744a = new HashSet<>();
        public HashMap<String, Constructor<?>> b = new HashMap<>();
    }

    public hz(Context context, int i, ClassLoader classLoader) {
        super(context, i);
        this.g = new a();
        this.h = new LayoutInflater.Factory() { // from class: com.amap.api.col.3nsl.hz.1
            @Override // android.view.LayoutInflater.Factory
            public final View onCreateView(String str, Context context2, AttributeSet attributeSet) {
                return hz.this.a(str, context2, attributeSet);
            }
        };
        this.f2742a = ib.b(context);
        this.d = classLoader;
        Resources.Theme b = ib.b();
        this.b = b;
        this.e = i;
        super.onApplyThemeResource(b, i, true);
        Objects.toString(this.d);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Resources resources = this.f2742a;
        return resources != null ? resources : super.getResources();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return super.getSystemService(str);
        }
        if (this.c == null) {
            LayoutInflater cloneInContext = ((LayoutInflater) super.getSystemService(str)).cloneInContext(this);
            this.c = cloneInContext;
            cloneInContext.setFactory(this.h);
            this.c = this.c.cloneInContext(this);
        }
        return this.c;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.b;
        return theme != null ? theme : super.getTheme();
    }

    public final void a(int i) {
        if (i != this.e) {
            this.e = i;
            super.onApplyThemeResource(this.b, i, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View a(java.lang.String r11, android.content.Context r12, android.util.AttributeSet r13) {
        /*
            r10 = this;
            com.amap.api.col.3nsl.hz$a r0 = r10.g
            java.util.HashSet<java.lang.String> r0 = r0.f2744a
            boolean r0 = r0.contains(r11)
            r1 = 0
            if (r0 == 0) goto Lc
            return r1
        Lc:
            com.amap.api.col.3nsl.hz$a r0 = r10.g
            java.util.HashMap<java.lang.String, java.lang.reflect.Constructor<?>> r0 = r0.b
            java.lang.Object r0 = r0.get(r11)
            java.lang.reflect.Constructor r0 = (java.lang.reflect.Constructor) r0
            if (r0 != 0) goto L8e
            java.lang.String r2 = "api.navi"
            r3 = 0
            boolean r2 = r11.contains(r2)     // Catch: java.lang.Throwable -> L28
            if (r2 == 0) goto L2b
            java.lang.ClassLoader r2 = r10.d     // Catch: java.lang.Throwable -> L28
            java.lang.Class r2 = r2.loadClass(r11)     // Catch: java.lang.Throwable -> L28
            goto L52
        L28:
            r2 = move-exception
            r4 = r1
            goto L68
        L2b:
            java.lang.String[] r2 = com.amap.api.col.p0003nsl.hz.f     // Catch: java.lang.Throwable -> L28
            int r4 = r2.length     // Catch: java.lang.Throwable -> L28
            r5 = r3
        L2f:
            if (r5 >= r4) goto L51
            r6 = r2[r5]     // Catch: java.lang.Throwable -> L28
            java.lang.ClassLoader r7 = r10.d     // Catch: java.lang.Throwable -> L4e
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4e
            r8.<init>()     // Catch: java.lang.Throwable -> L4e
            r8.append(r6)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r6 = "."
            r8.append(r6)     // Catch: java.lang.Throwable -> L4e
            r8.append(r11)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r6 = r8.toString()     // Catch: java.lang.Throwable -> L4e
            java.lang.Class r2 = r7.loadClass(r6)     // Catch: java.lang.Throwable -> L4e
            goto L52
        L4e:
            int r5 = r5 + 1
            goto L2f
        L51:
            r2 = r1
        L52:
            if (r2 != 0) goto L55
            goto L6c
        L55:
            java.lang.Class<android.view.ViewStub> r4 = android.view.ViewStub.class
            if (r2 == r4) goto L6c
            java.lang.ClassLoader r4 = r2.getClassLoader()     // Catch: java.lang.Throwable -> L64
            java.lang.ClassLoader r5 = r10.d     // Catch: java.lang.Throwable -> L64
            if (r4 == r5) goto L62
            goto L6c
        L62:
            r3 = 1
            goto L6c
        L64:
            r4 = move-exception
            r9 = r4
            r4 = r2
            r2 = r9
        L68:
            android.util.Log.getStackTraceString(r2)
            r2 = r4
        L6c:
            if (r3 != 0) goto L76
            com.amap.api.col.3nsl.hz$a r12 = r10.g
            java.util.HashSet<java.lang.String> r12 = r12.f2744a
            r12.add(r11)
            return r1
        L76:
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Class<android.util.AttributeSet> r4 = android.util.AttributeSet.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3, r4}     // Catch: java.lang.Throwable -> L8a
            java.lang.reflect.Constructor r0 = r2.getConstructor(r3)     // Catch: java.lang.Throwable -> L8a
            com.amap.api.col.3nsl.hz$a r2 = r10.g     // Catch: java.lang.Throwable -> L8a
            java.util.HashMap<java.lang.String, java.lang.reflect.Constructor<?>> r2 = r2.b     // Catch: java.lang.Throwable -> L8a
            r2.put(r11, r0)     // Catch: java.lang.Throwable -> L8a
            goto L8e
        L8a:
            r11 = move-exception
            android.util.Log.getStackTraceString(r11)
        L8e:
            if (r0 == 0) goto La0
            java.lang.Object[] r11 = new java.lang.Object[]{r12, r13}     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r11 = r0.newInstance(r11)     // Catch: java.lang.Throwable -> L9c
            android.view.View r11 = (android.view.View) r11     // Catch: java.lang.Throwable -> L9c
            r1 = r11
            goto La0
        L9c:
            r11 = move-exception
            android.util.Log.getStackTraceString(r11)
        La0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.hz.a(java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }
}
