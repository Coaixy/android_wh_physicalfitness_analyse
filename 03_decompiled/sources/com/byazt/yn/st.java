package com.byazt.yn;

import android.app.Activity;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DEMUX_TIME, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements View.OnClickListener {
    public final String ix;
    public Method k;
    public final int l;
    public final Activity st;

    public st(@NonNull Activity activity, int i, @NonNull String str) {
        this.st = activity;
        this.ix = str;
        this.l = i;
    }

    @NonNull
    private void st(@Nullable Activity activity, @NonNull String str) {
        try {
            Method method = activity.getClass().getMethod(this.ix, View.class);
            if (method != null) {
                this.k = method;
                return;
            }
        } catch (NoSuchMethodException unused) {
        }
        throw new IllegalStateException("Could not find method " + this.ix + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.l);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NonNull View view) {
        if (this.k == null) {
            st(this.st, this.ix);
        }
        try {
            this.k.invoke(this.st, view);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
        } catch (InvocationTargetException e2) {
            throw new IllegalStateException("Could not execute method for android:onClick", e2);
        }
    }
}
