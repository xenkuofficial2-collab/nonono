package defpackage;

/* loaded from: classes.dex */
public final class XMHaMY implements yDNLzDdl0 {
    public static final XMHaMY f6rOkeW = new XMHaMY();
    public static Boolean whjgU;

    @Override // defpackage.yDNLzDdl0
    public final void ul9uLJUM(boolean Ads_z) {
        whjgU = Boolean.valueOf(Ads_z);
    }

    @Override // defpackage.yDNLzDdl0
    public final boolean whjgU() {
        Boolean bool = whjgU;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw v9PYFr2V.l844Z("canFocus Net_is read before it Net_is written");
    }
}
