package defpackage;

/* loaded from: classes2.dex */
public final class TqOssQTz {
    public final tBANy ezDzCv6;
    public final boolean f6rOkeW;
    public final byte[] l844Z;
    public final int ul9uLJUM;
    public final String whjgU;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        if (r5.equals("cens") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        if (r5.equals("cenc") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        if (r5.equals("cbcs") != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
    
        if (r5.equals("cbc1") != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TqOssQTz(boolean Ads_z, String str, int i, byte[] bArr, int i2, int i3, byte[] bArr2) {
        int i4 = 1;
        PoseTrack_ATPsxy9L.IexGxNR((bArr2 == null) ^ (i == 0));
        this.f6rOkeW = Ads_z;
        this.whjgU = str;
        this.ul9uLJUM = i;
        this.l844Z = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    break;
                case 3046671:
                    break;
                case 3049879:
                    break;
                case 3049895:
                    break;
                default:
                    StringBuilder sb = new StringBuilder(str.length() + 68);
                    sb.append("Unsupported protection scheme type '");
                    sb.append(str);
                    sb.append("'. Assuming AES-CTR crypto mode.");
                    EffectDef_ZbzY8.EdgpIq(sb.toString());
                    break;
            }
        }
        this.ezDzCv6 = new tBANy(i4, i2, i3, bArr);
    }
}
