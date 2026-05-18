package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class CanonicalGrantee implements GranteeInterface {
    private String displayName;
    private String grantId;

    public CanonicalGrantee() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CanonicalGrantee canonicalGrantee = (CanonicalGrantee) obj;
        String str = this.grantId;
        return str == null ? canonicalGrantee.grantId == null : str.equals(canonicalGrantee.grantId);
    }

    public String getDisplayName() {
        return this.displayName;
    }

    @Override // com.obs.services.model.GranteeInterface
    public String getIdentifier() {
        return this.grantId;
    }

    public int hashCode() {
        String str = this.grantId;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    @Override // com.obs.services.model.GranteeInterface
    public void setIdentifier(String str) {
        this.grantId = str;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("CanonicalGrantee [id=");
        sb.append(this.grantId);
        if (this.displayName != null) {
            str = ", displayName=" + this.displayName;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append("]");
        return sb.toString();
    }

    public CanonicalGrantee(String str) {
        this.grantId = str;
    }
}
