package com.miui.zeus.mimo.sdk.base;

import android.app.Activity;
import android.app.Application;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.miui.zeus.mimo.sdk.ADParams;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.k4;
import com.miui.zeus.mimo.sdk.k5;
import com.miui.zeus.mimo.sdk.m3;
import com.miui.zeus.mimo.sdk.t4;
import com.miui.zeus.mimo.sdk.v6;
import com.miui.zeus.mimo.sdk.x8;
import com.tencent.smtt.sdk.TbsListener;
import ijiami_1011.NCall;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class BaseAdImpl implements Application.ActivityLifecycleCallbacks {
    public static final String k = null;

    /* renamed from: a, reason: collision with root package name */
    public MimoAdInfo f6645a;
    public String b;
    public boolean c;
    public m3 d;
    public final t4 e = new t4();
    public ADParams f;
    public long g;
    public String h;
    public Bitmap i;
    public k5 j;

    public class a implements k4 {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f6646a;

        public a(long j) {
            this.f6646a = j;
        }

        public void a(v6 v6Var) {
            NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_VIDEO_WINDOW_SIZE), this, v6Var});
        }

        public void a(List<MimoAdInfo> list) {
            NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_AUDIO_WINDOW_SIZE), this, list});
        }
    }

    public class b extends x8 {
        public b() {
        }

        @Override // com.miui.zeus.mimo.sdk.x8
        public void a() {
            NCall.IV(new Object[]{526, this});
        }
    }

    public class c extends x8 {
        public final /* synthetic */ v6 c;

        public c(v6 v6Var) {
            this.c = v6Var;
        }

        @Override // com.miui.zeus.mimo.sdk.x8
        public void a() {
            NCall.IV(new Object[]{525, this});
        }
    }

    static {
        NCall.IV(new Object[]{500});
    }

    public BaseAdImpl() {
        this.j = null;
        this.j = new k5();
    }

    public void a() {
        NCall.IV(new Object[]{501, this});
    }

    public abstract void a(MimoAdInfo mimoAdInfo);

    public int b(MimoAdInfo mimoAdInfo) {
        return NCall.II(new Object[]{Integer.valueOf(TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_OPENINQB), this, mimoAdInfo});
    }

    public abstract void b(v6 v6Var);

    public boolean c() {
        return NCall.IZ(new Object[]{510, this});
    }

    public boolean d() {
        return NCall.IZ(new Object[]{511, this});
    }

    public void e() {
        NCall.IV(new Object[]{512, this});
    }

    public abstract void f();

    public void g() {
        NCall.IV(new Object[]{513, this});
    }

    public void h() {
        NCall.IV(new Object[]{514, this});
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_EXACT), this, activity, bundle});
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
        NCall.IV(new Object[]{516, this, activity});
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_FILE_SIZE), this, activity});
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS), this, activity});
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX), this, activity, bundle});
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX), this, activity});
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_INFOS), this, activity});
    }

    public void a(long j) {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_ISNOTX5CORE), this, Long.valueOf(j)});
    }

    public void b() {
        NCall.IV(new Object[]{509, this});
    }

    public void a(Activity activity) {
        NCall.IV(new Object[]{503, this, activity});
    }

    public void a(ADParams aDParams, int i) {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED), this, aDParams, Integer.valueOf(i)});
    }

    public final void a(v6 v6Var) {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS), this, v6Var});
    }

    public void a(Map<String, Object> map) {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_APKFILE), this, map});
    }

    public void a(boolean z) {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_NOTSUPPORT), this, Boolean.valueOf(z)});
    }
}
