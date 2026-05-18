package com.huawei.openalliance.ad.beans.metadata;

import com.huawei.openalliance.ad.annotations.DataKeep;
import java.io.Serializable;

@DataKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ContentExt implements Serializable {
    private static final long serialVersionUID = 5565833272963480072L;
    private String key;
    private String value;

    public ContentExt() {
    }

    public String Code() {
        return this.key;
    }

    public String V() {
        return this.value;
    }

    public ContentExt(String str, String str2) {
        this.key = str;
        this.value = str2;
    }

    public void Code(String str) {
        this.key = str;
    }

    public void V(String str) {
        this.value = str;
    }
}
