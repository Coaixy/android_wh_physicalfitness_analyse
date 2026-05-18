package com.byazt.zc;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import java.lang.ref.WeakReference;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {

    public interface st {
        void st(long j);

        void st(String str);

        void st(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st() {
        com.byazt.iv.st k = com.byazt.hv.dm.iy().k();
        if (k == null) {
            return;
        }
        k.st((Application.ActivityLifecycleCallbacks) null);
    }

    public void st(final st stVar) {
        com.byazt.iv.st k;
        if (stVar == null || (k = com.byazt.hv.dm.iy().k()) == null) {
            return;
        }
        k.st(new Application.ActivityLifecycleCallbacks() { // from class: com.byazt.zc.lg.1
            public long k;
            public WeakReference<Object> l;

            private boolean st(@ForbidWrapParam Activity activity) {
                WeakReference<Object> weakReference;
                return (activity == null || (weakReference = this.l) == null || activity != weakReference.get()) ? false : true;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(@ForbidWrapParam Activity activity, Bundle bundle) {
                lg.this.st();
                stVar.st("create");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@ForbidWrapParam Activity activity) {
                lg.this.st();
                stVar.st("destroy");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(@ForbidWrapParam Activity activity) {
                this.l = new WeakReference<>(activity);
                this.k = System.currentTimeMillis();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@ForbidWrapParam Activity activity) {
                lg.this.st();
                stVar.st(System.currentTimeMillis() - this.k);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(@ForbidWrapParam Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(@ForbidWrapParam Activity activity) {
                lg.this.st();
                stVar.st("start");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(@ForbidWrapParam Activity activity) {
                lg.this.st();
                stVar.st(st(activity));
            }
        });
    }
}
