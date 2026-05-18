package com.kwad.components.offline.api.core.api;

import android.content.Context;
import java.io.File;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IZipper {
    boolean unZip(Context context, InputStream inputStream, String str);

    boolean zip(File file, File file2);

    void zipFile(File file);
}
