package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class GroupGrantee implements GranteeInterface {
    public static final GroupGrantee ALL_USERS = new GroupGrantee(GroupGranteeEnum.ALL_USERS);

    @Deprecated
    public static final GroupGrantee AUTHENTICATED_USERS = new GroupGrantee(GroupGranteeEnum.AUTHENTICATED_USERS);
    public static final GroupGrantee LOG_DELIVERY = new GroupGrantee(GroupGranteeEnum.LOG_DELIVERY);
    private GroupGranteeEnum groupGranteeType;

    public GroupGrantee() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.groupGranteeType == ((GroupGrantee) obj).groupGranteeType;
    }

    public GroupGranteeEnum getGroupGranteeType() {
        return this.groupGranteeType;
    }

    @Override // com.obs.services.model.GranteeInterface
    public String getIdentifier() {
        GroupGranteeEnum groupGranteeEnum = this.groupGranteeType;
        if (groupGranteeEnum == null) {
            return null;
        }
        return groupGranteeEnum.getCode();
    }

    public int hashCode() {
        GroupGranteeEnum groupGranteeEnum = this.groupGranteeType;
        return 31 + (groupGranteeEnum == null ? 0 : groupGranteeEnum.hashCode());
    }

    @Override // com.obs.services.model.GranteeInterface
    public void setIdentifier(String str) {
        this.groupGranteeType = GroupGranteeEnum.getValueFromCode(str);
    }

    public String toString() {
        return "GroupGrantee [" + this.groupGranteeType + "]";
    }

    public GroupGrantee(String str) {
        this.groupGranteeType = GroupGranteeEnum.getValueFromCode(str);
    }

    public GroupGrantee(GroupGranteeEnum groupGranteeEnum) {
        this.groupGranteeType = groupGranteeEnum;
    }
}
