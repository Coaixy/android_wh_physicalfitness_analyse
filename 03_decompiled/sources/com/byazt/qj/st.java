package com.byazt.qj;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import com.byazt.hd.ax;

@com.byazt.od.st(st = {0, 1, 11, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends ContentObserver {
    public InterfaceC0260st ix;
    public Context st;

    /* renamed from: com.byazt.qj.st$st, reason: collision with other inner class name */
    public interface InterfaceC0260st {
        void st(int i);
    }

    public st(Context context, Handler handler, InterfaceC0260st interfaceC0260st) {
        super(handler);
        this.st = context;
        this.ix = interfaceC0260st;
    }

    public void ix() {
        this.st.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        super.onChange(z, uri);
        if (uri.equals(Settings.System.getUriFor("screen_brightness"))) {
            try {
                int i = Settings.System.getInt(this.st.getContentResolver(), "screen_brightness", 0);
                InterfaceC0260st interfaceC0260st = this.ix;
                if (interfaceC0260st != null) {
                    interfaceC0260st.st(i);
                }
            } catch (Throwable th) {
                ax.k("BrightnessObserver", "get screen brightness error: ".concat(String.valueOf(th)));
            }
        }
    }

    public void st() {
        this.st.getContentResolver().registerContentObserver(Settings.System.getUriFor("screen_brightness"), true, this);
    }
}
