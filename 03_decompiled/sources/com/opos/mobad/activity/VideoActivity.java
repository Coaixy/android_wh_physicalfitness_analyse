package com.opos.mobad.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.RemoteException;
import com.opos.mobad.model.utils.AdHelper;
import com.opos.mobad.o.b;
import com.opos.mobad.video.player.BaseShowActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class VideoActivity extends BaseShowActivity {
    public static final String EXTRA_KEY_ACTION_TYPE = "actionType";
    public static final String EXTRA_KEY_AD_HELP_DATA = "adHelpData";
    public static final String EXTRA_KEY_BID_PRICE = "bidPrice";
    public static final String EXTRA_KEY_SCREEN_MODE = "screenMode";
    public static final String EXTRA_KEY_SHOW_CALLBACK = "adShowCallback";
    public static final String EXTRA_KEY_WEB_CALLBACK = "webShowCallback";
    private static final String TAG = "VideoActivity";

    /* renamed from: com.opos.mobad.activity.VideoActivity$1, reason: invalid class name */
    public class AnonymousClass1 extends b.a {
        public AnonymousClass1() {
        }

        @Override // com.opos.mobad.o.b
        public void a() throws RemoteException {
            VideoActivity.this.doFinish();
        }
    }

    private native void doFinishWithCode(com.opos.mobad.o.a aVar, int i);

    private native com.opos.mobad.o.a getAdShowCallback(Intent intent);

    @SuppressLint({"Do not delete"})
    public static native Intent getIntent(AdHelper.AdHelperData adHelperData, boolean z, int i, com.opos.mobad.o.a aVar, com.opos.mobad.t.a aVar2, int i2);

    @SuppressLint({"Do not delete"})
    public static native Intent getInterstitialIntent(Activity activity, AdHelper.AdHelperData adHelperData, int i, int i2, com.opos.mobad.o.a aVar);

    private native com.opos.mobad.t.a getWebShowCallback(Intent intent);

    @Override // com.opos.mobad.video.player.BaseShowActivity
    public native com.opos.mobad.cmn.func.a createInteractor();

    @Override // com.opos.mobad.video.player.BaseShowActivity
    public native void handleAction(Intent intent);
}
