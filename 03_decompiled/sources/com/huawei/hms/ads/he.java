package com.huawei.hms.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class he {
    public static final float Code = -1.0f;
    private static final String I = "android.media.VOLUME_CHANGED_ACTION";
    private static final String V = "VolumeChangeObserver";
    private static final String Z = "android.media.EXTRA_VOLUME_STREAM_TYPE";
    private b B;
    private a C;
    private boolean D = false;
    private AudioManager F;
    private Context S;

    public static class a extends BroadcastReceiver {
        private WeakReference<he> Code;

        public a(he heVar) {
            this.Code = new WeakReference<>(heVar);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            he heVar;
            b I;
            try {
                if ("android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction())) {
                    if (intent.getIntExtra(he.Z, 0) != 3) {
                    }
                    heVar = this.Code.get();
                    if (heVar != null || (I = heVar.I()) == null) {
                    }
                    I.Code();
                    return;
                }
                if (intent.getIntExtra(he.Z, 0) != 1) {
                    return;
                }
                heVar = this.Code.get();
                if (heVar != null) {
                }
            } catch (Throwable th) {
                fh.I(he.V, "onReceive error:" + th.getClass().getSimpleName());
            }
        }
    }

    public interface b {
        void Code();
    }

    public he(Context context) {
        this.S = context;
        this.F = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b I() {
        return this.B;
    }

    public float Code(boolean z) {
        AudioManager audioManager = this.F;
        if (audioManager != null) {
            return hf.Code(audioManager, z);
        }
        return 0.0f;
    }

    public void V() {
        if (this.D) {
            try {
                this.S.unregisterReceiver(this.C);
            } catch (Exception e) {
                fh.V(V, "unregisterReceiver, " + e.getClass().getSimpleName());
            }
            this.B = null;
            this.D = false;
        }
    }

    public void Code() {
        if (this.C == null) {
            this.C = new a(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            try {
                com.huawei.openalliance.ad.utils.z.Code(this.S, this.C, intentFilter);
            } catch (Exception e) {
                fh.V(V, "registerReceiver, " + e.getClass().getSimpleName());
            }
            this.D = true;
        }
    }

    public void Code(b bVar) {
        this.B = bVar;
    }
}
