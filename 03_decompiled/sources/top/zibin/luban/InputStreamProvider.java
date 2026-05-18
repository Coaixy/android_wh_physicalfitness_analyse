package top.zibin.luban;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public interface InputStreamProvider {
    String getPath();

    InputStream open() throws IOException;
}
