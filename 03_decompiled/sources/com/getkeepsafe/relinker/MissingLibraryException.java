package com.getkeepsafe.relinker;

import com.alibaba.idst.nui.FileUtil;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class MissingLibraryException extends RuntimeException {
    public MissingLibraryException(final String library, final String[] wantedABIs, final String[] supportedABIs) {
        super("Could not find '" + library + "'. Looked for: " + Arrays.toString(wantedABIs) + ", but only found: " + Arrays.toString(supportedABIs) + FileUtil.FILE_EXTENSION_SEPARATOR);
    }
}
