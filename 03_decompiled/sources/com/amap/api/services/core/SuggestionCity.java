package com.amap.api.services.core;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class SuggestionCity {

    /* renamed from: a, reason: collision with root package name */
    private String f3303a;
    private String b;
    private String c;
    private int d;

    public SuggestionCity() {
    }

    public String getAdCode() {
        return this.c;
    }

    public String getCityCode() {
        return this.b;
    }

    public String getCityName() {
        return this.f3303a;
    }

    public int getSuggestionNum() {
        return this.d;
    }

    public void setAdCode(String str) {
        this.c = str;
    }

    public void setCityCode(String str) {
        this.b = str;
    }

    public void setCityName(String str) {
        this.f3303a = str;
    }

    public void setSuggestionNum(int i) {
        this.d = i;
    }

    public SuggestionCity(String str, String str2, String str3, int i) {
        this.f3303a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
    }
}
