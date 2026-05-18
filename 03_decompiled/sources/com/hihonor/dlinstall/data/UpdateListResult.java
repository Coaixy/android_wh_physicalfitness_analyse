package com.hihonor.dlinstall.data;

import com.hihonor.dlinstall.clone.AppInfo;
import java.io.Serializable;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class UpdateListResult implements Serializable {
    private static final long serialVersionUID = 1;
    public int totalCount;
    public List<AppInfo> updateList;

    public String toString() {
        return "UpdateListResult{totalCount=" + this.totalCount + ", updateList=" + this.updateList + '}';
    }
}
