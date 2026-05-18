package com.huawei.hms.ads;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jf {
    private static final String Code = "CCP";
    private static jf Z;
    private Class<?> c;
    private final ej d;
    private final int e;
    private static final byte[] V = new byte[0];
    private static final byte[] I = new byte[0];
    private static Map<String, String[]> B = new ConcurrentHashMap();
    private int C = 0;
    private int S = 0;
    private int F = 0;
    private int D = 0;
    private int L = 0;

    /* renamed from: a, reason: collision with root package name */
    private int f5388a = 0;
    private int b = 100;

    private jf(Context context) {
        ej Code2 = ej.Code(context);
        this.d = Code2;
        this.e = Code2.Q();
        try {
            this.c = Class.forName("com.huawei.openalliance.ad.views.PPSNativeView");
        } catch (Throwable unused) {
            fh.I(Code, "init unClctViewClass error");
        }
    }

    private static jf I(Context context) {
        jf jfVar;
        synchronized (V) {
            try {
                if (Z == null) {
                    Z = new jf(context);
                }
                jfVar = Z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jfVar;
    }

    public static jf Code(Context context) {
        return I(context);
    }

    public void V(final Context context) {
        com.huawei.openalliance.ad.utils.i.B(new Runnable() { // from class: com.huawei.hms.ads.jf.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (!jf.this.d.ag()) {
                        jf.B.clear();
                        fh.V(jf.Code, "disabled");
                        return;
                    }
                    int P = jf.this.d.P() * 1000;
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - jf.this.d.ah() <= P && P != 0) {
                        fh.V(jf.Code, "check failed in %s", Integer.valueOf(P));
                        return;
                    }
                    fh.V(jf.Code, "check pass");
                    jf.this.d.I(currentTimeMillis);
                    Context context2 = context;
                    if (context2 instanceof Activity) {
                        jf.this.Code((Activity) context2);
                    } else {
                        fh.V(jf.Code, "not target");
                    }
                } catch (Throwable th) {
                    fh.Z(jf.Code, "process error: %s", th.getClass().getSimpleName());
                }
            }
        });
    }

    private String[] V(Activity activity) {
        this.C = 0;
        String[] strArr = new String[0];
        List<String> Code2 = Code(activity.getWindow().getDecorView(), this.f5388a);
        if (!com.huawei.openalliance.ad.utils.ag.Code(Code2)) {
            return (String[]) Code2.toArray(new String[Code2.size()]);
        }
        fh.Code(Code, "get contentAuto is null");
        return strArr;
    }

    public String Code() {
        if (this.d.ag()) {
            fh.Code(Code, "get AutoContentBundle");
            return com.huawei.openalliance.ad.utils.ad.V(B);
        }
        fh.Code(Code, "get AutoContentBundle off");
        B.clear();
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0088, code lost:
    
        if (android.text.TextUtils.isEmpty(r5) == false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.List<java.lang.String> Code(android.view.View r9, int r10) {
        /*
            r8 = this;
            if (r9 != 0) goto L4
            r9 = 0
            return r9
        L4:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r1 = r9 instanceof android.view.ViewGroup
            if (r1 == 0) goto Lc7
            int r10 = r10 + 1
            int r1 = r8.b
            if (r10 < r1) goto L23
            java.lang.String r9 = "CCP"
            java.lang.String r1 = "autoContentRur outer round %s "
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            com.huawei.hms.ads.fh.Code(r9, r1, r10)
            return r0
        L23:
            android.view.ViewGroup r9 = (android.view.ViewGroup) r9
            r1 = 0
            r2 = r1
        L27:
            int r3 = r9.getChildCount()
            if (r2 >= r3) goto Lc7
            android.view.View r3 = r9.getChildAt(r2)
            boolean r4 = r8.Code(r3)
            if (r4 == 0) goto L39
            goto Lc3
        L39:
            boolean r4 = r3 instanceof android.widget.TextView
            if (r4 == 0) goto La6
            boolean r4 = r3.isShown()
            if (r4 == 0) goto La6
            byte[] r4 = com.huawei.hms.ads.jf.I
            monitor-enter(r4)
            r5 = r3
            android.widget.TextView r5 = (android.widget.TextView) r5     // Catch: java.lang.Throwable -> L7e
            java.lang.CharSequence r5 = r5.getText()     // Catch: java.lang.Throwable -> L7e
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L7e
            int r6 = r8.C     // Catch: java.lang.Throwable -> L7e
            int r7 = r8.e     // Catch: java.lang.Throwable -> L7e
            if (r6 >= r7) goto L8e
            int r7 = r5.length()     // Catch: java.lang.Throwable -> L7e
            int r6 = r6 + r7
            int r7 = r8.e     // Catch: java.lang.Throwable -> L7e
            if (r6 <= r7) goto L8e
            int r6 = r8.C     // Catch: java.lang.Throwable -> L7e
            int r7 = r5.length()     // Catch: java.lang.Throwable -> L7e
            int r6 = r6 + r7
            r8.C = r6     // Catch: java.lang.Throwable -> L7e
            int r6 = r5.length()     // Catch: java.lang.Throwable -> L7e
            int r7 = r8.C     // Catch: java.lang.Throwable -> L7e
            int r6 = r6 - r7
            int r7 = r8.e     // Catch: java.lang.Throwable -> L7e
            int r6 = r6 + r7
            int r7 = r5.length()     // Catch: java.lang.Throwable -> L7e
            if (r6 <= r7) goto L80
            int r6 = r5.length()     // Catch: java.lang.Throwable -> L7e
            goto L80
        L7e:
            r9 = move-exception
            goto La4
        L80:
            java.lang.String r5 = r5.substring(r1, r6)     // Catch: java.lang.Throwable -> L7e
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L7e
            if (r6 != 0) goto La2
        L8a:
            r0.add(r5)     // Catch: java.lang.Throwable -> L7e
            goto La2
        L8e:
            int r6 = r8.C     // Catch: java.lang.Throwable -> L7e
            int r7 = r8.e     // Catch: java.lang.Throwable -> L7e
            if (r6 >= r7) goto La2
            int r7 = r5.length()     // Catch: java.lang.Throwable -> L7e
            int r6 = r6 + r7
            r8.C = r6     // Catch: java.lang.Throwable -> L7e
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L7e
            if (r6 != 0) goto La2
            goto L8a
        La2:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7e
            goto La6
        La4:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7e
            throw r9
        La6:
            int r4 = r8.C
            int r5 = r8.e
            if (r4 < r5) goto Lbc
            java.lang.String r9 = "CCP"
            java.lang.String r10 = "autoContentSize maxSize %s"
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            com.huawei.hms.ads.fh.Code(r9, r10, r1)
            return r0
        Lbc:
            java.util.List r3 = r8.Code(r3, r10)
            r0.addAll(r3)
        Lc3:
            int r2 = r2 + 1
            goto L27
        Lc7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.ads.jf.Code(android.view.View, int):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Code(Activity activity) {
        String simpleName = activity.getClass().getSimpleName();
        fh.Code(Code, "getActivityInfo-name: %s", activity.getClass().getSimpleName());
        if (!com.huawei.openalliance.ad.utils.bc.Code(simpleName)) {
            B.clear();
            B.put("activityName", new String[]{simpleName});
        }
        Map<Integer, String> Code2 = com.huawei.openalliance.ad.utils.m.Code(activity, this.d.R());
        if (!com.huawei.openalliance.ad.utils.al.Code(Code2)) {
            Code(activity, Code2);
            return;
        }
        fh.V(Code, "auto process");
        String[] V2 = V(activity);
        if (V2 == null || V2.length <= 0) {
            return;
        }
        B.put(com.huawei.openalliance.ad.constant.x.cu, V2);
    }

    private void Code(Activity activity, Map<Integer, String> map) {
        HashMap hashMap = new HashMap();
        this.S = 0;
        this.D = 0;
        this.L = 0;
        this.F = 0;
        Code(activity.getWindow().getDecorView(), map, hashMap, this.f5388a);
        if (com.huawei.openalliance.ad.utils.al.Code(hashMap)) {
            fh.Code(Code, "no get cfg, getAutoContent");
            String[] V2 = V(activity);
            if (V2 == null || V2.length <= 0) {
                return;
            }
            B.put(com.huawei.openalliance.ad.constant.x.cu, V2);
            return;
        }
        Code(hashMap, "title", B);
        if (!Code(hashMap, "content", B)) {
            fh.Code(Code, "no get cfg content, getAutoContent");
            String[] V3 = V(activity);
            if (V3 != null && V3.length > 0) {
                B.put(com.huawei.openalliance.ad.constant.x.cu, V3);
            }
        }
        Code(hashMap, com.huawei.openalliance.ad.constant.x.cy, B);
        Code(hashMap, com.huawei.openalliance.ad.constant.x.cz, B);
    }

    private void Code(View view, Map<Integer, String> map, Map<String, List<String>> map2, int i) {
        if (view instanceof ViewGroup) {
            int i2 = i + 1;
            if (i2 >= this.b) {
                fh.Code(Code, "clctCfgContentDepth outer round " + this.b);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (childAt instanceof TextView) {
                    Code(map, map2, childAt);
                }
                Code(childAt, map, map2, i2);
            }
        }
    }

    private void Code(Map<Integer, String> map, Map<String, List<String>> map2, View view) {
        int length;
        int i;
        int i2;
        int id = view.getId();
        if (!map.containsKey(Integer.valueOf(id))) {
            fh.V(Code, "invalid id");
            return;
        }
        TextView textView = (TextView) view;
        String charSequence = textView.getText() != null ? textView.getText().toString() : "";
        length = charSequence.length();
        String str = map.get(Integer.valueOf(id));
        List<String> arrayList = new ArrayList<>();
        if (map2.containsKey(str)) {
            arrayList = map2.get(str);
        }
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        String str2 = str != null ? str : "";
        switch (str2) {
            case "category":
                i = this.D;
                i2 = length + i;
                this.D = i2;
                break;
            case "title":
                i = this.F;
                i2 = length + i;
                this.F = i2;
                break;
            case "content":
                i = this.S;
                i2 = length + i;
                this.S = i2;
                break;
            case "subcategory":
                i = this.L;
                i2 = length + i;
                this.L = i2;
                break;
            default:
                i = 0;
                i2 = 0;
                break;
        }
        int i3 = this.e;
        if (i < i3) {
            if (i2 >= i3) {
                int length2 = (charSequence.length() + this.e) - i2;
                if (!TextUtils.isEmpty(charSequence.substring(0, length2))) {
                    arrayList.add(charSequence.substring(0, length2));
                }
            } else if (!TextUtils.isEmpty(charSequence)) {
                arrayList.add(charSequence);
            }
        }
        map2.put(str2, arrayList);
    }

    private boolean Code(View view) {
        Class<?> cls = this.c;
        return cls != null && cls.isInstance(view);
    }

    private boolean Code(Map<String, List<String>> map, String str, Map<String, String[]> map2) {
        if (!map.containsKey(str)) {
            return false;
        }
        List<String> list = map.get(str);
        if (!com.huawei.openalliance.ad.utils.ag.Code(list)) {
            map2.put(str, (String[]) list.toArray(new String[list.size()]));
            return true;
        }
        fh.Code(Code, "get %s is null " + str);
        return false;
    }
}
