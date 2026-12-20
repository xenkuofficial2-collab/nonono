package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class F4593 implements SEyNH {
    public Object HFMOOd6dn;
    public final Object UgSSdblux;
    public long ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public int l844Z;
    public int ul9uLJUM;
    public boolean whjgU;

    public F4593(List list) {
        this.f6rOkeW = 0;
        this.UgSSdblux = list;
        this.HFMOOd6dn = new Y9v3dfF5[list.size()];
        this.ezDzCv6 = -9223372036854775807L;
    }

    @Override // defpackage.SEyNH
    public final void ezDzCv6() {
        int i;
        switch (this.f6rOkeW) {
            case 0:
                if (this.whjgU) {
                    PoseTrack_ATPsxy9L.QsFrG(this.ezDzCv6 != -9223372036854775807L);
                    for (Y9v3dfF5 y9v3dfF5 : (Y9v3dfF5[]) this.HFMOOd6dn) {
                        y9v3dfF5.ul9uLJUM(this.ezDzCv6, 1, this.l844Z, 0, null);
                    }
                    this.whjgU = false;
                    break;
                }
                break;
            default:
                ((Y9v3dfF5) this.HFMOOd6dn).getClass();
                if (this.whjgU && (i = this.ul9uLJUM) != 0 && this.l844Z == i) {
                    PoseTrack_ATPsxy9L.QsFrG(this.ezDzCv6 != -9223372036854775807L);
                    ((Y9v3dfF5) this.HFMOOd6dn).ul9uLJUM(this.ezDzCv6, 1, this.ul9uLJUM, 0, null);
                    this.whjgU = false;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.SEyNH
    public final void f6rOkeW() {
        switch (this.f6rOkeW) {
            case 0:
                this.whjgU = false;
                this.ezDzCv6 = -9223372036854775807L;
                break;
            default:
                this.whjgU = false;
                this.ezDzCv6 = -9223372036854775807L;
                break;
        }
    }

    @Override // defpackage.SEyNH
    public final void l844Z(eDfWaj edfwaj, SkK71T skK71T) {
        switch (this.f6rOkeW) {
            case 0:
                int i = 0;
                while (true) {
                    Y9v3dfF5[] y9v3dfF5Arr = (Y9v3dfF5[]) this.HFMOOd6dn;
                    if (i >= y9v3dfF5Arr.length) {
                        break;
                    } else {
                        o oVar = (o) ((List) this.UgSSdblux).get(i);
                        skK71T.f6rOkeW();
                        skK71T.whjgU();
                        Y9v3dfF5 l844Z = edfwaj.l844Z(skK71T.ezDzCv6, 3);
                        f32 f32Var = new f32();
                        skK71T.whjgU();
                        f32Var.f6rOkeW = (String) skK71T.l844Z;
                        f32Var.ul9uLJUM("video/mp2t");
                        f32Var.l844Z("application/dvbsubs");
                        f32Var.VqSO4Lt = Collections.singletonList(oVar.whjgU);
                        f32Var.ul9uLJUM = oVar.f6rOkeW;
                        l844Z.l844Z(new i42(f32Var));
                        y9v3dfF5Arr[i] = l844Z;
                        i++;
                    }
                }
            default:
                skK71T.f6rOkeW();
                skK71T.whjgU();
                Y9v3dfF5 l844Z2 = edfwaj.l844Z(skK71T.ezDzCv6, 5);
                this.HFMOOd6dn = l844Z2;
                f32 f32Var2 = new f32();
                skK71T.whjgU();
                f32Var2.f6rOkeW = (String) skK71T.l844Z;
                f32Var2.ul9uLJUM("video/mp2t");
                f32Var2.l844Z("application/id3");
                l844Z2.l844Z(new i42(f32Var2));
                break;
        }
    }

    @Override // defpackage.SEyNH
    public final void ul9uLJUM(int i, long j) {
        switch (this.f6rOkeW) {
            case 0:
                if ((i & 4) != 0) {
                    this.whjgU = true;
                    this.ezDzCv6 = j;
                    this.l844Z = 0;
                    this.ul9uLJUM = 2;
                    break;
                }
                break;
            default:
                if ((i & 4) != 0) {
                    this.whjgU = true;
                    this.ezDzCv6 = j;
                    this.ul9uLJUM = 0;
                    this.l844Z = 0;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.SEyNH
    public final void whjgU(xi0 xi0Var) {
        boolean Ads_z;
        boolean z2;
        switch (this.f6rOkeW) {
            case 0:
                if (this.whjgU) {
                    if (this.ul9uLJUM == 2) {
                        if (xi0Var.wG8XtF() == 0) {
                            z2 = false;
                        } else {
                            if (xi0Var.BeCsUfuE() != 32) {
                                this.whjgU = false;
                            }
                            this.ul9uLJUM--;
                            z2 = this.whjgU;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.ul9uLJUM == 1) {
                        if (xi0Var.wG8XtF() == 0) {
                            Ads_z = false;
                        } else {
                            if (xi0Var.BeCsUfuE() != 0) {
                                this.whjgU = false;
                            }
                            this.ul9uLJUM--;
                            Ads_z = this.whjgU;
                        }
                        if (!Ads_z) {
                        }
                    }
                    int i = xi0Var.whjgU;
                    int wG8XtF = xi0Var.wG8XtF();
                    for (Y9v3dfF5 y9v3dfF5 : (Y9v3dfF5[]) this.HFMOOd6dn) {
                        xi0Var.JDp16(i);
                        y9v3dfF5.whjgU(wG8XtF, xi0Var);
                    }
                    this.l844Z += wG8XtF;
                    break;
                }
                break;
            default:
                ((Y9v3dfF5) this.HFMOOd6dn).getClass();
                if (this.whjgU) {
                    int wG8XtF2 = xi0Var.wG8XtF();
                    int i2 = this.l844Z;
                    if (i2 < 10) {
                        int min = Math.min(wG8XtF2, 10 - i2);
                        byte[] bArr = xi0Var.f6rOkeW;
                        int i3 = xi0Var.whjgU;
                        xi0 xi0Var2 = (xi0) this.UgSSdblux;
                        System.arraycopy(bArr, i3, xi0Var2.f6rOkeW, this.l844Z, min);
                        if (this.l844Z + min == 10) {
                            xi0Var2.JDp16(0);
                            if (xi0Var2.BeCsUfuE() != 73 || xi0Var2.BeCsUfuE() != 68 || xi0Var2.BeCsUfuE() != 51) {
                                EffectDef_ZbzY8.EdgpIq("Discarding invalid ID3 tag");
                                this.whjgU = false;
                                break;
                            } else {
                                xi0Var2.lfEweIeJ(3);
                                this.ul9uLJUM = xi0Var2.HFMOOd6dn() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(wG8XtF2, this.ul9uLJUM - this.l844Z);
                    ((Y9v3dfF5) this.HFMOOd6dn).whjgU(min2, xi0Var);
                    this.l844Z += min2;
                    break;
                }
                break;
        }
    }

    public F4593() {
        this.f6rOkeW = 1;
        this.UgSSdblux = new xi0(10);
        this.ezDzCv6 = -9223372036854775807L;
    }
}
