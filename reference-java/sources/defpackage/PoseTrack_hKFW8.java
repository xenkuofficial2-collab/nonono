package defpackage;

import androidx.compose.ui.layout.MediaCodec_X5PRUel;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_hKFW8 implements BrWb7v {
    @Override // defpackage.BrWb7v
    public final int ADIKda(g31EN g31en, List list, int i) {
        Integer valueOf;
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
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.BrWb7v
    public final int HFMOOd6dn(g31EN g31en, List list, int i) {
        Integer valueOf;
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
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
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
    public final KxXy8CJtq ul9uLJUM(FcxfHPJn fcxfHPJn, List list, long j) {
        Object obj;
        Object obj2;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW((udNi3OR) obj), "leadingIcon")) {
                break;
            }
            i++;
        }
        udNi3OR udni3or = (udNi3OR) obj;
        final uOT3x3828 efpUr = udni3or != null ? udni3or.efpUr(uj7tU9.f6rOkeW(j, 0, 0, 0, 0, 10)) : null;
        int i2 = efpUr != null ? efpUr.ADIKda : 0;
        final int i3 = efpUr != null ? efpUr.AAWjF6fH : 0;
        int size2 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i4);
            if (EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW((udNi3OR) obj2), "trailingIcon")) {
                break;
            }
            i4++;
        }
        udNi3OR udni3or2 = (udNi3OR) obj2;
        final uOT3x3828 efpUr2 = udni3or2 != null ? udni3or2.efpUr(uj7tU9.f6rOkeW(j, 0, 0, 0, 0, 10)) : null;
        int i5 = efpUr2 != null ? efpUr2.ADIKda : 0;
        final int i6 = efpUr2 != null ? efpUr2.AAWjF6fH : 0;
        int size3 = list.size();
        int i7 = 0;
        while (i7 < size3) {
            udNi3OR udni3or3 = (udNi3OR) list.get(i7);
            if (EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW(udni3or3), "label")) {
                final uOT3x3828 efpUr3 = udni3or3.efpUr(WbezOwy.AAWjF6fH(-(i2 + i5), 0, 2, j));
                int Ads_i8 = efpUr3.ADIKda + i2 + i5;
                final int max = Math.max(i3, Math.max(efpUr3.AAWjF6fH, i6));
                final int UI_i9 = i2;
                return fcxfHPJn.Kw4VCW3(Ads_i8, max, LQieKsISC.ADIKda, new dLG4I() { // from class: NcI7fTnHI
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj3) {
                        z8QOJ z8qoj = (z8QOJ) obj3;
                        uOT3x3828 uot3x3828 = uOT3x3828.this;
                        int i10 = max;
                        if (uot3x3828 != null) {
                            z8QOJ.ETXmI(z8qoj, uot3x3828, 0, Math.round(((i10 - i3) / 2.0f) * 1.0f));
                        }
                        uOT3x3828 uot3x38282 = efpUr3;
                        int i11 = UI_i9;
                        z8QOJ.ETXmI(z8qoj, uot3x38282, i11, 0);
                        uOT3x3828 uot3x38283 = efpUr2;
                        if (uot3x38283 != null) {
                            z8QOJ.ETXmI(z8qoj, uot3x38283, i11 + uot3x38282.ADIKda, Math.round(((i10 - i6) / 2.0f) * 1.0f));
                        }
                        return RHta768t.f6rOkeW;
                    }
                });
            }
            i7++;
            efpUr = efpUr;
            i2 = i2;
        }
        YoWW48r.whjgU("Collection contains Ads_no element matching the predicate.");
        Analytics_xd5R7wH.AAWjF6fH();
        return null;
    }
}
