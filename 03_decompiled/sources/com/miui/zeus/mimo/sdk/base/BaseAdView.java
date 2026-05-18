package com.miui.zeus.mimo.sdk.base;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.huawei.openalliance.ad.constant.ai;
import com.miui.zeus.mimo.msa.IBinderViewCallBack;
import com.miui.zeus.mimo.sdk.ad.binder.RemoteAdViewProxy;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.common.CommonEventImpl;
import com.miui.zeus.mimo.sdk.z;
import ijiami_1011.NCall;
import io.microshow.rxffmpeg.BuildConfig;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BaseAdView extends CommonEventImpl {
    private static final String TAG = null;
    private boolean isMuted;
    public Activity mActivity;
    private Runnable mBinderViewRunnable;
    public View mRootView;
    private RemoteAdViewProxy mService;

    /* renamed from: com.miui.zeus.mimo.sdk.base.BaseAdView$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f6647a;
        public final /* synthetic */ MimoAdInfo b;
        public final /* synthetic */ int c;

        /* renamed from: com.miui.zeus.mimo.sdk.base.BaseAdView$1$1, reason: invalid class name and collision with other inner class name */
        public class BinderC08311 extends IBinderViewCallBack.Stub {
            public BinderC08311() {
            }

            @Override // com.miui.zeus.mimo.msa.IBinderViewCallBack
            public void attachView(z zVar) {
                NCall.IV(new Object[]{524, this, zVar});
            }
        }

        public AnonymousClass1(Activity activity, MimoAdInfo mimoAdInfo, int i) {
            this.f6647a = activity;
            this.b = mimoAdInfo;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{Integer.valueOf(ai.x), this});
        }
    }

    public static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final WeakReference<z> f6648a;
        public final WeakReference<Activity> b;
        public final WeakReference<BaseAdView> c;
        public final MimoAdInfo d;
        public final int e;

        public a(Activity activity, z zVar, BaseAdView baseAdView, MimoAdInfo mimoAdInfo, int i) {
            this.b = new WeakReference<>(activity);
            this.f6648a = new WeakReference<>(zVar);
            this.c = new WeakReference<>(baseAdView);
            this.d = mimoAdInfo;
            this.e = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{Integer.valueOf(ai.y), this});
        }
    }

    static {
        NCall.IV(new Object[]{486});
    }

    public BaseAdView(Context context) {
        super(context);
        this.isMuted = false;
        this.mService = new RemoteAdViewProxy(this.mContext.getApplicationContext());
    }

    private void createBinderView(Activity activity, MimoAdInfo mimoAdInfo, int i) {
        NCall.IV(new Object[]{487, this, activity, mimoAdInfo, Integer.valueOf(i)});
    }

    public void createLocalView(Activity activity, MimoAdInfo mimoAdInfo, int i) {
        NCall.IV(new Object[]{488, this, activity, mimoAdInfo, Integer.valueOf(i)});
    }

    public void destroy() {
        NCall.IV(new Object[]{489, this});
    }

    public View getRootView() {
        return (View) NCall.IL(new Object[]{Integer.valueOf(BuildConfig.VERSION_CODE), this});
    }

    @Override // com.miui.zeus.mimo.sdk.common.CommonEventImpl, com.miui.zeus.mimo.sdk.r3
    public boolean isMuted() {
        return NCall.IZ(new Object[]{491, this});
    }

    public boolean onBackPressed() {
        return NCall.IZ(new Object[]{492, this});
    }

    public void onBinderViewSuccess(View view) {
        NCall.IV(new Object[]{493, this, view});
    }

    public void pause() {
        NCall.IV(new Object[]{Integer.valueOf(ai.u), this});
    }

    public void resume() {
        NCall.IV(new Object[]{495, this});
    }

    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, int i) {
        NCall.IV(new Object[]{Integer.valueOf(ai.v), this, activity, mimoAdInfo, Integer.valueOf(i)});
    }

    public void setMute(boolean z) {
        NCall.IV(new Object[]{Integer.valueOf(ai.w), this, Boolean.valueOf(z)});
    }
}
