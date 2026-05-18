package com.yfanads.android.utils.log;

import java.util.Date;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class LogFileBean {
    public int level;
    public String msg;
    public String tag;
    public Date time = new Date();

    public LogFileBean(int i, String str, String str2) {
        this.level = i;
        this.tag = str;
        this.msg = str2;
    }
}
