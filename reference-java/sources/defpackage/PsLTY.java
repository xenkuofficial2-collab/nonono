package defpackage;

/* loaded from: classes.dex */
public final class PsLTY extends ml5g8EE implements GDlMcAC {
    public /* synthetic */ XaeDjnlqw AAWjF6fH;
    public int ADIKda;
    public final /* synthetic */ MDnhcUMvd ETXmI;
    public final /* synthetic */ bcOBOeMNL LyrUgTu;
    public /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ long yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PsLTY(MDnhcUMvd mDnhcUMvd, long j, bcOBOeMNL bcoboemnl, Skjdi skjdi) {
        super(3, skjdi);
        this.ETXmI = mDnhcUMvd;
        this.yzolvGg = j;
        this.LyrUgTu = bcoboemnl;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ce  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        int i3;
        int i4;
        XaeDjnlqw xaeDjnlqw = this.AAWjF6fH;
        long j = this.QVd7WzeM;
        int i5 = this.ADIKda;
        int i6 = 1;
        if (i5 == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            xaeDjnlqw.getClass();
            MDnhcUMvd mDnhcUMvd = this.ETXmI;
            if (j <= mDnhcUMvd.ul9uLJUM) {
                i = 1;
            } else {
                mDnhcUMvd.HFMOOd6dn++;
                XaeDjnlqw xaeDjnlqw2 = mDnhcUMvd.whjgU;
                if (xaeDjnlqw2 != null) {
                    float f = mDnhcUMvd.f6rOkeW;
                    int i7 = xaeDjnlqw2.f6rOkeW;
                    if (i7 == xaeDjnlqw.f6rOkeW && (i3 = xaeDjnlqw2.whjgU) == xaeDjnlqw.whjgU && (i4 = i7 * i3) != 0) {
                        float max = Math.max(3.0f, f * 3.0f);
                        long j2 = 0;
                        int Ads_i8 = 0;
                        int UI_i9 = 0;
                        while (Ads_i8 < i4) {
                            int i10 = i6;
                            int i11 = xaeDjnlqw2.ezDzCv6[Ads_i8];
                            int i12 = xaeDjnlqw.ezDzCv6[Ads_i8];
                            XaeDjnlqw xaeDjnlqw3 = xaeDjnlqw2;
                            int abs = Math.abs(((i11 >> 16) & 255) - ((i12 >> 16) & 255));
                            int abs2 = Math.abs(((i11 >> 8) & 255) - ((i12 >> 8) & 255));
                            int abs3 = Math.abs((i11 & 255) - (i12 & 255));
                            float f2 = max;
                            j2 += abs + abs2 + abs3;
                            if (Math.max(abs, Math.max(abs2, abs3)) > f2) {
                                UI_i9++;
                            }
                            Ads_i8++;
                            i6 = i10;
                            xaeDjnlqw2 = xaeDjnlqw3;
                            max = f2;
                        }
                        i = i6;
                        double d = i4;
                        if (j2 / (3.0d * d) <= f && UI_i9 / d <= 0.01d) {
                            mDnhcUMvd.l844Z++;
                            mDnhcUMvd.ul9uLJUM = j;
                        }
                        i2 = mDnhcUMvd.l844Z;
                        if (i2 > 0) {
                            mDnhcUMvd.UgSSdblux.add(new DEqnt(mDnhcUMvd.ezDzCv6, mDnhcUMvd.ul9uLJUM, i2));
                        }
                        mDnhcUMvd.l844Z = 0;
                        mDnhcUMvd.whjgU = xaeDjnlqw;
                        mDnhcUMvd.ezDzCv6 = j;
                        mDnhcUMvd.ul9uLJUM = j;
                    }
                }
                i = 1;
                i2 = mDnhcUMvd.l844Z;
                if (i2 > 0) {
                }
                mDnhcUMvd.l844Z = 0;
                mDnhcUMvd.whjgU = xaeDjnlqw;
                mDnhcUMvd.ezDzCv6 = j;
                mDnhcUMvd.ul9uLJUM = j;
            }
            if (mDnhcUMvd.HFMOOd6dn % 30 == 0) {
                NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                qjhlQy0 qjhlqy0 = K7AczM5.f6rOkeW;
                o887k o887kVar = new o887k(j, this.yzolvGg, this.LyrUgTu, (Skjdi) null);
                this.AAWjF6fH = null;
                this.QVd7WzeM = j;
                this.ADIKda = i;
                Object K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(qjhlqy0, o887kVar, this);
                cHVQD chvqd = cHVQD.ADIKda;
                if (K54fJgGL == chvqd) {
                    return chvqd;
                }
            }
        } else {
            if (i5 != 1) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
        }
        return RHta768t.f6rOkeW;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        long longValue = ((Number) obj2).longValue();
        long j = this.yzolvGg;
        bcOBOeMNL bcoboemnl = this.LyrUgTu;
        PsLTY psLTY = new PsLTY(this.ETXmI, j, bcoboemnl, (Skjdi) obj3);
        psLTY.AAWjF6fH = (XaeDjnlqw) obj;
        psLTY.QVd7WzeM = longValue;
        return psLTY.invokeSuspend(RHta768t.f6rOkeW);
    }
}
