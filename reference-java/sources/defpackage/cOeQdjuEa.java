package defpackage;

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class cOeQdjuEa implements SEyNH {
    public static final double[] qLct9R1Ik = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public boolean AAWjF6fH;
    public long ADIKda;
    public long ETXmI;
    public final boolean[] HFMOOd6dn = new boolean[4];
    public boolean K9OlLG;
    public long LyrUgTu;
    public boolean QVd7WzeM;
    public final f UgSSdblux;
    public boolean VqSO4Lt;
    public final UI_SfPYoFu ezDzCv6;
    public String f6rOkeW;
    public final xi0 l844Z;
    public final hDGOlwN pCMOplmOO;
    public final String ul9uLJUM;
    public long wZgCypW;
    public Y9v3dfF5 whjgU;
    public long yzolvGg;

    public cOeQdjuEa(UI_SfPYoFu sfPYoFu, String str) {
        xi0 xi0Var;
        this.ezDzCv6 = sfPYoFu;
        this.ul9uLJUM = str;
        hDGOlwN hdgolwn = new hDGOlwN();
        hdgolwn.ul9uLJUM = new byte[Token.CATCH];
        this.pCMOplmOO = hdgolwn;
        if (sfPYoFu != null) {
            this.UgSSdblux = new f(178);
            xi0Var = new xi0();
        } else {
            xi0Var = null;
            this.UgSSdblux = null;
        }
        this.l844Z = xi0Var;
        this.yzolvGg = -9223372036854775807L;
        this.wZgCypW = -9223372036854775807L;
    }

    @Override // defpackage.SEyNH
    public final void f6rOkeW() {
        Timeline_vOY1MgJ.krCyMP(this.HFMOOd6dn);
        hDGOlwN hdgolwn = this.pCMOplmOO;
        hdgolwn.f6rOkeW = false;
        hdgolwn.whjgU = 0;
        hdgolwn.ezDzCv6 = 0;
        f fVar = this.UgSSdblux;
        if (fVar != null) {
            fVar.f6rOkeW();
        }
        this.ADIKda = 0L;
        this.AAWjF6fH = false;
        this.yzolvGg = -9223372036854775807L;
        this.wZgCypW = -9223372036854775807L;
    }

    @Override // defpackage.SEyNH
    public final void l844Z(eDfWaj edfwaj, SkK71T skK71T) {
        skK71T.f6rOkeW();
        skK71T.whjgU();
        this.f6rOkeW = (String) skK71T.l844Z;
        skK71T.whjgU();
        this.whjgU = edfwaj.l844Z(skK71T.ezDzCv6, 2);
        UI_SfPYoFu sfPYoFu = this.ezDzCv6;
        if (sfPYoFu != null) {
            sfPYoFu.QVd7WzeM(edfwaj, skK71T);
        }
    }

    @Override // defpackage.SEyNH
    public final void ul9uLJUM(int i, long j) {
        this.yzolvGg = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0114  */
    @Override // defpackage.SEyNH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void whjgU(xi0 xi0Var) {
        f fVar;
        hDGOlwN hdgolwn;
        int i;
        long j;
        long j2;
        boolean Ads_z;
        boolean z2;
        int i2;
        int i3;
        int i4;
        float f;
        int i5;
        long j3;
        byte Ads_b;
        int i6;
        this.whjgU.getClass();
        int i7 = xi0Var.whjgU;
        int Ads_i8 = xi0Var.ezDzCv6;
        byte[] bArr = xi0Var.f6rOkeW;
        this.ADIKda += xi0Var.wG8XtF();
        this.whjgU.whjgU(xi0Var.wG8XtF(), xi0Var);
        while (true) {
            int RJNeFuOXC = Timeline_vOY1MgJ.RJNeFuOXC(bArr, i7, Ads_i8, this.HFMOOd6dn);
            fVar = this.UgSSdblux;
            hdgolwn = this.pCMOplmOO;
            if (RJNeFuOXC == Ads_i8) {
                break;
            }
            int UI_i9 = RJNeFuOXC + 3;
            boolean z3 = xi0Var.f6rOkeW[UI_i9] & 255;
            int i10 = RJNeFuOXC - i7;
            if (this.QVd7WzeM) {
                i = Ads_i8;
            } else {
                if (i10 > 0) {
                    hdgolwn.f6rOkeW(bArr, i7, RJNeFuOXC);
                }
                int i11 = i10 < 0 ? -i10 : 0;
                if (hdgolwn.f6rOkeW) {
                    int i12 = hdgolwn.whjgU - i11;
                    hdgolwn.whjgU = i12;
                    if (hdgolwn.ezDzCv6 == 0 && z3 == 181) {
                        hdgolwn.ezDzCv6 = i12;
                        i = Ads_i8;
                    } else {
                        hdgolwn.f6rOkeW = false;
                        String str = this.f6rOkeW;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(hdgolwn.ul9uLJUM, hdgolwn.whjgU);
                        int i13 = copyOf[4] & 255;
                        byte b2 = copyOf[5];
                        i = Ads_i8;
                        int i14 = copyOf[6] & 255;
                        int i15 = ((b2 & 255) >> 4) | (i13 << 4);
                        int i16 = (copyOf[7] & 240) >> 4;
                        int i17 = ((b2 & 15) << 8) | i14;
                        if (i16 == 2) {
                            i3 = i17 * 4;
                            i4 = i15 * 3;
                        } else if (i16 == 3) {
                            i3 = i17 * 16;
                            i4 = i15 * 9;
                        } else if (i16 != 4) {
                            f = 1.0f;
                            f32 f32Var = new f32();
                            f32Var.f6rOkeW = str;
                            f32Var.ul9uLJUM(this.ul9uLJUM);
                            f32Var.l844Z("video/mpeg2");
                            f32Var.O6GpiiET = i15;
                            f32Var.v1apS = i17;
                            f32Var.wG8XtF = f;
                            f32Var.VqSO4Lt = Collections.singletonList(copyOf);
                            i42 i42Var = new i42(f32Var);
                            i5 = (copyOf[7] & 15) - 1;
                            j3 = 0;
                            if (i5 >= 0 && i5 < 8) {
                                double d = qLct9R1Ik[i5];
                                Ads_b = copyOf[hdgolwn.ezDzCv6 + 9];
                                i6 = (Ads_b & 96) >> 5;
                                if (i6 == (Ads_b & 31)) {
                                    d = ((i6 + 1.0d) / (r7 + 1)) * d;
                                }
                                j3 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(i42Var, Long.valueOf(j3));
                            this.whjgU.l844Z((i42) create.first);
                            this.ETXmI = ((Long) create.second).longValue();
                            this.QVd7WzeM = true;
                        } else {
                            i3 = i17 * Token.WHILE;
                            i4 = i15 * 100;
                        }
                        f = i3 / i4;
                        f32 f32Var2 = new f32();
                        f32Var2.f6rOkeW = str;
                        f32Var2.ul9uLJUM(this.ul9uLJUM);
                        f32Var2.l844Z("video/mpeg2");
                        f32Var2.O6GpiiET = i15;
                        f32Var2.v1apS = i17;
                        f32Var2.wG8XtF = f;
                        f32Var2.VqSO4Lt = Collections.singletonList(copyOf);
                        i42 i42Var2 = new i42(f32Var2);
                        i5 = (copyOf[7] & 15) - 1;
                        j3 = 0;
                        if (i5 >= 0) {
                            double d2 = qLct9R1Ik[i5];
                            Ads_b = copyOf[hdgolwn.ezDzCv6 + 9];
                            i6 = (Ads_b & 96) >> 5;
                            if (i6 == (Ads_b & 31)) {
                            }
                            j3 = (long) (1000000.0d / d2);
                        }
                        Pair create2 = Pair.create(i42Var2, Long.valueOf(j3));
                        this.whjgU.l844Z((i42) create2.first);
                        this.ETXmI = ((Long) create2.second).longValue();
                        this.QVd7WzeM = true;
                    }
                } else {
                    i = Ads_i8;
                    if (z3 == 179) {
                        hdgolwn.f6rOkeW = true;
                    }
                }
                hdgolwn.f6rOkeW(hDGOlwN.l844Z, 0, 3);
            }
            if (fVar != null) {
                if (i10 > 0) {
                    fVar.ul9uLJUM(bArr, i7, RJNeFuOXC);
                    i2 = 0;
                } else {
                    i2 = -i10;
                }
                if (fVar.l844Z(i2)) {
                    int tGbU5au = Timeline_vOY1MgJ.tGbU5au(fVar.ul9uLJUM, (byte[]) fVar.l844Z);
                    String str2 = to0.f6rOkeW;
                    byte[] bArr2 = (byte[]) fVar.l844Z;
                    xi0 xi0Var2 = this.l844Z;
                    xi0Var2.nccOKIk2y(tGbU5au, bArr2);
                    this.ezDzCv6.LyrUgTu(this.wZgCypW, xi0Var2);
                }
                if (z3 == 178) {
                    if (xi0Var.f6rOkeW[RJNeFuOXC + 2] == 1) {
                        fVar.ezDzCv6(178);
                    }
                    z3 = 178;
                }
            }
            if (z3 == 0 || z3 == 179) {
                int i18 = i - RJNeFuOXC;
                if (this.VqSO4Lt && this.QVd7WzeM) {
                    long j4 = this.wZgCypW;
                    if (j4 != -9223372036854775807L) {
                        j = -9223372036854775807L;
                        this.whjgU.ul9uLJUM(j4, this.K9OlLG ? 1 : 0, ((int) (this.ADIKda - this.LyrUgTu)) - i18, i18, null);
                        if (this.AAWjF6fH || this.VqSO4Lt) {
                            this.LyrUgTu = this.ADIKda - i18;
                            j2 = this.yzolvGg;
                            if (j2 == j) {
                                long j5 = this.wZgCypW;
                                j2 = j5 != j ? j5 + this.ETXmI : j;
                            }
                            this.wZgCypW = j2;
                            Ads_z = false;
                            this.K9OlLG = false;
                            this.yzolvGg = j;
                            z2 = true;
                            this.AAWjF6fH = true;
                        } else {
                            z2 = true;
                            Ads_z = false;
                        }
                        this.VqSO4Lt = z3 != 0 ? z2 : Ads_z;
                    }
                }
                j = -9223372036854775807L;
                if (this.AAWjF6fH) {
                }
                this.LyrUgTu = this.ADIKda - i18;
                j2 = this.yzolvGg;
                if (j2 == j) {
                }
                this.wZgCypW = j2;
                Ads_z = false;
                this.K9OlLG = false;
                this.yzolvGg = j;
                z2 = true;
                this.AAWjF6fH = true;
                this.VqSO4Lt = z3 != 0 ? z2 : Ads_z;
            } else if (z3 == 184) {
                this.K9OlLG = true;
            }
            i7 = UI_i9;
            Ads_i8 = i;
        }
        if (!this.QVd7WzeM) {
            hdgolwn.f6rOkeW(bArr, i7, Ads_i8);
        }
        if (fVar != null) {
            fVar.ul9uLJUM(bArr, i7, Ads_i8);
        }
    }

    @Override // defpackage.SEyNH
    public final void yzolvGg() {
        Y9v3dfF5 y9v3dfF5 = this.whjgU;
        y9v3dfF5.getClass();
        long j = this.wZgCypW;
        if (j != -9223372036854775807L) {
            boolean Ads_z = this.K9OlLG;
            y9v3dfF5.ul9uLJUM(j, Ads_z ? 1 : 0, (int) (this.ADIKda - this.LyrUgTu), 0, null);
        }
    }
}
