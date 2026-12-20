package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class dl2fKD5OG extends odUIEEg {
    public mezNKc LyrUgTu;
    public uJBfz2bD wZgCypW;

    @Override // defpackage.odUIEEg
    public final boolean ezDzCv6(xi0 xi0Var, long j, MediaCodec_y40 y40Var) {
        byte[] bArr = xi0Var.f6rOkeW;
        mezNKc meznkc = this.LyrUgTu;
        if (meznkc == null) {
            mezNKc meznkc2 = new mezNKc(17, bArr);
            this.LyrUgTu = meznkc2;
            f32 f32Var = new f32(meznkc2.whjgU(Arrays.copyOfRange(bArr, 9, xi0Var.ezDzCv6), null));
            f32Var.ul9uLJUM("audio/ogg");
            y40Var.AAWjF6fH = new i42(f32Var);
            return true;
        }
        byte Ads_b = bArr[0];
        if ((Ads_b & Byte.MAX_VALUE) != 3) {
            if (Ads_b != -1) {
                return true;
            }
            uJBfz2bD ujbfz2bd = this.wZgCypW;
            if (ujbfz2bd != null) {
                ujbfz2bd.ADIKda = j;
                y40Var.QVd7WzeM = ujbfz2bd;
            }
            ((i42) y40Var.AAWjF6fH).getClass();
            return false;
        }
        AssetMgmt_rZXh6A5 JDp16 = PoseTrack_hIZMnwM.JDp16(xi0Var);
        mezNKc meznkc3 = new mezNKc(meznkc.f6rOkeW, meznkc.whjgU, meznkc.ezDzCv6, meznkc.ul9uLJUM, meznkc.l844Z, meznkc.HFMOOd6dn, meznkc.pCMOplmOO, meznkc.AAWjF6fH, JDp16, meznkc.ETXmI);
        this.LyrUgTu = meznkc3;
        uJBfz2bD ujbfz2bd2 = new uJBfz2bD();
        ujbfz2bd2.QVd7WzeM = meznkc3;
        ujbfz2bd2.ETXmI = JDp16;
        ujbfz2bd2.ADIKda = -1L;
        ujbfz2bd2.AAWjF6fH = -1L;
        this.wZgCypW = ujbfz2bd2;
        return true;
    }

    @Override // defpackage.odUIEEg
    public final void f6rOkeW(boolean Ads_z) {
        super.f6rOkeW(Ads_z);
        if (Ads_z) {
            this.LyrUgTu = null;
            this.wZgCypW = null;
        }
    }

    @Override // defpackage.odUIEEg
    public final long whjgU(xi0 xi0Var) {
        byte[] bArr = xi0Var.f6rOkeW;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i != 6) {
            if (i == 7) {
                i = 7;
            }
            int Nz1TwXGk = PoseTrack_Ws70Ncn.Nz1TwXGk(i, xi0Var);
            xi0Var.JDp16(0);
            return Nz1TwXGk;
        }
        xi0Var.lfEweIeJ(4);
        xi0Var.wZgCypW();
        int Nz1TwXGk2 = PoseTrack_Ws70Ncn.Nz1TwXGk(i, xi0Var);
        xi0Var.JDp16(0);
        return Nz1TwXGk2;
    }
}
