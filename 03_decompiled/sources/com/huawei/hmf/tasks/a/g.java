package com.huawei.hmf.tasks.a;

import android.app.Activity;
import android.app.Fragment;
import com.huawei.hmf.tasks.ExecuteResult;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class g extends Fragment {
    public static final WeakHashMap<Activity, WeakReference<g>> b = new WeakHashMap<>();

    /* renamed from: a, reason: collision with root package name */
    public final List<WeakReference<ExecuteResult<?>>> f5276a = new ArrayList();

    public final void a(ExecuteResult executeResult) {
        synchronized (this.f5276a) {
            this.f5276a.add(new WeakReference<>(executeResult));
        }
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        synchronized (this.f5276a) {
            try {
                Iterator<WeakReference<ExecuteResult<?>>> it = this.f5276a.iterator();
                while (it.hasNext()) {
                    ExecuteResult<?> executeResult = it.next().get();
                    if (executeResult != null) {
                        executeResult.cancel();
                    }
                }
                this.f5276a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.app.Activity r6, com.huawei.hmf.tasks.ExecuteResult r7) {
        /*
            java.lang.String r0 = "LifecycleCallbackFrg"
            java.lang.String r1 = "com.huawei.hmf.tasks.lifecycle_fragment_tag"
            java.util.WeakHashMap<android.app.Activity, java.lang.ref.WeakReference<com.huawei.hmf.tasks.a.g>> r2 = com.huawei.hmf.tasks.a.g.b
            java.lang.Object r2 = r2.get(r6)
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            if (r2 == 0) goto L1c
            java.lang.Object r3 = r2.get()
            if (r3 == 0) goto L1c
            java.lang.Object r6 = r2.get()
            com.huawei.hmf.tasks.a.g r6 = (com.huawei.hmf.tasks.a.g) r6
            goto L82
        L1c:
            android.app.FragmentManager r2 = r6.getFragmentManager()
            r3 = 0
            android.app.Fragment r4 = r2.findFragmentByTag(r1)     // Catch: java.lang.ClassCastException -> L68
            com.huawei.hmf.tasks.a.g r4 = (com.huawei.hmf.tasks.a.g) r4     // Catch: java.lang.ClassCastException -> L68
            if (r4 != 0) goto L5b
            com.huawei.hmf.tasks.a.g r5 = new com.huawei.hmf.tasks.a.g     // Catch: java.lang.Exception -> L3e
            r5.<init>()     // Catch: java.lang.Exception -> L3e
            android.app.FragmentTransaction r2 = r2.beginTransaction()     // Catch: java.lang.Exception -> L3b
            android.app.FragmentTransaction r1 = r2.add(r5, r1)     // Catch: java.lang.Exception -> L3b
            r1.commitAllowingStateLoss()     // Catch: java.lang.Exception -> L3b
            r3 = r5
            goto L5c
        L3b:
            r1 = move-exception
            r3 = r5
            goto L3f
        L3e:
            r1 = move-exception
        L3f:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.ClassCastException -> L58
            r2.<init>()     // Catch: java.lang.ClassCastException -> L58
            java.lang.String r5 = "create fragment failed."
            r2.append(r5)     // Catch: java.lang.ClassCastException -> L58
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.ClassCastException -> L58
            r2.append(r1)     // Catch: java.lang.ClassCastException -> L58
            java.lang.String r1 = r2.toString()     // Catch: java.lang.ClassCastException -> L58
            android.util.Log.e(r0, r1)     // Catch: java.lang.ClassCastException -> L58
            goto L5c
        L58:
            r6 = move-exception
            r3 = r4
            goto L69
        L5b:
            r3 = r4
        L5c:
            java.util.WeakHashMap<android.app.Activity, java.lang.ref.WeakReference<com.huawei.hmf.tasks.a.g>> r1 = com.huawei.hmf.tasks.a.g.b     // Catch: java.lang.ClassCastException -> L68
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference     // Catch: java.lang.ClassCastException -> L68
            r2.<init>(r3)     // Catch: java.lang.ClassCastException -> L68
            r1.put(r6, r2)     // Catch: java.lang.ClassCastException -> L68
        L66:
            r6 = r3
            goto L82
        L68:
            r6 = move-exception
        L69:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "found LifecycleCallbackFragment but the type do not match. "
            r1.append(r2)
            java.lang.String r6 = r6.getMessage()
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            android.util.Log.e(r0, r6)
            goto L66
        L82:
            if (r6 == 0) goto L87
            r6.a(r7)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hmf.tasks.a.g.a(android.app.Activity, com.huawei.hmf.tasks.ExecuteResult):void");
    }
}
