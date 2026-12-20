package defpackage;

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class t implements A0HM74MYr {
    public long HFMOOd6dn;
    public int UgSSdblux;
    public int ezDzCv6;
    public eDfWaj f6rOkeW;
    public r l844Z;
    public long ul9uLJUM;
    public Y9v3dfF5 whjgU;

    /* JADX WARN: Removed duplicated region for block: B:56:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0264  */
    @Override // defpackage.A0HM74MYr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int HFMOOd6dn(wxsYeFdA7 wxsyefda7, Bds4du bds4du) {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        int whjgU;
        int i3;
        this.whjgU.getClass();
        String str = to0.f6rOkeW;
        int i4 = this.ezDzCv6;
        if (i4 == 0) {
            PoseTrack_ATPsxy9L.QsFrG(wxsyefda7.K9OlLG() == 0);
            int i5 = this.UgSSdblux;
            if (i5 != -1) {
                wxsyefda7.v1apS(i5);
                this.ezDzCv6 = 4;
                return 0;
            }
            if (!EffectDef_ahYTF0COw.QsFrG(wxsyefda7)) {
                throw y.f6rOkeW(null, "Unsupported or unrecognized wav file type.");
            }
            wxsyefda7.v1apS((int) (wxsyefda7.yzolvGg() - wxsyefda7.K9OlLG()));
            this.ezDzCv6 = 1;
            return 0;
        }
        long j = -1;
        if (i4 == 1) {
            xi0 xi0Var = new xi0(8);
            yykFTH f6rOkeW = yykFTH.f6rOkeW(wxsyefda7, xi0Var);
            if (f6rOkeW.f6rOkeW != 1685272116) {
                wxsyefda7.QVd7WzeM();
            } else {
                wxsyefda7.rj2oTU(8);
                xi0Var.JDp16(0);
                wxsyefda7.kYyJL6z(xi0Var.f6rOkeW, 0, 8);
                j = xi0Var.l844Z();
                wxsyefda7.v1apS(((int) f6rOkeW.whjgU) + 8);
            }
            this.ul9uLJUM = j;
            this.ezDzCv6 = 2;
            return 0;
        }
        if (i4 != 2) {
            if (i4 != 3) {
                PoseTrack_ATPsxy9L.QsFrG(this.HFMOOd6dn != -1);
                long K9OlLG = this.HFMOOd6dn - wxsyefda7.K9OlLG();
                r rVar = this.l844Z;
                rVar.getClass();
                return rVar.f6rOkeW(wxsyefda7, K9OlLG) ? -1 : 0;
            }
            wxsyefda7.QVd7WzeM();
            yykFTH CaRhJh1 = EffectDef_ahYTF0COw.CaRhJh1(1684108385, wxsyefda7, new xi0(8));
            wxsyefda7.v1apS(8);
            Pair create = Pair.create(Long.valueOf(wxsyefda7.K9OlLG()), Long.valueOf(CaRhJh1.whjgU));
            this.UgSSdblux = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j2 = this.ul9uLJUM;
            if (j2 != -1 && longValue == 4294967295L) {
                longValue = j2;
            }
            long j3 = this.UgSSdblux + longValue;
            this.HFMOOd6dn = j3;
            long qLct9R1Ik = wxsyefda7.qLct9R1Ik();
            if (qLct9R1Ik != -1 && j3 > qLct9R1Ik) {
                StringBuilder sb = new StringBuilder(String.valueOf(j3).length() + 29 + String.valueOf(qLct9R1Ik).length());
                x81uH1X.rGxYDgGQl(sb, "Data exceeds input length: ", j3, ", ");
                sb.append(qLct9R1Ik);
                EffectDef_ZbzY8.EdgpIq(sb.toString());
                this.HFMOOd6dn = qLct9R1Ik;
                j3 = qLct9R1Ik;
            }
            r rVar2 = this.l844Z;
            rVar2.getClass();
            rVar2.whjgU(this.UgSSdblux, j3);
            this.ezDzCv6 = 4;
            return 0;
        }
        xi0 xi0Var2 = new xi0(16);
        long j4 = EffectDef_ahYTF0COw.CaRhJh1(1718449184, wxsyefda7, xi0Var2).whjgU;
        PoseTrack_ATPsxy9L.QsFrG(j4 >= 16);
        wxsyefda7.kYyJL6z(xi0Var2.f6rOkeW, 0, 16);
        xi0Var2.JDp16(0);
        int HyZdy = xi0Var2.HyZdy();
        int HyZdy2 = xi0Var2.HyZdy();
        int ADIKda = xi0Var2.ADIKda();
        xi0Var2.ADIKda();
        int HyZdy3 = xi0Var2.HyZdy();
        int HyZdy4 = xi0Var2.HyZdy();
        int i6 = ((int) j4) - 16;
        if (i6 > 0) {
            bArr = new byte[i6];
            wxsyefda7.kYyJL6z(bArr, 0, i6);
            if (HyZdy == 65534) {
                if (i6 != 24) {
                    i2 = 0;
                    i = 65534;
                    bArr2 = bArr;
                    wxsyefda7.v1apS((int) (wxsyefda7.yzolvGg() - wxsyefda7.K9OlLG()));
                    u uVar = new u(i, HyZdy2, ADIKda, HyZdy3, HyZdy4, bArr2, i2);
                    if (i == 17) {
                    }
                    this.ezDzCv6 = 3;
                    return 0;
                }
                xi0 xi0Var3 = new xi0(bArr);
                xi0Var3.HyZdy();
                int HyZdy5 = xi0Var3.HyZdy();
                if (HyZdy5 != 0 && HyZdy5 != HyZdy4) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(HyZdy4).length() + String.valueOf(HyZdy5).length() + 33 + 19);
                    cJndfciT.O6GpiiET(HyZdy5, HyZdy4, "validBits ( ", ")  != bitsPerSample( ", sb2);
                    sb2.append(") are not supported");
                    throw y.whjgU(sb2.toString());
                }
                int ADIKda2 = xi0Var3.ADIKda();
                if ((ADIKda2 >> 18) != 0 || (ADIKda2 != 0 && Integer.bitCount(ADIKda2) != HyZdy2)) {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(ADIKda2).length() + 57 + String.valueOf(HyZdy2).length());
                    sb3.append("Channel mask ");
                    sb3.append(ADIKda2);
                    sb3.append(" Net_is invalid or does not match channel count ");
                    sb3.append(HyZdy2);
                    throw y.whjgU(sb3.toString());
                }
                int HyZdy6 = xi0Var3.HyZdy();
                byte[] bArr3 = new byte[14];
                xi0Var3.j8bBm6Bc(bArr3, 0, 14);
                if (!Arrays.equals(bArr3, EffectDef_ahYTF0COw.AAWjF6fH) && !Arrays.equals(bArr3, EffectDef_ahYTF0COw.QVd7WzeM)) {
                    throw y.whjgU("invalid wav format extension guid");
                }
                i2 = ADIKda2;
                bArr2 = bArr;
                i = HyZdy6;
                wxsyefda7.v1apS((int) (wxsyefda7.yzolvGg() - wxsyefda7.K9OlLG()));
                u uVar2 = new u(i, HyZdy2, ADIKda, HyZdy3, HyZdy4, bArr2, i2);
                if (i == 17) {
                    this.l844Z = new q(this.f6rOkeW, this.whjgU, uVar2);
                } else if (i == 6) {
                    this.l844Z = new s(this.f6rOkeW, this.whjgU, uVar2, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.l844Z = new s(this.f6rOkeW, this.whjgU, uVar2, "audio/g711-mlaw", -1);
                } else {
                    if (i != 1) {
                        if (i == 3) {
                            whjgU = to0.ezDzCv6(HyZdy4, ByteOrder.LITTLE_ENDIAN);
                            i3 = whjgU;
                            if (i3 == 0) {
                            }
                        } else if (i != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                StringBuilder sb4 = new StringBuilder(String.valueOf(i).length() + 29);
                                sb4.append("Unsupported WAV format type: ");
                                sb4.append(i);
                                throw y.whjgU(sb4.toString());
                            }
                            this.l844Z = new s(this.f6rOkeW, this.whjgU, uVar2, "audio/raw", i3);
                        }
                    }
                    whjgU = to0.whjgU(HyZdy4, ByteOrder.LITTLE_ENDIAN);
                    i3 = whjgU;
                    if (i3 == 0) {
                    }
                }
                this.ezDzCv6 = 3;
                return 0;
            }
        } else {
            bArr = to0.whjgU;
        }
        i = HyZdy;
        i2 = 0;
        bArr2 = bArr;
        wxsyefda7.v1apS((int) (wxsyefda7.yzolvGg() - wxsyefda7.K9OlLG()));
        u uVar22 = new u(i, HyZdy2, ADIKda, HyZdy3, HyZdy4, bArr2, i2);
        if (i == 17) {
        }
        this.ezDzCv6 = 3;
        return 0;
    }

    @Override // defpackage.A0HM74MYr
    public final void UgSSdblux(eDfWaj edfwaj) {
        this.f6rOkeW = edfwaj;
        this.whjgU = edfwaj.l844Z(0, 1);
        edfwaj.UhKhm3qDn();
    }

    @Override // defpackage.A0HM74MYr
    public final void ezDzCv6() {
    }

    @Override // defpackage.A0HM74MYr
    public final boolean l844Z(wxsYeFdA7 wxsyefda7) {
        return EffectDef_ahYTF0COw.QsFrG(wxsyefda7);
    }

    @Override // defpackage.A0HM74MYr
    public final void pCMOplmOO(long j, long j2) {
        this.ezDzCv6 = j == 0 ? 0 : 4;
        r rVar = this.l844Z;
        if (rVar != null) {
            rVar.HFMOOd6dn(j2);
        }
    }
}
