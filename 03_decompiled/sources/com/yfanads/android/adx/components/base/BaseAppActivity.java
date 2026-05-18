package com.yfanads.android.adx.components.base;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.yfanads.ads.R;
import com.yfanads.android.utils.YFLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class BaseAppActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    public RelativeLayout f12450a;

    public static void a(Context context) {
        try {
            Toast.makeText(context, context.getString(R.string.yf_download_toast), 0).show();
        } catch (Exception e) {
            YFLog.error(" downLoadToast error" + e.getMessage());
        }
    }

    public abstract void a();

    public abstract void b();

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.yfanads.android.adx.utils.d.b(this);
        com.yfanads.android.adx.utils.d.a(this);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.f12450a = relativeLayout;
        setContentView(relativeLayout);
        a();
        b();
    }
}
