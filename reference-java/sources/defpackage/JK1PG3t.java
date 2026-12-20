package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class JK1PG3t extends XKP1i implements HZG6iE9 {
    public Object AAWjF6fH;
    public int ETXmI;
    public final /* synthetic */ int K9OlLG;
    public int LyrUgTu;
    public Iterator QVd7WzeM;
    public final /* synthetic */ int VqSO4Lt;
    public final /* synthetic */ Iterator qLct9R1Ik;
    public /* synthetic */ Object wZgCypW;
    public int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public JK1PG3t(int i, int i2, Iterator it, Skjdi skjdi) {
        super(2, skjdi);
        this.K9OlLG = i;
        this.VqSO4Lt = i2;
        this.qLct9R1Ik = it;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        JK1PG3t jK1PG3t = new JK1PG3t(this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, skjdi);
        jK1PG3t.wZgCypW = obj;
        return jK1PG3t;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((JK1PG3t) create((ju7kUcQ) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b0  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        int i3;
        Iterator it;
        YrU2m yrU2m;
        ArrayList arrayList;
        int i4;
        Iterator it2;
        int i5;
        int i6;
        YrU2m yrU2m2;
        boolean Ads_z;
        ju7kUcQ ju7kucq = (ju7kUcQ) this.wZgCypW;
        int i7 = this.LyrUgTu;
        int Ads_i8 = this.VqSO4Lt;
        boolean z2 = true;
        int UI_i9 = this.K9OlLG;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i7 == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            int i10 = UI_i9 <= 1024 ? UI_i9 : 1024;
            i = Ads_i8 - UI_i9;
            Iterator it3 = this.qLct9R1Ik;
            if (i >= 0) {
                arrayList = new ArrayList(i10);
                i4 = i10;
                it2 = it3;
                i5 = 0;
                while (it2.hasNext()) {
                }
                if (!arrayList.isEmpty()) {
                }
            } else {
                YrU2m yrU2m3 = new YrU2m(new Object[i10], 0);
                i2 = i10;
                i3 = i;
                it = it3;
                yrU2m = yrU2m3;
                while (true) {
                    int i11 = yrU2m.AAWjF6fH;
                    Object[] objArr = yrU2m.ADIKda;
                    if (it.hasNext()) {
                    }
                    z2 = Ads_z;
                }
            }
        } else if (i7 != 1) {
            if (i7 == 2) {
            } else if (i7 == 3) {
                i3 = this.yzolvGg;
                i2 = this.ETXmI;
                it = this.QVd7WzeM;
                yrU2m = (YrU2m) this.AAWjF6fH;
                UI_s6jImW7A.rGxYDgGQl(obj);
                yrU2m.UgSSdblux(Ads_i8);
                while (true) {
                    int i112 = yrU2m.AAWjF6fH;
                    Object[] objArr2 = yrU2m.ADIKda;
                    if (it.hasNext()) {
                        i6 = i2;
                        yrU2m2 = yrU2m;
                        break;
                    }
                    Object next = it.next();
                    Ads_z = z2;
                    if (yrU2m.l844Z() == i112) {
                        Analytics_xd5R7wH.UgSSdblux("ring buffer Net_is full");
                        return null;
                    }
                    int i12 = yrU2m.QVd7WzeM;
                    int i13 = yrU2m.ETXmI;
                    objArr2[(i12 + i13) % i112] = next;
                    yrU2m.ETXmI = i13 + 1;
                    if (yrU2m.l844Z() == i112) {
                        if (yrU2m.ETXmI >= UI_i9) {
                            ArrayList arrayList2 = new ArrayList(yrU2m);
                            this.wZgCypW = ju7kucq;
                            this.AAWjF6fH = yrU2m;
                            this.QVd7WzeM = it;
                            this.ETXmI = i2;
                            this.yzolvGg = i3;
                            this.LyrUgTu = 3;
                            ju7kucq.whjgU(this, arrayList2);
                            return chvqd;
                        }
                        int i14 = i112 + (i112 >> 1) + 1;
                        if (i14 > UI_i9) {
                            i14 = UI_i9;
                        }
                        yrU2m = new YrU2m(yrU2m.QVd7WzeM == 0 ? Arrays.copyOf(objArr2, i14) : yrU2m.toArray(new Object[i14]), yrU2m.ETXmI);
                    }
                    z2 = Ads_z;
                }
            } else if (i7 == 4) {
                i3 = this.yzolvGg;
                i6 = this.ETXmI;
                yrU2m2 = (YrU2m) this.AAWjF6fH;
                UI_s6jImW7A.rGxYDgGQl(obj);
                yrU2m2.UgSSdblux(Ads_i8);
                if (yrU2m2.ETXmI > Ads_i8) {
                    ArrayList arrayList3 = new ArrayList(yrU2m2);
                    this.wZgCypW = ju7kucq;
                    this.AAWjF6fH = yrU2m2;
                    this.QVd7WzeM = null;
                    this.ETXmI = i6;
                    this.yzolvGg = i3;
                    this.LyrUgTu = 4;
                    ju7kucq.whjgU(this, arrayList3);
                    return chvqd;
                }
                if (!yrU2m2.isEmpty()) {
                    this.wZgCypW = null;
                    this.AAWjF6fH = null;
                    this.QVd7WzeM = null;
                    this.ETXmI = i6;
                    this.yzolvGg = i3;
                    this.LyrUgTu = 5;
                    ju7kucq.whjgU(this, yrU2m2);
                    return chvqd;
                }
            } else {
                if (i7 != 5) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
        } else {
            i5 = this.yzolvGg;
            i4 = this.ETXmI;
            it2 = this.QVd7WzeM;
            UI_s6jImW7A.rGxYDgGQl(obj);
            arrayList = new ArrayList(UI_i9);
            i = i5;
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (i5 > 0) {
                    i5--;
                } else {
                    arrayList.add(next2);
                    if (arrayList.size() == UI_i9) {
                        this.wZgCypW = ju7kucq;
                        this.AAWjF6fH = arrayList;
                        this.QVd7WzeM = it2;
                        this.ETXmI = i4;
                        this.yzolvGg = i;
                        this.LyrUgTu = 1;
                        ju7kucq.whjgU(this, arrayList);
                        return chvqd;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.wZgCypW = null;
                this.AAWjF6fH = null;
                this.QVd7WzeM = null;
                this.ETXmI = i4;
                this.yzolvGg = i;
                this.LyrUgTu = 2;
                ju7kucq.whjgU(this, arrayList);
                return chvqd;
            }
        }
        return RHta768t.f6rOkeW;
    }
}
