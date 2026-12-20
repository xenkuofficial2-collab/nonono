package defpackage;

import androidx.compose.ui.layout.MediaCodec_X5PRUel;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_y41L4cZ2L implements BrWb7v {
    public final CpvQWUjo8 f6rOkeW;
    public final float whjgU;

    public PoseTrack_y41L4cZ2L(CpvQWUjo8 cpvQWUjo8, float f) {
        this.f6rOkeW = cpvQWUjo8;
        this.whjgU = f;
    }

    @Override // defpackage.BrWb7v
    public final int ADIKda(g31EN g31en, List list, int i) {
        Integer valueOf;
        int tbvUv = g31en.tbvUv(this.whjgU);
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((udNi3OR) list.get(0)).ABtCvv(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((udNi3OR) list.get(i2)).ABtCvv(i));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return Math.max(tbvUv, valueOf != null ? valueOf.intValue() : 0);
    }

    @Override // defpackage.BrWb7v
    public final int HFMOOd6dn(g31EN g31en, List list, int i) {
        Integer valueOf;
        int tbvUv = g31en.tbvUv(this.whjgU);
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((udNi3OR) list.get(0)).ezDzCv6(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((udNi3OR) list.get(i2)).ezDzCv6(i));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return Math.max(tbvUv, valueOf != null ? valueOf.intValue() : 0);
    }

    @Override // defpackage.BrWb7v
    public final int f6rOkeW(g31EN g31en, List list, int i) {
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += ((udNi3OR) list.get(i3)).qLct9R1Ik(i);
        }
        return i2;
    }

    @Override // defpackage.BrWb7v
    public final int l844Z(g31EN g31en, List list, int i) {
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += ((udNi3OR) list.get(i3)).VqSO4Lt(i);
        }
        return i2;
    }

    @Override // defpackage.BrWb7v
    public final KxXy8CJtq ul9uLJUM(final FcxfHPJn fcxfHPJn, List list, final long j) {
        int pCMOplmOO;
        final PoseTrack_y41L4cZ2L y41l4cz2l = this;
        int size = list.size();
        final int i = 0;
        int i2 = 0;
        while (i2 < size) {
            udNi3OR udni3or = (udNi3OR) list.get(i2);
            if (EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW(udni3or), "navigationIcon")) {
                final uOT3x3828 efpUr = udni3or.efpUr(uj7tU9.f6rOkeW(j, 0, 0, 0, 0, 14));
                int size2 = list.size();
                int i3 = 0;
                while (i3 < size2) {
                    udNi3OR udni3or2 = (udNi3OR) list.get(i3);
                    if (EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW(udni3or2), "actionIcons")) {
                        final uOT3x3828 efpUr2 = udni3or2.efpUr(uj7tU9.f6rOkeW(j, 0, 0, 0, 0, 14));
                        if (uj7tU9.pCMOplmOO(j) == Integer.MAX_VALUE) {
                            pCMOplmOO = uj7tU9.pCMOplmOO(j);
                        } else {
                            pCMOplmOO = (uj7tU9.pCMOplmOO(j) - efpUr.ADIKda) - efpUr2.ADIKda;
                            if (pCMOplmOO < 0) {
                                pCMOplmOO = 0;
                            }
                        }
                        int i4 = pCMOplmOO;
                        int size3 = list.size();
                        int i5 = 0;
                        while (i5 < size3) {
                            udNi3OR udni3or3 = (udNi3OR) list.get(i5);
                            if (EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW(udni3or3), "title")) {
                                final uOT3x3828 efpUr3 = udni3or3.efpUr(uj7tU9.f6rOkeW(j, 0, i4, 0, 0, 12));
                                tJZwnV tjzwnv = VtHoK9i.whjgU;
                                int vm8bbaTX = efpUr3.vm8bbaTX(tjzwnv) != Integer.MIN_VALUE ? efpUr3.vm8bbaTX(tjzwnv) : 0;
                                float f6rOkeW = y41l4cz2l.f6rOkeW.f6rOkeW();
                                int JYycKj = Float.isNaN(f6rOkeW) ? 0 : ModelVideoImportPipeline.JYycKj(f6rOkeW);
                                final int max = Math.max(fcxfHPJn.tbvUv(y41l4cz2l.whjgU), efpUr3.AAWjF6fH);
                                if (uj7tU9.HFMOOd6dn(j) == Integer.MAX_VALUE) {
                                    i = max;
                                } else {
                                    int i6 = JYycKj + max;
                                    if (i6 >= 0) {
                                        i = i6;
                                    }
                                }
                                final int i7 = vm8bbaTX;
                                return fcxfHPJn.Kw4VCW3(uj7tU9.pCMOplmOO(j), i, LQieKsISC.ADIKda, new dLG4I(i, efpUr3, efpUr2, j, fcxfHPJn, y41l4cz2l, i7, max) { // from class: p3qvP
                                    public final /* synthetic */ int AAWjF6fH;
                                    public final /* synthetic */ uOT3x3828 ETXmI;
                                    public final /* synthetic */ FcxfHPJn LyrUgTu;
                                    public final /* synthetic */ uOT3x3828 QVd7WzeM;
                                    public final /* synthetic */ long yzolvGg;

                                    @Override // defpackage.dLG4I
                                    public final Object invoke(Object obj) {
                                        int pCMOplmOO2;
                                        z8QOJ z8qoj = (z8QOJ) obj;
                                        uOT3x3828 uot3x3828 = uOT3x3828.this;
                                        int Ads_i8 = uot3x3828.AAWjF6fH;
                                        int UI_i9 = this.AAWjF6fH;
                                        z8QOJ.ETXmI(z8qoj, uot3x3828, 0, (UI_i9 - Ads_i8) / 2);
                                        int max2 = Math.max(this.LyrUgTu.tbvUv(PoseTrack_Ir5T3y1.ezDzCv6), uot3x3828.ADIKda);
                                        uOT3x3828 uot3x38282 = this.ETXmI;
                                        int i10 = uot3x38282.ADIKda;
                                        uOT3x3828 uot3x38283 = this.QVd7WzeM;
                                        int i11 = uot3x38283.ADIKda;
                                        long j2 = this.yzolvGg;
                                        int round = Math.round((1.0f + TimelineKeyframeEngine.ezDzCv6) * ((uj7tU9.pCMOplmOO(j2) - i11) / 2.0f));
                                        if (round >= max2) {
                                            if (uot3x38283.ADIKda + round > uj7tU9.pCMOplmOO(j2) - i10) {
                                                pCMOplmOO2 = (uj7tU9.pCMOplmOO(j2) - i10) - (uot3x38283.ADIKda + round);
                                            }
                                            z8QOJ.ETXmI(z8qoj, uot3x38283, round, (UI_i9 - uot3x38283.AAWjF6fH) / 2);
                                            z8QOJ.ETXmI(z8qoj, uot3x38282, uj7tU9.pCMOplmOO(j2) - uot3x38282.ADIKda, (UI_i9 - uot3x38282.AAWjF6fH) / 2);
                                            return RHta768t.f6rOkeW;
                                        }
                                        pCMOplmOO2 = max2 - round;
                                        round += pCMOplmOO2;
                                        z8QOJ.ETXmI(z8qoj, uot3x38283, round, (UI_i9 - uot3x38283.AAWjF6fH) / 2);
                                        z8QOJ.ETXmI(z8qoj, uot3x38282, uj7tU9.pCMOplmOO(j2) - uot3x38282.ADIKda, (UI_i9 - uot3x38282.AAWjF6fH) / 2);
                                        return RHta768t.f6rOkeW;
                                    }
                                });
                            }
                            i5++;
                            y41l4cz2l = this;
                        }
                        YoWW48r.whjgU("Collection contains Ads_no element matching the predicate.");
                        Analytics_xd5R7wH.AAWjF6fH();
                        return null;
                    }
                    i3++;
                    y41l4cz2l = this;
                }
                YoWW48r.whjgU("Collection contains Ads_no element matching the predicate.");
                Analytics_xd5R7wH.AAWjF6fH();
                return null;
            }
            i2++;
            y41l4cz2l = this;
        }
        YoWW48r.whjgU("Collection contains Ads_no element matching the predicate.");
        Analytics_xd5R7wH.AAWjF6fH();
        return null;
    }
}
