package ms.bz.bd.c.Pgl;

import android.content.Context;
import androidx.core.view.InputDeviceCompat;
import com.google.common.base.Ascii;
import java.io.File;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class y0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static boolean ix(Context context, String str, String str2) {
        try {
            String[] list = context.getAssets().list(str);
            if (list.length <= 0) {
                throw null;
            }
            new File(str2).mkdirs();
            for (String str3 : list) {
                ix(context, str + ((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "33cbef", new byte[]{109})) + str3, str2 + ((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "025736", new byte[]{110})) + str3);
            }
            return true;
        } catch (Exception unused) {
            com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d4d5d7", new byte[]{118, 55, 17});
            return false;
        }
    }

    public static void st() {
        pblz.st(65537, new r0());
        pblz.st(65538, new s0());
        pblz.st(65539, new t0());
        pblz.st(InputDeviceCompat.SOURCE_TRACKBALL, new u0());
        pblz.st(65541, new v0());
        pblz.st(com.igexin.push.b.c.c, new w0());
        pblz.st(65543, new x0());
        w1 w1Var = new w1();
        pblz.st(196609, w1Var);
        pblz.st(196610, w1Var);
        pblz.st(196611, w1Var);
        pblx t1Var = pbli.st() ? new t1() : new pblj();
        pblx.st(t1Var);
        pblz.st(IjkMediaPlayer.OnNativeInvokeListener.CTRL_WILL_TCP_OPEN, t1Var);
        pblz.st(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN, t1Var);
        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "e925f1", new byte[]{113, 45, 68, 79, 77, 10, 105, Ascii.US, 78, 100, 122, 58, 70, 68, 75, 102, 101, Ascii.DC4, 98, 118, 103, 123, 72, 82, Ascii.EM});
    }
}
