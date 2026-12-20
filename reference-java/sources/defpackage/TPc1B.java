package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class TPc1B {
    public int ADIKda;
    public final ArrayList HFMOOd6dn;
    public int UgSSdblux;
    public int ezDzCv6;
    public final P5zpAoD f6rOkeW;
    public int l844Z;
    public List pCMOplmOO;
    public int ul9uLJUM;
    public final ArrayList whjgU;

    public TPc1B(P5zpAoD p5zpAoD) {
        this.f6rOkeW = p5zpAoD;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FwY7d(0, 0));
        this.whjgU = arrayList;
        this.UgSSdblux = -1;
        this.HFMOOd6dn = new ArrayList();
        this.pCMOplmOO = iSrlW8ZYG.ADIKda;
    }

    public final int ezDzCv6(int i) {
        int i2;
        if (ul9uLJUM() <= 0) {
            return 0;
        }
        if (i >= ul9uLJUM()) {
            DpV6Uo.f6rOkeW("ItemIndex > total count");
        }
        if (!this.f6rOkeW.qLct9R1Ik) {
            return i / this.ADIKda;
        }
        ArrayList arrayList = this.whjgU;
        int size = arrayList.size();
        oq9Xze3p.A05T2PMh(arrayList.size(), size);
        int i3 = size - 1;
        int i4 = 0;
        while (true) {
            if (i4 > i3) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + i3) >>> 1;
            int i5 = ((FwY7d) arrayList.get(i2)).f6rOkeW - i;
            if (i5 >= 0) {
                if (i5 <= 0) {
                    break;
                }
                i3 = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        if (i2 < 0) {
            i2 = (-i2) - 2;
        }
        int f6rOkeW = f6rOkeW() * i2;
        int i6 = ((FwY7d) arrayList.get(i2)).f6rOkeW;
        if (i6 > i) {
            DpV6Uo.f6rOkeW("currentItemIndex > itemIndex");
        }
        int i7 = 0;
        while (i6 < i) {
            int Ads_i8 = i6 + 1;
            int l844Z = l844Z(i6);
            i7 += l844Z;
            int UI_i9 = this.ADIKda;
            if (i7 >= UI_i9) {
                if (i7 == UI_i9) {
                    f6rOkeW++;
                    i7 = 0;
                } else {
                    f6rOkeW++;
                    i7 = l844Z;
                }
            }
            if (f6rOkeW % f6rOkeW() == 0 && f6rOkeW / f6rOkeW() >= arrayList.size()) {
                arrayList.add(new FwY7d(Ads_i8 - (i7 > 0 ? 1 : 0), 0));
            }
            i6 = Ads_i8;
        }
        return l844Z(i) + i7 > this.ADIKda ? f6rOkeW + 1 : f6rOkeW;
    }

    public final int f6rOkeW() {
        return ((int) Math.sqrt((ul9uLJUM() * 1.0d) / this.ADIKda)) + 1;
    }

    public final int l844Z(int i) {
        sBm022Ky.whjgU = this.ADIKda;
        zN406eJ0 LyrUgTu = this.f6rOkeW.VqSO4Lt.LyrUgTu(i);
        int i2 = i - LyrUgTu.f6rOkeW;
        return (int) ((ry6iyxaGG) ((tJKEEMBA) LyrUgTu.ezDzCv6).whjgU.invoke(sBm022Ky.f6rOkeW, Integer.valueOf(i2))).f6rOkeW;
    }

    public final int ul9uLJUM() {
        return this.f6rOkeW.VqSO4Lt.AAWjF6fH;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x009d, code lost:
    
        if (r9 < r7) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Q87EWmj whjgU(int i) {
        int i2;
        int i3;
        int i4;
        List list;
        boolean Ads_z = true;
        if (!this.f6rOkeW.qLct9R1Ik) {
            int i5 = this.ADIKda;
            int i6 = i * i5;
            int ul9uLJUM = ul9uLJUM() - i6;
            if (i5 > ul9uLJUM) {
                i5 = ul9uLJUM;
            }
            if (i5 < 0) {
                i5 = 0;
            }
            if (i5 == this.pCMOplmOO.size()) {
                list = this.pCMOplmOO;
            } else {
                ArrayList arrayList = new ArrayList(i5);
                for (int i7 = 0; i7 < i5; i7++) {
                    arrayList.add(new ry6iyxaGG(EffectDef_s4.K9OlLG(1)));
                }
                this.pCMOplmOO = arrayList;
                list = arrayList;
            }
            return new Q87EWmj(list, i6);
        }
        int f6rOkeW = i / f6rOkeW();
        ArrayList arrayList2 = this.whjgU;
        int min = Math.min(f6rOkeW, arrayList2.size() - 1);
        int f6rOkeW2 = f6rOkeW() * min;
        int Ads_i8 = ((FwY7d) arrayList2.get(min)).f6rOkeW;
        int UI_i9 = ((FwY7d) arrayList2.get(min)).whjgU;
        int i10 = this.ezDzCv6;
        ArrayList arrayList3 = this.HFMOOd6dn;
        if (f6rOkeW2 <= i10 && i10 <= i) {
            Ads_i8 = this.ul9uLJUM;
            UI_i9 = this.l844Z;
            f6rOkeW2 = i10;
        } else if (min == this.UgSSdblux && (i2 = i - f6rOkeW2) < arrayList3.size()) {
            Ads_i8 = ((Number) arrayList3.get(i2)).intValue();
            f6rOkeW2 = i;
            UI_i9 = 0;
        }
        if (f6rOkeW2 % f6rOkeW() == 0) {
            int f6rOkeW3 = f6rOkeW();
            int i11 = i - f6rOkeW2;
            if (2 <= i11) {
            }
        }
        Ads_z = false;
        if (Ads_z) {
            this.UgSSdblux = min;
            arrayList3.clear();
        }
        if (f6rOkeW2 > i) {
            DpV6Uo.ezDzCv6("currentLine (" + f6rOkeW2 + ") > lineIndex (" + i + ')');
        }
        while (f6rOkeW2 < i && Ads_i8 < ul9uLJUM()) {
            if (Ads_z) {
                arrayList3.add(Integer.valueOf(Ads_i8));
            }
            int i12 = 0;
            while (i12 < this.ADIKda && Ads_i8 < ul9uLJUM()) {
                if (UI_i9 == 0) {
                    i4 = UI_i9;
                    UI_i9 = l844Z(Ads_i8);
                } else {
                    i4 = 0;
                }
                i12 += UI_i9;
                if (i12 > this.ADIKda) {
                    break;
                }
                Ads_i8++;
                UI_i9 = i4;
            }
            f6rOkeW2++;
            if (f6rOkeW2 % f6rOkeW() == 0 && Ads_i8 < ul9uLJUM()) {
                if (arrayList2.size() != f6rOkeW2 / f6rOkeW()) {
                    DpV6Uo.ezDzCv6("invalid starting point");
                }
                arrayList2.add(new FwY7d(Ads_i8, UI_i9));
            }
        }
        this.ezDzCv6 = i;
        this.ul9uLJUM = Ads_i8;
        this.l844Z = UI_i9;
        ArrayList arrayList4 = new ArrayList();
        int i13 = 0;
        int i14 = Ads_i8;
        while (i13 < this.ADIKda && i14 < ul9uLJUM()) {
            if (UI_i9 == 0) {
                int i15 = UI_i9;
                UI_i9 = l844Z(i14);
                i3 = i15;
            } else {
                i3 = 0;
            }
            i13 += UI_i9;
            if (i13 > this.ADIKda) {
                break;
            }
            i14++;
            arrayList4.add(new ry6iyxaGG(EffectDef_s4.K9OlLG(UI_i9)));
            UI_i9 = i3;
        }
        return new Q87EWmj(arrayList4, Ads_i8);
    }
}
