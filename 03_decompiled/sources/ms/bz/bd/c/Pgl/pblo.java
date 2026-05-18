package ms.bz.bd.c.Pgl;

import com.byazt.hd.ax;
import java.io.Closeable;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class pblo {
    public static void st(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                ax.st(e);
            }
        }
    }
}
