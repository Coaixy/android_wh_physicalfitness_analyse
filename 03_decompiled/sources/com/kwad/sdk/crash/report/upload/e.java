package com.kwad.sdk.crash.report.upload;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    public static e beW = new e(-11, "Please init.");
    public static e beX = new e(-12, "error when zip_file");
    public static e beY = new e(-13, "There is no valid network.");
    public static e beZ = new e(-14, "Token is invalid.");
    public static e bfa = new e(-15, "upload task execute frequence exceed.");
    public static e bfb = new e(-16, "process request fail.");
    public static e bfc = new e(-17, "sever response error http code");
    public static e bfd = new e(-18, "sever response error result code");
    public static e bfe = new e(-19, "server bad response.");
    private final int bff;
    private final String bfg;

    private e(int i, String str) {
        this.bff = i;
        this.bfg = str;
    }

    public final String CY() {
        return this.bfg;
    }
}
