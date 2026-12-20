package defpackage;

import java.util.Iterator;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class MjRjj7V implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ long QVd7WzeM;

    public /* synthetic */ MjRjj7V(long j, int i, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = i;
        this.QVd7WzeM = j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i2 = this.AAWjF6fH;
        switch (i) {
            case 0:
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                if (i2 <= 0) {
                    GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.efpUr, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * 0.15f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) * 0.85f) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * 0.85f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) * 0.15f) & 4294967295L), Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * 0.14f, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                    break;
                } else {
                    GH189hEdB.IexGxNR(gH189hEdB, Timeline_an1.ezDzCv6(this.QVd7WzeM | 4278190080L), 0L, 0L, i2 / 255.0f, null, Token.SWITCH);
                    break;
                }
            default:
                GH189hEdB gH189hEdB2 = (GH189hEdB) obj;
                gH189hEdB2.getClass();
                long K54fJgGL = gH189hEdB2.K54fJgGL();
                float whjgU = gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.36f;
                rt0wCs rt0wcs = new rt0wCs(gH189hEdB2.JYycKj(1.5f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30);
                long j = this.QVd7WzeM;
                int i3 = 7;
                float f = 1.0f;
                switch (i2) {
                    case 1:
                        GH189hEdB.rDKpR1(gH189hEdB2, new wux8DHSd(oq9Xze3p.w1oFEcp8(new FLGa5(j), new FLGa5(FLGa5.ezDzCv6(j, TimelineKeyframeEngine.ezDzCv6))), K54fJgGL, whjgU), whjgU, K54fJgGL, 120);
                        break;
                    case 2:
                    case 11:
                        GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(j, 0.25f), GXIrryl0.HFMOOd6dn(K54fJgGL, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L) | (Float.floatToRawIntBits(whjgU) << 32)), GXIrryl0.pCMOplmOO(K54fJgGL, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L) | (Float.floatToRawIntBits(whjgU) << 32)), gH189hEdB2.JYycKj(i2 == 11 ? 6.0f : 3.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        GH189hEdB.rGxYDgGQl(gH189hEdB2, j, GXIrryl0.HFMOOd6dn(K54fJgGL, (Float.floatToRawIntBits(whjgU) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L)), GXIrryl0.pCMOplmOO(K54fJgGL, (Float.floatToRawIntBits(whjgU) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L)), gH189hEdB2.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        if (i2 == 2) {
                            GH189hEdB.nRQYckxJL(gH189hEdB2, j, whjgU * 0.13f, K54fJgGL, TimelineKeyframeEngine.ezDzCv6, null, 120);
                            break;
                        }
                        break;
                    case 3:
                        GH189hEdB.nRQYckxJL(gH189hEdB2, j, whjgU, K54fJgGL, TimelineKeyframeEngine.ezDzCv6, rt0wcs, Token.ASSIGN_MOD);
                        break;
                    case 4:
                        long j2 = K54fJgGL;
                        float f2 = 0.75f;
                        Iterator it = new yLL1s(0, 11, 1).iterator();
                        while (true) {
                            vga4y9f vga4y9fVar = (vga4y9f) it;
                            if (!vga4y9fVar.QVd7WzeM) {
                                break;
                            } else {
                                int nextInt = vga4y9fVar.nextInt();
                                int i4 = FLGa5.LyrUgTu;
                                float f3 = nextInt * 30.0f;
                                float f4 = 2.0f * whjgU;
                                rt0wCs rt0wcs2 = rt0wcs;
                                gH189hEdB2.QVd7WzeM(Model3D_ts1.u7AVZt5(f3, f2), f3, 31.0f, GXIrryl0.HFMOOd6dn(j2, (Float.floatToRawIntBits(whjgU) << 32) | (Float.floatToRawIntBits(whjgU) & 4294967295L)), (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), rt0wcs2);
                                rt0wcs = rt0wcs2;
                                j2 = j2;
                                f2 = 0.75f;
                            }
                        }
                    case 5:
                        OEaAD f6rOkeW = Z4fwu.f6rOkeW();
                        Iterator it2 = new yLL1s(0, 5, 1).iterator();
                        while (true) {
                            vga4y9f vga4y9fVar2 = (vga4y9f) it2;
                            if (!vga4y9fVar2.QVd7WzeM) {
                                f6rOkeW.UgSSdblux();
                                GH189hEdB.vw9q9qHLp(gH189hEdB2, f6rOkeW, j, TimelineKeyframeEngine.ezDzCv6, rt0wcs, 52);
                                break;
                            } else {
                                int nextInt2 = vga4y9fVar2.nextInt();
                                float cos = (float) Math.cos((nextInt2 * 3.1415927f) / 3.0f);
                                long pCMOplmOO = GXIrryl0.pCMOplmOO(K54fJgGL, GXIrryl0.ADIKda((Float.floatToRawIntBits((float) Math.sin(UI_r6)) & 4294967295L) | (Float.floatToRawIntBits(cos) << 32), whjgU));
                                if (nextInt2 == 0) {
                                    f6rOkeW.AAWjF6fH(Float.intBitsToFloat((int) (pCMOplmOO >> 32)), Float.intBitsToFloat((int) (pCMOplmOO & 4294967295L)));
                                } else {
                                    f6rOkeW.ADIKda(Float.intBitsToFloat((int) (pCMOplmOO >> 32)), Float.intBitsToFloat((int) (pCMOplmOO & 4294967295L)));
                                }
                            }
                        }
                    case 6:
                        float f5 = 0.2f;
                        Iterator it3 = new yLL1s(0, 3, 1).iterator();
                        while (true) {
                            vga4y9f vga4y9fVar3 = (vga4y9f) it3;
                            if (!vga4y9fVar3.QVd7WzeM) {
                                break;
                            } else {
                                gH189hEdB2 = gH189hEdB2;
                                GH189hEdB.nRQYckxJL(gH189hEdB2, j, v9PYFr2V.efpUr(vga4y9fVar3.nextInt(), 0.12f, f5, whjgU), GXIrryl0.pCMOplmOO(K54fJgGL, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L) | (Float.floatToRawIntBits(((r3 - 1.5f) * whjgU) * 0.5f) << 32)), TimelineKeyframeEngine.ezDzCv6, rt0wcs, Token.ASSIGN_MOD);
                                f5 = 0.2f;
                            }
                        }
                    case 7:
                    case 8:
                    case 10:
                        Iterator it4 = new yLL1s(0, 15, 1).iterator();
                        while (true) {
                            vga4y9f vga4y9fVar4 = (vga4y9f) it4;
                            if (!vga4y9fVar4.QVd7WzeM) {
                                break;
                            } else {
                                float nextInt3 = (vga4y9fVar4.nextInt() * 3.1415927f) / 8.0f;
                                double d = nextInt3;
                                long floatToRawIntBits = (Float.floatToRawIntBits((float) Math.cos(d)) << 32) | (Float.floatToRawIntBits((float) Math.sin(d)) & 4294967295L);
                                GH189hEdB.rGxYDgGQl(gH189hEdB2, j, GXIrryl0.pCMOplmOO(K54fJgGL, GXIrryl0.ADIKda(floatToRawIntBits, whjgU * 0.15f)), GXIrryl0.pCMOplmOO(K54fJgGL, GXIrryl0.ADIKda(floatToRawIntBits, ((i2 == i3 || i2 == 10) ? (((r3 * 7) % 9) / 16.0f) + 0.45f : f) * whjgU)), gH189hEdB2.JYycKj(f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                K54fJgGL = K54fJgGL;
                                i3 = 7;
                                f = 1.0f;
                            }
                        }
                        break;
                    case 9:
                        OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
                        Iterator it5 = new yLL1s(0, 7, 1).iterator();
                        while (true) {
                            vga4y9f vga4y9fVar5 = (vga4y9f) it5;
                            if (!vga4y9fVar5.QVd7WzeM) {
                                f6rOkeW2.UgSSdblux();
                                GH189hEdB.vw9q9qHLp(gH189hEdB2, f6rOkeW2, j, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                break;
                            } else {
                                int nextInt4 = vga4y9fVar5.nextInt();
                                float cos2 = (float) Math.cos((nextInt4 * 3.1415927f) / 4.0f);
                                long pCMOplmOO2 = GXIrryl0.pCMOplmOO(K54fJgGL, GXIrryl0.ADIKda(GXIrryl0.ADIKda((Float.floatToRawIntBits((float) Math.sin(UI_r6)) & 4294967295L) | (Float.floatToRawIntBits(cos2) << 32), whjgU), nextInt4 % 2 == 0 ? 1.0f : 0.18f));
                                if (nextInt4 == 0) {
                                    f6rOkeW2.AAWjF6fH(Float.intBitsToFloat((int) (pCMOplmOO2 >> 32)), Float.intBitsToFloat((int) (pCMOplmOO2 & 4294967295L)));
                                } else {
                                    f6rOkeW2.ADIKda(Float.intBitsToFloat((int) (pCMOplmOO2 >> 32)), Float.intBitsToFloat((int) (pCMOplmOO2 & 4294967295L)));
                                }
                            }
                        }
                    case 12:
                        OEaAD f6rOkeW3 = Z4fwu.f6rOkeW();
                        Iterator it6 = new yLL1s(0, 64, 1).iterator();
                        while (true) {
                            vga4y9f vga4y9fVar6 = (vga4y9f) it6;
                            if (!vga4y9fVar6.QVd7WzeM) {
                                f6rOkeW3.UgSSdblux();
                                GH189hEdB.vw9q9qHLp(gH189hEdB2, f6rOkeW3, j, TimelineKeyframeEngine.ezDzCv6, rt0wcs, 52);
                                break;
                            } else {
                                int nextInt5 = vga4y9fVar6.nextInt();
                                long j3 = j;
                                float cos3 = (float) Math.cos((nextInt5 * 3.1415927f) / 32.0f);
                                Iterator it7 = it6;
                                long pCMOplmOO3 = GXIrryl0.pCMOplmOO(K54fJgGL, GXIrryl0.ADIKda(GXIrryl0.ADIKda((Float.floatToRawIntBits((float) Math.sin(r11)) & 4294967295L) | (Float.floatToRawIntBits(cos3) << 32), whjgU), (((float) Math.sin(UI_r6 * 5.0f)) * 0.2f) + 0.75f));
                                if (nextInt5 == 0) {
                                    f6rOkeW3.AAWjF6fH(Float.intBitsToFloat((int) (pCMOplmOO3 >> 32)), Float.intBitsToFloat((int) (pCMOplmOO3 & 4294967295L)));
                                } else {
                                    f6rOkeW3.ADIKda(Float.intBitsToFloat((int) (pCMOplmOO3 >> 32)), Float.intBitsToFloat((int) (pCMOplmOO3 & 4294967295L)));
                                }
                                it6 = it7;
                                j = j3;
                            }
                        }
                }
                break;
        }
        return rHta768t;
    }
}
