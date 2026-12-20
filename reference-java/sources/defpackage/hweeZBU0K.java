package defpackage;

import java.util.Arrays;
import java.util.Collections;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class hweeZBU0K implements SEyNH {
    public static final float[] ETXmI = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public boolean AAWjF6fH;
    public Y9v3dfF5 ADIKda;
    public long HFMOOd6dn;
    public long QVd7WzeM;
    public nX3MsmqAE UgSSdblux;
    public final boolean[] ezDzCv6 = new boolean[4];
    public final UI_SfPYoFu f6rOkeW;
    public final f l844Z;
    public String pCMOplmOO;
    public final MrktOIT ul9uLJUM;
    public final xi0 whjgU;

    public hweeZBU0K(UI_SfPYoFu sfPYoFu) {
        this.f6rOkeW = sfPYoFu;
        MrktOIT mrktOIT = new MrktOIT();
        mrktOIT.l844Z = new byte[Token.CATCH];
        this.ul9uLJUM = mrktOIT;
        this.QVd7WzeM = -9223372036854775807L;
        this.l844Z = new f(178);
        this.whjgU = new xi0();
    }

    @Override // defpackage.SEyNH
    public final void f6rOkeW() {
        Timeline_vOY1MgJ.krCyMP(this.ezDzCv6);
        MrktOIT mrktOIT = this.ul9uLJUM;
        mrktOIT.f6rOkeW = false;
        mrktOIT.ezDzCv6 = 0;
        mrktOIT.whjgU = 0;
        nX3MsmqAE nx3msmqae = this.UgSSdblux;
        if (nx3msmqae != null) {
            nx3msmqae.whjgU = false;
            nx3msmqae.ezDzCv6 = false;
            nx3msmqae.ul9uLJUM = false;
            nx3msmqae.l844Z = -1;
        }
        this.l844Z.f6rOkeW();
        this.HFMOOd6dn = 0L;
        this.QVd7WzeM = -9223372036854775807L;
    }

    @Override // defpackage.SEyNH
    public final void l844Z(eDfWaj edfwaj, SkK71T skK71T) {
        skK71T.f6rOkeW();
        skK71T.whjgU();
        this.pCMOplmOO = (String) skK71T.l844Z;
        skK71T.whjgU();
        Y9v3dfF5 l844Z = edfwaj.l844Z(skK71T.ezDzCv6, 2);
        this.ADIKda = l844Z;
        this.UgSSdblux = new nX3MsmqAE(l844Z);
        this.f6rOkeW.QVd7WzeM(edfwaj, skK71T);
    }

    @Override // defpackage.SEyNH
    public final void ul9uLJUM(int i, long j) {
        this.QVd7WzeM = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013a  */
    @Override // defpackage.SEyNH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void whjgU(xi0 xi0Var) {
        f fVar;
        MrktOIT mrktOIT;
        int i;
        int i2;
        boolean Ads_z;
        int i3;
        boolean z2;
        int i4;
        float f;
        this.UgSSdblux.getClass();
        this.ADIKda.getClass();
        int i5 = xi0Var.whjgU;
        int i6 = xi0Var.ezDzCv6;
        byte[] bArr = xi0Var.f6rOkeW;
        this.HFMOOd6dn += xi0Var.wG8XtF();
        this.ADIKda.whjgU(xi0Var.wG8XtF(), xi0Var);
        while (true) {
            int RJNeFuOXC = Timeline_vOY1MgJ.RJNeFuOXC(bArr, i5, i6, this.ezDzCv6);
            fVar = this.l844Z;
            mrktOIT = this.ul9uLJUM;
            if (RJNeFuOXC == i6) {
                break;
            }
            int i7 = RJNeFuOXC + 3;
            byte Ads_b = xi0Var.f6rOkeW[i7];
            int Ads_i8 = Ads_b & 255;
            int UI_i9 = RJNeFuOXC - i5;
            if (this.AAWjF6fH) {
                i = i6;
            } else {
                if (UI_i9 > 0) {
                    mrktOIT.f6rOkeW(bArr, i5, RJNeFuOXC);
                }
                int i10 = UI_i9 < 0 ? -UI_i9 : 0;
                int i11 = mrktOIT.whjgU;
                if (i11 == 0) {
                    i = i6;
                    i4 = 0;
                    if (Ads_i8 == 176) {
                        mrktOIT.whjgU = 1;
                        mrktOIT.f6rOkeW = true;
                    }
                } else if (i11 == 1) {
                    i = i6;
                    i4 = 0;
                    if (Ads_i8 != 181) {
                        EffectDef_ZbzY8.EdgpIq("Unexpected start code value");
                        mrktOIT.f6rOkeW = false;
                        mrktOIT.ezDzCv6 = 0;
                        mrktOIT.whjgU = 0;
                    } else {
                        mrktOIT.whjgU = 2;
                    }
                } else if (i11 == 2) {
                    i = i6;
                    i4 = 0;
                    if (Ads_i8 > 31) {
                        EffectDef_ZbzY8.EdgpIq("Unexpected start code value");
                        mrktOIT.f6rOkeW = false;
                        mrktOIT.ezDzCv6 = 0;
                        mrktOIT.whjgU = 0;
                    } else {
                        mrktOIT.whjgU = 3;
                    }
                } else if (i11 == 3) {
                    i = i6;
                    if ((Ads_b & 240) != 32) {
                        EffectDef_ZbzY8.EdgpIq("Unexpected start code value");
                        i4 = 0;
                        mrktOIT.f6rOkeW = false;
                        mrktOIT.ezDzCv6 = 0;
                        mrktOIT.whjgU = 0;
                    } else {
                        i4 = 0;
                        mrktOIT.ul9uLJUM = mrktOIT.ezDzCv6;
                        mrktOIT.whjgU = 4;
                    }
                } else if (Ads_i8 == 179 || Ads_i8 == 181) {
                    mrktOIT.ezDzCv6 -= i10;
                    mrktOIT.f6rOkeW = false;
                    Y9v3dfF5 y9v3dfF5 = this.ADIKda;
                    int i12 = mrktOIT.ul9uLJUM;
                    String str = this.pCMOplmOO;
                    str.getClass();
                    byte[] copyOf = Arrays.copyOf(mrktOIT.l844Z, mrktOIT.ezDzCv6);
                    tg0 tg0Var = new tg0(copyOf.length, copyOf);
                    tg0Var.ETXmI(i12);
                    tg0Var.ETXmI(4);
                    tg0Var.l844Z();
                    tg0Var.UgSSdblux(8);
                    if (tg0Var.HFMOOd6dn()) {
                        tg0Var.UgSSdblux(4);
                        tg0Var.UgSSdblux(3);
                    }
                    int pCMOplmOO = tg0Var.pCMOplmOO(4);
                    if (pCMOplmOO == 15) {
                        int pCMOplmOO2 = tg0Var.pCMOplmOO(8);
                        int pCMOplmOO3 = tg0Var.pCMOplmOO(8);
                        if (pCMOplmOO3 == 0) {
                            EffectDef_ZbzY8.EdgpIq("Invalid aspect ratio");
                            f = 1.0f;
                            if (tg0Var.HFMOOd6dn()) {
                                tg0Var.UgSSdblux(2);
                                tg0Var.UgSSdblux(1);
                                if (tg0Var.HFMOOd6dn()) {
                                    tg0Var.UgSSdblux(15);
                                    tg0Var.l844Z();
                                    tg0Var.UgSSdblux(15);
                                    tg0Var.l844Z();
                                    tg0Var.UgSSdblux(15);
                                    tg0Var.l844Z();
                                    tg0Var.UgSSdblux(3);
                                    tg0Var.UgSSdblux(11);
                                    tg0Var.l844Z();
                                    tg0Var.UgSSdblux(15);
                                    tg0Var.l844Z();
                                }
                            }
                            if (tg0Var.pCMOplmOO(2) != 0) {
                                EffectDef_ZbzY8.EdgpIq("Unhandled video object layer shape");
                            }
                            tg0Var.l844Z();
                            int pCMOplmOO4 = tg0Var.pCMOplmOO(16);
                            tg0Var.l844Z();
                            if (tg0Var.HFMOOd6dn()) {
                                if (pCMOplmOO4 == 0) {
                                    EffectDef_ZbzY8.EdgpIq("Invalid vop_increment_time_resolution");
                                } else {
                                    int i13 = pCMOplmOO4 - 1;
                                    i = i6;
                                    int i14 = 0;
                                    while (i13 > 0) {
                                        i13 >>= 1;
                                        i14++;
                                    }
                                    tg0Var.UgSSdblux(i14);
                                    tg0Var.l844Z();
                                    int pCMOplmOO5 = tg0Var.pCMOplmOO(13);
                                    tg0Var.l844Z();
                                    int pCMOplmOO6 = tg0Var.pCMOplmOO(13);
                                    tg0Var.l844Z();
                                    tg0Var.l844Z();
                                    f32 f32Var = new f32();
                                    f32Var.f6rOkeW = str;
                                    f32Var.ul9uLJUM("video/mp2t");
                                    f32Var.l844Z("video/mp4v-es");
                                    f32Var.O6GpiiET = pCMOplmOO5;
                                    f32Var.v1apS = pCMOplmOO6;
                                    f32Var.wG8XtF = f;
                                    f32Var.VqSO4Lt = Collections.singletonList(copyOf);
                                    y9v3dfF5.l844Z(new i42(f32Var));
                                    this.AAWjF6fH = true;
                                }
                            }
                            i = i6;
                            tg0Var.l844Z();
                            int pCMOplmOO52 = tg0Var.pCMOplmOO(13);
                            tg0Var.l844Z();
                            int pCMOplmOO62 = tg0Var.pCMOplmOO(13);
                            tg0Var.l844Z();
                            tg0Var.l844Z();
                            f32 f32Var2 = new f32();
                            f32Var2.f6rOkeW = str;
                            f32Var2.ul9uLJUM("video/mp2t");
                            f32Var2.l844Z("video/mp4v-es");
                            f32Var2.O6GpiiET = pCMOplmOO52;
                            f32Var2.v1apS = pCMOplmOO62;
                            f32Var2.wG8XtF = f;
                            f32Var2.VqSO4Lt = Collections.singletonList(copyOf);
                            y9v3dfF5.l844Z(new i42(f32Var2));
                            this.AAWjF6fH = true;
                        } else {
                            f = pCMOplmOO2 / pCMOplmOO3;
                            if (tg0Var.HFMOOd6dn()) {
                            }
                            if (tg0Var.pCMOplmOO(2) != 0) {
                            }
                            tg0Var.l844Z();
                            int pCMOplmOO42 = tg0Var.pCMOplmOO(16);
                            tg0Var.l844Z();
                            if (tg0Var.HFMOOd6dn()) {
                            }
                            i = i6;
                            tg0Var.l844Z();
                            int pCMOplmOO522 = tg0Var.pCMOplmOO(13);
                            tg0Var.l844Z();
                            int pCMOplmOO622 = tg0Var.pCMOplmOO(13);
                            tg0Var.l844Z();
                            tg0Var.l844Z();
                            f32 f32Var22 = new f32();
                            f32Var22.f6rOkeW = str;
                            f32Var22.ul9uLJUM("video/mp2t");
                            f32Var22.l844Z("video/mp4v-es");
                            f32Var22.O6GpiiET = pCMOplmOO522;
                            f32Var22.v1apS = pCMOplmOO622;
                            f32Var22.wG8XtF = f;
                            f32Var22.VqSO4Lt = Collections.singletonList(copyOf);
                            y9v3dfF5.l844Z(new i42(f32Var22));
                            this.AAWjF6fH = true;
                        }
                    } else if (pCMOplmOO < 7) {
                        f = ETXmI[pCMOplmOO];
                        if (tg0Var.HFMOOd6dn()) {
                        }
                        if (tg0Var.pCMOplmOO(2) != 0) {
                        }
                        tg0Var.l844Z();
                        int pCMOplmOO422 = tg0Var.pCMOplmOO(16);
                        tg0Var.l844Z();
                        if (tg0Var.HFMOOd6dn()) {
                        }
                        i = i6;
                        tg0Var.l844Z();
                        int pCMOplmOO5222 = tg0Var.pCMOplmOO(13);
                        tg0Var.l844Z();
                        int pCMOplmOO6222 = tg0Var.pCMOplmOO(13);
                        tg0Var.l844Z();
                        tg0Var.l844Z();
                        f32 f32Var222 = new f32();
                        f32Var222.f6rOkeW = str;
                        f32Var222.ul9uLJUM("video/mp2t");
                        f32Var222.l844Z("video/mp4v-es");
                        f32Var222.O6GpiiET = pCMOplmOO5222;
                        f32Var222.v1apS = pCMOplmOO6222;
                        f32Var222.wG8XtF = f;
                        f32Var222.VqSO4Lt = Collections.singletonList(copyOf);
                        y9v3dfF5.l844Z(new i42(f32Var222));
                        this.AAWjF6fH = true;
                    } else {
                        EffectDef_ZbzY8.EdgpIq("Invalid aspect ratio");
                        f = 1.0f;
                        if (tg0Var.HFMOOd6dn()) {
                        }
                        if (tg0Var.pCMOplmOO(2) != 0) {
                        }
                        tg0Var.l844Z();
                        int pCMOplmOO4222 = tg0Var.pCMOplmOO(16);
                        tg0Var.l844Z();
                        if (tg0Var.HFMOOd6dn()) {
                        }
                        i = i6;
                        tg0Var.l844Z();
                        int pCMOplmOO52222 = tg0Var.pCMOplmOO(13);
                        tg0Var.l844Z();
                        int pCMOplmOO62222 = tg0Var.pCMOplmOO(13);
                        tg0Var.l844Z();
                        tg0Var.l844Z();
                        f32 f32Var2222 = new f32();
                        f32Var2222.f6rOkeW = str;
                        f32Var2222.ul9uLJUM("video/mp2t");
                        f32Var2222.l844Z("video/mp4v-es");
                        f32Var2222.O6GpiiET = pCMOplmOO52222;
                        f32Var2222.v1apS = pCMOplmOO62222;
                        f32Var2222.wG8XtF = f;
                        f32Var2222.VqSO4Lt = Collections.singletonList(copyOf);
                        y9v3dfF5.l844Z(new i42(f32Var2222));
                        this.AAWjF6fH = true;
                    }
                } else {
                    i = i6;
                    i4 = 0;
                }
                mrktOIT.f6rOkeW(MrktOIT.UgSSdblux, i4, 3);
            }
            this.UgSSdblux.f6rOkeW(bArr, i5, RJNeFuOXC);
            if (UI_i9 > 0) {
                fVar.ul9uLJUM(bArr, i5, RJNeFuOXC);
                i2 = 0;
            } else {
                i2 = -UI_i9;
            }
            if (fVar.l844Z(i2)) {
                int tGbU5au = Timeline_vOY1MgJ.tGbU5au(fVar.ul9uLJUM, (byte[]) fVar.l844Z);
                String str2 = to0.f6rOkeW;
                byte[] bArr2 = (byte[]) fVar.l844Z;
                xi0 xi0Var2 = this.whjgU;
                xi0Var2.nccOKIk2y(tGbU5au, bArr2);
                this.f6rOkeW.LyrUgTu(this.QVd7WzeM, xi0Var2);
            }
            if (Ads_i8 == 178) {
                Ads_z = true;
                if (xi0Var.f6rOkeW[RJNeFuOXC + 2] == 1) {
                    fVar.ezDzCv6(178);
                }
                Ads_i8 = 178;
            } else {
                Ads_z = true;
            }
            int i15 = i - RJNeFuOXC;
            this.UgSSdblux.whjgU(this.HFMOOd6dn - i15, i15, this.AAWjF6fH);
            nX3MsmqAE nx3msmqae = this.UgSSdblux;
            long j = this.QVd7WzeM;
            nx3msmqae.l844Z = Ads_i8;
            nx3msmqae.ul9uLJUM = false;
            if (Ads_i8 == 182) {
                i3 = Ads_i8;
                z2 = Ads_z;
            } else if (Ads_i8 == 179) {
                z2 = Ads_z;
                i3 = 179;
            } else {
                i3 = Ads_i8;
                z2 = false;
            }
            nx3msmqae.whjgU = z2;
            nx3msmqae.ezDzCv6 = i3 == 182 ? Ads_z : false;
            nx3msmqae.UgSSdblux = 0;
            nx3msmqae.pCMOplmOO = j;
            i5 = i7;
            i6 = i;
        }
        if (!this.AAWjF6fH) {
            mrktOIT.f6rOkeW(bArr, i5, i6);
        }
        this.UgSSdblux.f6rOkeW(bArr, i5, i6);
        fVar.ul9uLJUM(bArr, i5, i6);
    }

    @Override // defpackage.SEyNH
    public final void yzolvGg() {
        nX3MsmqAE nx3msmqae = this.UgSSdblux;
        nx3msmqae.getClass();
        nx3msmqae.whjgU(this.HFMOOd6dn, 0, this.AAWjF6fH);
        nX3MsmqAE nx3msmqae2 = this.UgSSdblux;
        nx3msmqae2.whjgU = false;
        nx3msmqae2.ezDzCv6 = false;
        nx3msmqae2.ul9uLJUM = false;
        nx3msmqae2.l844Z = -1;
    }
}
