package com.amap.api.services.weather;

import com.amap.api.col.p0003nsl.jo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class WeatherSearchQuery implements Cloneable {
    public static final int WEATHER_TYPE_FORECAST = 2;
    public static final int WEATHER_TYPE_LIVE = 1;

    /* renamed from: a, reason: collision with root package name */
    private String f3442a;
    private int b;

    public WeatherSearchQuery(String str, int i) {
        this.f3442a = str;
        this.b = i;
    }

    public String getCity() {
        return this.f3442a;
    }

    public int getType() {
        return this.b;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public WeatherSearchQuery m55clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            jo.a(e, "WeatherSearchQuery", "clone");
        }
        return new WeatherSearchQuery(this.f3442a, this.b);
    }

    public WeatherSearchQuery() {
        this.b = 1;
    }
}
