package com.umeng.socialize.media;

import android.os.Parcel;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class BaseMediaObject implements UMediaObject {

    /* renamed from: a, reason: collision with root package name */
    protected String f11519a;
    protected String b;
    protected Map<String, Object> c;
    protected String d;
    protected UMImage e;
    public String mText;

    public BaseMediaObject() {
        this.mText = null;
        this.f11519a = "";
        this.b = "";
        this.c = new HashMap();
        this.d = "";
    }

    public String getDescription() {
        return this.d;
    }

    public UMImage getThumbImage() {
        return this.e;
    }

    public String getTitle() {
        return this.b;
    }

    public Map<String, Object> getmExtra() {
        return this.c;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    public boolean isUrlMedia() {
        return !TextUtils.isEmpty(this.f11519a);
    }

    public void setDescription(String str) {
        this.d = str;
    }

    public void setThumb(UMImage uMImage) {
        this.e = uMImage;
    }

    public void setTitle(String str) {
        this.b = str;
    }

    public void setmExtra(String str, Object obj) {
        this.c.put(str, obj);
    }

    public String toString() {
        return "BaseMediaObject [media_url=" + this.f11519a + ", qzone_title=" + this.b + ", qzone_thumb=]";
    }

    @Override // com.umeng.socialize.media.UMediaObject
    public String toUrl() {
        return this.f11519a;
    }

    public BaseMediaObject(String str) {
        this.mText = null;
        this.f11519a = "";
        this.b = "";
        this.c = new HashMap();
        this.d = "";
        this.f11519a = str;
    }

    public BaseMediaObject(Parcel parcel) {
        this.mText = null;
        this.f11519a = "";
        this.b = "";
        this.c = new HashMap();
        this.d = "";
        if (parcel != null) {
            this.f11519a = parcel.readString();
            this.b = parcel.readString();
        }
    }
}
