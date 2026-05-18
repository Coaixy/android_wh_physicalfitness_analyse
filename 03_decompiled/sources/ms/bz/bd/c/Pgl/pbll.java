package ms.bz.bd.c.Pgl;

import android.annotation.SuppressLint;
import android.hardware.display.DisplayManager;
import android.text.TextUtils;
import android.view.Display;

@SuppressLint({"NewApi"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class pbll implements DisplayManager.DisplayListener {
    private DisplayManager st;

    public pbll(DisplayManager displayManager) {
        this.st = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
        try {
            Display[] displays = this.st.getDisplays();
            int length = displays.length;
            if (length > 0) {
                q1 st = q1.st();
                st.getClass();
                String st2 = q1.st(displays);
                String ix = q1.ix(displays);
                st.st(length);
                if (!TextUtils.isEmpty(st2)) {
                    st.st(st2);
                }
                if (!TextUtils.isEmpty(ix)) {
                    st.ix(ix);
                }
                st.st(System.currentTimeMillis() / 1000);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
        try {
            Display[] displays = this.st.getDisplays();
            int length = displays.length;
            if (length > 0) {
                q1 st = q1.st();
                st.getClass();
                String st2 = q1.st(displays);
                String ix = q1.ix(displays);
                st.st(length);
                if (!TextUtils.isEmpty(st2)) {
                    st.st(st2);
                }
                if (!TextUtils.isEmpty(ix)) {
                    st.ix(ix);
                }
                st.ix(System.currentTimeMillis() / 1000);
            }
        } catch (Exception unused) {
        }
    }
}
