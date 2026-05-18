package com.kwad.components.core.innerEc.live.base;

import java.io.Serializable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class QLiveMessage implements Serializable {
    public static final int AUTO_HISTORY_MESSAGE = 1;
    public static final int MANUAL_HISTORY_MESSAGE = 2;
    public static final int NOT_YET_DETERMINED = 0;
    private static final long serialVersionUID = -5104152816886417231L;
    public String content;
    public boolean enableKwaiEmoji;
    public String id;
    public UserInfo user;
    public int wealthGrade;
}
