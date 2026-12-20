package defpackage;

import java.Ads_io.File;
import java.Ads_io.IOException;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes2.dex */
public final class GabkmoP {
    public static final fa1 whjgU = new fa1("VerifySliceTaskHandler");
    public final l9r0jK f6rOkeW;

    public GabkmoP(l9r0jK l9r0jk) {
        this.f6rOkeW = l9r0jk;
    }

    public final void f6rOkeW(gvVgwhCa gvvgwhca) {
        String str = (String) gvvgwhca.AAWjF6fH;
        String str2 = (String) gvvgwhca.AAWjF6fH;
        String str3 = gvvgwhca.yzolvGg;
        int i = gvvgwhca.ADIKda;
        File ETXmI = this.f6rOkeW.ETXmI(gvvgwhca.QVd7WzeM, gvvgwhca.ETXmI, str2, str3);
        if (!ETXmI.exists()) {
            throw new iBvBx(H6OWkXZ5h.VqSO4Lt("Cannot find unverified files for slice ", str3, "."), i);
        }
        try {
            l9r0jK l9r0jk = this.f6rOkeW;
            String str4 = gvvgwhca.yzolvGg;
            int i2 = gvvgwhca.QVd7WzeM;
            long j = gvvgwhca.ETXmI;
            l9r0jk.getClass();
            File file = new File(new File(new File(l9r0jk.ezDzCv6(i2, j, str), "_slices"), "_metadata"), str4);
            if (!file.exists()) {
                throw new iBvBx("Cannot find metadata files for slice " + str4 + ".", i);
            }
            try {
                if (!PoseTrack_ATPsxy9L.pCMOplmOO(YnVZBvnDc.f6rOkeW(ETXmI, file)).equals(gvvgwhca.LyrUgTu)) {
                    throw new iBvBx(H6OWkXZ5h.VqSO4Lt("Verification failed for slice ", str4, "."), i);
                }
                whjgU.ul9uLJUM("Verification Ads_of slice %s Ads_of pack %s successful.", str4, str);
                File yzolvGg = this.f6rOkeW.yzolvGg(gvvgwhca.QVd7WzeM, gvvgwhca.ETXmI, (String) gvvgwhca.AAWjF6fH, gvvgwhca.yzolvGg);
                if (!yzolvGg.exists()) {
                    yzolvGg.mkdirs();
                }
                if (!ETXmI.renameTo(yzolvGg)) {
                    throw new iBvBx(H6OWkXZ5h.VqSO4Lt("Failed to move slice ", str3, " after verification."), i);
                }
            } catch (IOException e) {
                throw new iBvBx(H6OWkXZ5h.VqSO4Lt("Could not digest file during verification for slice ", str3, "."), e, i);
            } catch (NoSuchAlgorithmException e2) {
                throw new iBvBx("SHA256 algorithm not supported.", e2, i);
            }
        } catch (IOException e3) {
            throw new iBvBx(H6OWkXZ5h.VqSO4Lt("Could not reconstruct slice archive during verification for slice ", str3, "."), e3, i);
        }
    }
}
