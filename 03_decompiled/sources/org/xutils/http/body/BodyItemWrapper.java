package org.xutils.http.body;

import android.text.TextUtils;
import com.obs.services.internal.utils.Mimetypes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class BodyItemWrapper {
    private final String contentType;
    private final String fileName;
    private final Object value;

    public BodyItemWrapper(Object obj, String str) {
        this(obj, str, null);
    }

    public String getContentType() {
        return this.contentType;
    }

    public String getFileName() {
        return this.fileName;
    }

    public Object getValue() {
        return this.value;
    }

    public BodyItemWrapper(Object obj, String str, String str2) {
        this.value = obj;
        if (TextUtils.isEmpty(str)) {
            this.contentType = Mimetypes.MIMETYPE_OCTET_STREAM;
        } else {
            this.contentType = str;
        }
        this.fileName = str2;
    }
}
