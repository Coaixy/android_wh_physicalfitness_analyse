package com.byazt.mg;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.amap.api.services.core.AMapException;
import com.byazt.gxl.sl;
import com.byazt.hx.ix;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 847, 848})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class JumpUnknownSourceActivity extends Activity {
    public JSONObject eb;
    public Intent ix;
    public int k;

    @Nullable
    public Intent l;
    public sl st;

    @com.byazt.od.st(st = {0, 1, 847, AMapException.CODE_AMAP_CLIENT_USERID_ILLEGAL})
    /* renamed from: com.byazt.mg.JumpUnknownSourceActivity$1, reason: invalid class name */
    public class AnonymousClass1 implements DialogInterface.OnCancelListener {
        public AnonymousClass1() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (JumpUnknownSourceActivity.this.l != null) {
                JumpUnknownSourceActivity jumpUnknownSourceActivity = JumpUnknownSourceActivity.this;
                ix.st((Context) jumpUnknownSourceActivity, jumpUnknownSourceActivity.l, true);
            }
            ix.ix(JumpUnknownSourceActivity.this.k, JumpUnknownSourceActivity.this.eb);
            JumpUnknownSourceActivity.this.finish();
        }
    }

    @com.byazt.od.st(st = {0, 1, 847, AMapException.CODE_AMAP_CLIENT_UPLOAD_TOO_FREQUENT})
    /* renamed from: com.byazt.mg.JumpUnknownSourceActivity$2, reason: invalid class name */
    public class AnonymousClass2 implements DialogInterface.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (JumpUnknownSourceActivity.this.l != null) {
                JumpUnknownSourceActivity jumpUnknownSourceActivity = JumpUnknownSourceActivity.this;
                ix.st((Context) jumpUnknownSourceActivity, jumpUnknownSourceActivity.l, true);
            }
            ix.ix(JumpUnknownSourceActivity.this.k, JumpUnknownSourceActivity.this.eb);
            JumpUnknownSourceActivity.this.finish();
        }
    }

    @com.byazt.od.st(st = {0, 1, 847, AMapException.CODE_AMAP_CLIENT_UPLOADAUTO_STARTED_ERROR})
    /* renamed from: com.byazt.mg.JumpUnknownSourceActivity$3, reason: invalid class name */
    public class AnonymousClass3 implements DialogInterface.OnClickListener {
        public AnonymousClass3() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            JumpUnknownSourceActivity jumpUnknownSourceActivity = JumpUnknownSourceActivity.this;
            if (ix.st(jumpUnknownSourceActivity, jumpUnknownSourceActivity.l, JumpUnknownSourceActivity.this.k, JumpUnknownSourceActivity.this.eb)) {
                ix.l(JumpUnknownSourceActivity.this.k, JumpUnknownSourceActivity.this.eb);
            } else {
                JumpUnknownSourceActivity jumpUnknownSourceActivity2 = JumpUnknownSourceActivity.this;
                ix.st((Context) jumpUnknownSourceActivity2, jumpUnknownSourceActivity2.l, true);
            }
            ix.st(JumpUnknownSourceActivity.this.k, JumpUnknownSourceActivity.this.eb);
            JumpUnknownSourceActivity.this.finish();
        }
    }

    private native void ix();

    private native void st();

    @Override // android.app.Activity
    public native void onCreate(@Nullable Bundle bundle);

    @Override // android.app.Activity
    public native void onNewIntent(Intent intent);

    @Override // android.app.Activity
    public native void onResume();
}
