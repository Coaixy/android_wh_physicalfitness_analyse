package ms.bz.bd.c.Pgl;

import com.alibaba.idst.nui.FileUtil;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class b1 extends RuntimeException {
    public b1(String str, String[] strArr, String[] strArr2) {
        super("Could not find '" + str + "'. Looked for: " + Arrays.toString(strArr) + ", but only found: " + Arrays.toString(strArr2) + FileUtil.FILE_EXTENSION_SEPARATOR);
    }
}
