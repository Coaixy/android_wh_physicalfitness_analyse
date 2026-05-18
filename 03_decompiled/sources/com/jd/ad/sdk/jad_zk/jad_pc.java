package com.jd.ad.sdk.jad_zk;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.collection.ArrayMap;
import androidx.fragment.app.FragmentActivity;
import com.jd.ad.sdk.jad_gr.jad_dq;
import com.jd.ad.sdk.logger.Logger;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_pc implements Handler.Callback {
    public static final jad_bo jad_jt = new jad_an();
    public volatile com.jd.ad.sdk.jad_gr.jad_jw jad_an;

    @VisibleForTesting
    public final Map<FragmentManager, jad_ob> jad_bo = new HashMap();

    @VisibleForTesting
    public final Map<androidx.fragment.app.FragmentManager, jad_uh> jad_cp = new HashMap();
    public final Handler jad_dq;
    public final jad_bo jad_er;
    public final jad_kx jad_fs;

    public class jad_an implements jad_bo {
        @NonNull
        public com.jd.ad.sdk.jad_gr.jad_jw jad_an(@NonNull com.jd.ad.sdk.jad_gr.jad_cp jad_cpVar, @NonNull jad_ly jad_lyVar, @NonNull jad_qd jad_qdVar, @NonNull Context context) {
            return new com.jd.ad.sdk.jad_gr.jad_jw(jad_cpVar, jad_lyVar, jad_qdVar, new jad_re(), jad_cpVar.jad_bo(), context);
        }
    }

    public interface jad_bo {
    }

    public jad_pc(@Nullable jad_bo jad_boVar, com.jd.ad.sdk.jad_gr.jad_fs jad_fsVar) {
        new ArrayMap();
        new ArrayMap();
        new Bundle();
        this.jad_er = jad_boVar == null ? jad_jt : jad_boVar;
        this.jad_dq = new Handler(Looper.getMainLooper(), this);
        this.jad_fs = jad_an(jad_fsVar);
    }

    @Nullable
    public static Activity jad_an(@NonNull Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return jad_an(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        ComponentCallbacks remove;
        FragmentManager fragmentManager;
        FragmentManager fragmentManager2;
        boolean z = true;
        boolean z2 = false;
        boolean z3 = message.arg1 == 1;
        int i = message.what;
        if (i == 1) {
            FragmentManager fragmentManager3 = (FragmentManager) message.obj;
            jad_ob jad_obVar = this.jad_bo.get(fragmentManager3);
            jad_ob jad_obVar2 = (jad_ob) fragmentManager3.findFragmentByTag("com.jd.ad.sdk.glide.manager");
            if (jad_obVar2 != jad_obVar) {
                if (jad_obVar2 != null && jad_obVar2.jad_dq != null) {
                    throw new IllegalStateException("We've added two fragments with requests! Old: " + jad_obVar2 + " New: " + jad_obVar);
                }
                if (z3 || fragmentManager3.isDestroyed()) {
                    if (Log.isLoggable("RMRetriever", 5)) {
                        if (fragmentManager3.isDestroyed()) {
                            Logger.w("RMRetriever", "Parent was destroyed before our Fragment could be added");
                        } else {
                            Logger.w("RMRetriever", "Tried adding Fragment twice and failed twice, giving up!");
                        }
                    }
                    jad_obVar.jad_an.jad_an();
                } else {
                    FragmentTransaction add = fragmentManager3.beginTransaction().add(jad_obVar, "com.jd.ad.sdk.glide.manager");
                    if (jad_obVar2 != null) {
                        add.remove(jad_obVar2);
                    }
                    add.commitAllowingStateLoss();
                    this.jad_dq.obtainMessage(1, 1, 0, fragmentManager3).sendToTarget();
                    if (Log.isLoggable("RMRetriever", 3)) {
                        Logger.d("RMRetriever", "We failed to add our Fragment the first time around, trying again...");
                    }
                    fragmentManager2 = null;
                    remove = null;
                    z2 = true;
                    z = false;
                }
            }
            remove = this.jad_bo.remove(fragmentManager3);
            fragmentManager = fragmentManager3;
            z2 = true;
            fragmentManager2 = fragmentManager;
        } else if (i != 2) {
            z = false;
            fragmentManager2 = null;
            remove = null;
        } else {
            androidx.fragment.app.FragmentManager fragmentManager4 = (androidx.fragment.app.FragmentManager) message.obj;
            jad_uh jad_uhVar = this.jad_cp.get(fragmentManager4);
            jad_uh jad_uhVar2 = (jad_uh) fragmentManager4.findFragmentByTag("com.jd.ad.sdk.glide.manager");
            if (jad_uhVar2 != jad_uhVar) {
                if (jad_uhVar2 != null && jad_uhVar2.jad_er != null) {
                    throw new IllegalStateException("We've added two fragments with requests! Old: " + jad_uhVar2 + " New: " + jad_uhVar);
                }
                if (z3 || fragmentManager4.isDestroyed()) {
                    if (fragmentManager4.isDestroyed()) {
                        if (Log.isLoggable("RMRetriever", 5)) {
                            Logger.w("RMRetriever", "Parent was destroyed before our Fragment could be added, all requests for the destroyed parent are cancelled");
                        }
                    } else if (Log.isLoggable("RMRetriever", 6)) {
                        Logger.e("RMRetriever", "ERROR: Tried adding Fragment twice and failed twice, giving up and cancelling all associated requests! This probably means you're starting loads in a unit test with an Activity that you haven't created and never create. If you're using Robolectric, create the Activity as part of your test setup");
                    }
                    jad_uhVar.jad_an.jad_an();
                } else {
                    androidx.fragment.app.FragmentTransaction add2 = fragmentManager4.beginTransaction().add(jad_uhVar, "com.jd.ad.sdk.glide.manager");
                    if (jad_uhVar2 != null) {
                        add2.remove(jad_uhVar2);
                    }
                    add2.commitNowAllowingStateLoss();
                    this.jad_dq.obtainMessage(2, 1, 0, fragmentManager4).sendToTarget();
                    if (Log.isLoggable("RMRetriever", 3)) {
                        Logger.d("RMRetriever", "We failed to add our Fragment the first time around, trying again...");
                    }
                    fragmentManager2 = null;
                    remove = null;
                    z2 = true;
                    z = false;
                }
            }
            remove = this.jad_cp.remove(fragmentManager4);
            fragmentManager = fragmentManager4;
            z2 = true;
            fragmentManager2 = fragmentManager;
        }
        if (Log.isLoggable("RMRetriever", 5) && z && remove == null) {
            Logger.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + fragmentManager2);
        }
        return z2;
    }

    @NonNull
    public com.jd.ad.sdk.jad_gr.jad_jw jad_bo(@NonNull Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (com.jd.ad.sdk.jad_ir.jad_ly.jad_dq() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return jad_an((FragmentActivity) context);
            }
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (com.jd.ad.sdk.jad_ir.jad_ly.jad_cp()) {
                    return jad_bo(activity.getApplicationContext());
                }
                if (activity instanceof FragmentActivity) {
                    return jad_an((FragmentActivity) activity);
                }
                jad_an(activity);
                this.jad_fs.jad_an(activity);
                FragmentManager fragmentManager = activity.getFragmentManager();
                Activity jad_an2 = jad_an((Context) activity);
                boolean z = jad_an2 == null || !jad_an2.isFinishing();
                jad_ob jad_an3 = jad_an(fragmentManager, (Fragment) null);
                com.jd.ad.sdk.jad_gr.jad_jw jad_jwVar = jad_an3.jad_dq;
                if (jad_jwVar != null) {
                    return jad_jwVar;
                }
                com.jd.ad.sdk.jad_gr.jad_jw jad_an4 = ((jad_an) this.jad_er).jad_an(com.jd.ad.sdk.jad_gr.jad_cp.jad_an(activity), jad_an3.jad_an, jad_an3.jad_bo, activity);
                if (z) {
                    jad_an4.jad_cp();
                }
                jad_an3.jad_dq = jad_an4;
                return jad_an4;
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return jad_bo(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.jad_an == null) {
            synchronized (this) {
                try {
                    if (this.jad_an == null) {
                        this.jad_an = ((jad_an) this.jad_er).jad_an(com.jd.ad.sdk.jad_gr.jad_cp.jad_an(context.getApplicationContext()), new com.jd.ad.sdk.jad_zk.jad_bo(), new jad_hu(), context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return this.jad_an;
    }

    @TargetApi(17)
    public static void jad_an(@NonNull Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    public static jad_kx jad_an(com.jd.ad.sdk.jad_gr.jad_fs jad_fsVar) {
        return (com.jd.ad.sdk.jad_te.jad_na.jad_hu && com.jd.ad.sdk.jad_te.jad_na.jad_jt) ? jad_fsVar.jad_an.containsKey(jad_dq.jad_er.class) ? new jad_iv() : new jad_jw() : new jad_jt();
    }

    @NonNull
    public com.jd.ad.sdk.jad_gr.jad_jw jad_an(@NonNull FragmentActivity fragmentActivity) {
        if (com.jd.ad.sdk.jad_ir.jad_ly.jad_cp()) {
            return jad_bo(fragmentActivity.getApplicationContext());
        }
        jad_an((Activity) fragmentActivity);
        this.jad_fs.jad_an(fragmentActivity);
        androidx.fragment.app.FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Activity jad_an2 = jad_an((Context) fragmentActivity);
        boolean z = jad_an2 == null || !jad_an2.isFinishing();
        jad_uh jad_an3 = jad_an(supportFragmentManager, (androidx.fragment.app.Fragment) null);
        com.jd.ad.sdk.jad_gr.jad_jw jad_jwVar = jad_an3.jad_er;
        if (jad_jwVar == null) {
            jad_jwVar = ((jad_an) this.jad_er).jad_an(com.jd.ad.sdk.jad_gr.jad_cp.jad_an(fragmentActivity), jad_an3.jad_an, jad_an3.jad_bo, fragmentActivity);
            if (z) {
                jad_jwVar.jad_cp();
            }
            jad_an3.jad_er = jad_jwVar;
        }
        return jad_jwVar;
    }

    @NonNull
    public final jad_ob jad_an(@NonNull FragmentManager fragmentManager, @Nullable Fragment fragment) {
        jad_ob jad_obVar = this.jad_bo.get(fragmentManager);
        if (jad_obVar != null) {
            return jad_obVar;
        }
        jad_ob jad_obVar2 = (jad_ob) fragmentManager.findFragmentByTag("com.jd.ad.sdk.glide.manager");
        if (jad_obVar2 == null) {
            jad_obVar2 = new jad_ob(new com.jd.ad.sdk.jad_zk.jad_an());
            jad_obVar2.jad_fs = fragment;
            if (fragment != null && fragment.getActivity() != null) {
                jad_obVar2.jad_an(fragment.getActivity());
            }
            this.jad_bo.put(fragmentManager, jad_obVar2);
            fragmentManager.beginTransaction().add(jad_obVar2, "com.jd.ad.sdk.glide.manager").commitAllowingStateLoss();
            this.jad_dq.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return jad_obVar2;
    }

    @NonNull
    public final jad_uh jad_an(@NonNull androidx.fragment.app.FragmentManager fragmentManager, @Nullable androidx.fragment.app.Fragment fragment) {
        jad_uh jad_uhVar = this.jad_cp.get(fragmentManager);
        if (jad_uhVar != null) {
            return jad_uhVar;
        }
        jad_uh jad_uhVar2 = (jad_uh) fragmentManager.findFragmentByTag("com.jd.ad.sdk.glide.manager");
        if (jad_uhVar2 == null) {
            jad_uhVar2 = new jad_uh(new com.jd.ad.sdk.jad_zk.jad_an());
            jad_uhVar2.jad_fs = fragment;
            if (fragment != null && fragment.getContext() != null) {
                androidx.fragment.app.Fragment fragment2 = fragment;
                while (fragment2.getParentFragment() != null) {
                    fragment2 = fragment2.getParentFragment();
                }
                androidx.fragment.app.FragmentManager fragmentManager2 = fragment2.getFragmentManager();
                if (fragmentManager2 != null) {
                    jad_uhVar2.jad_an(fragment.getContext(), fragmentManager2);
                }
            }
            this.jad_cp.put(fragmentManager, jad_uhVar2);
            fragmentManager.beginTransaction().add(jad_uhVar2, "com.jd.ad.sdk.glide.manager").commitAllowingStateLoss();
            this.jad_dq.obtainMessage(2, fragmentManager).sendToTarget();
        }
        return jad_uhVar2;
    }
}
