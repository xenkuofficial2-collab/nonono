package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class wN5Uvs implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ wN5Uvs(int i, Object obj, bcOBOeMNL bcoboemnl, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = i;
        this.QVd7WzeM = obj;
        this.ETXmI = bcoboemnl;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        CNz0M cNz0M;
        CNz0M cNz0M2;
        int i;
        boolean Ads_z;
        int i2 = this.ADIKda;
        int i3 = 0;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i4 = this.AAWjF6fH;
        Object obj2 = this.ETXmI;
        Object obj3 = this.QVd7WzeM;
        switch (i2) {
            case 0:
                ((dLG4I) obj3).invoke(Float.valueOf((((DataModel_xFIPftT) obj2).ADIKda + ((Float) obj).floatValue()) / Math.max(1, i4)));
                break;
            case 1:
                d1j8kzvbl d1j8kzvblVar = (d1j8kzvbl) obj3;
                MnV6U717 mnV6U717 = (MnV6U717) obj2;
                CNz0M cNz0M3 = (CNz0M) obj;
                if (d1j8kzvblVar.l844Z == i4 && EffectDef_kpF3wsvz.efpUr(mnV6U717, d1j8kzvblVar.UgSSdblux) && (cNz0M3 instanceof PoseTrack_tjtcvTYgF)) {
                    long[] jArr = mnV6U717.f6rOkeW;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i6 = 8;
                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                int Ads_i8 = i3;
                                while (Ads_i8 < i7) {
                                    if ((255 & j) < 128) {
                                        int UI_i9 = (i5 << 3) + Ads_i8;
                                        Object obj4 = mnV6U717.whjgU[UI_i9];
                                        boolean z2 = mnV6U717.ezDzCv6[UI_i9] != i4;
                                        if (z2) {
                                            i = i6;
                                            PoseTrack_tjtcvTYgF tjtcvtygf = (PoseTrack_tjtcvTYgF) cNz0M3;
                                            cNz0M2 = cNz0M3;
                                            J0ipPBO j0ipPBO = tjtcvtygf.wZgCypW;
                                            UI_s6jImW7A.K9OlLG(j0ipPBO, obj4, d1j8kzvblVar);
                                            Ads_z = z2;
                                            if (obj4 instanceof RYpepIW) {
                                                RYpepIW rYpepIW = (RYpepIW) obj4;
                                                if (!j0ipPBO.ezDzCv6(rYpepIW)) {
                                                    UI_s6jImW7A.VqSO4Lt(tjtcvtygf.qLct9R1Ik, rYpepIW);
                                                }
                                                J0ipPBO j0ipPBO2 = d1j8kzvblVar.HFMOOd6dn;
                                                if (j0ipPBO2 != null) {
                                                    j0ipPBO2.QVd7WzeM(obj4);
                                                }
                                            }
                                        } else {
                                            cNz0M2 = cNz0M3;
                                            Ads_z = z2;
                                            i = i6;
                                        }
                                        if (Ads_z) {
                                            mnV6U717.HFMOOd6dn(UI_i9);
                                        }
                                    } else {
                                        cNz0M2 = cNz0M3;
                                        i = i6;
                                    }
                                    j >>= i;
                                    Ads_i8++;
                                    i6 = i;
                                    cNz0M3 = cNz0M2;
                                }
                                cNz0M = cNz0M3;
                                if (i7 != i6) {
                                    break;
                                }
                            } else {
                                cNz0M = cNz0M3;
                            }
                            if (i5 == length) {
                                break;
                            } else {
                                i5++;
                                cNz0M3 = cNz0M;
                                i3 = 0;
                            }
                        }
                    }
                }
                break;
            case 2:
                ((DataModel_rDGEZzxE) obj3).ADIKda(i4);
                ((DataModel_j7erPF) obj2).ADIKda(TimelineKeyframeEngine.ezDzCv6);
                break;
            case 3:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj3;
                eNP8ABdjK enp8abdjk = (eNP8ABdjK) obj2;
                float floatValue = ((Float) obj).floatValue();
                eLs9D els9d = (eLs9D) bcoboemnl.getValue();
                ArrayList Dvw0y = BVWVeKmIb.Dvw0y(((eLs9D) bcoboemnl.getValue()).whjgU);
                a5hMyo a5hmyo = enp8abdjk.f6rOkeW;
                String str = enp8abdjk.whjgU;
                a5hmyo.getClass();
                Dvw0y.set(i4, new eNP8ABdjK(a5hmyo, str, floatValue));
                bcoboemnl.setValue(eLs9D.f6rOkeW(els9d, false, Dvw0y, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 29));
                break;
            case 4:
                uD8cVawc ud8cvawc = (uD8cVawc) obj3;
                uOT3x3828 uot3x3828 = (uOT3x3828) obj2;
                z8QOJ z8qoj = (z8QOJ) obj;
                int HFMOOd6dn = ud8cvawc.LjzdkTaiR.f6rOkeW.HFMOOd6dn();
                if (HFMOOd6dn < 0) {
                    HFMOOd6dn = 0;
                }
                if (HFMOOd6dn <= i4) {
                    i4 = HFMOOd6dn;
                }
                int i10 = -i4;
                boolean z3 = ud8cvawc.kYyJL6z;
                int i11 = z3 ? 0 : i10;
                if (!z3) {
                    i10 = 0;
                }
                z8qoj.ADIKda = true;
                z8QOJ.wZgCypW(z8qoj, uot3x3828, i11, i10);
                z8qoj.ADIKda = false;
                break;
            case 5:
                dLG4I dlg4i = (dLG4I) obj3;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj2;
                float floatValue2 = ((Float) obj).floatValue();
                float JYycKj = i4 <= 0 ? ModelVideoImportPipeline.JYycKj(floatValue2) : ModelVideoImportPipeline.JYycKj(floatValue2 * 10.0f) / 10.0f;
                if (JYycKj != ((Number) bcoboemnl2.getValue()).floatValue()) {
                    dlg4i.invoke(Float.valueOf(JYycKj));
                    break;
                }
                break;
            default:
                TB0KV tb0kv = (TB0KV) obj3;
                uOT3x3828 uot3x38282 = (uOT3x3828) obj2;
                z8QOJ z8qoj2 = (z8QOJ) obj;
                int i12 = tb0kv.whjgU;
                xPzoRE xpzore = tb0kv.f6rOkeW;
                sLCBS slcbs = tb0kv.ezDzCv6;
                Op8KtroR op8KtroR = (Op8KtroR) tb0kv.ul9uLJUM.f6rOkeW();
                xpzore.f6rOkeW(m2OfPOg7.ADIKda, EffectDef_GrA1D9F.ul9uLJUM(z8qoj2, i12, slcbs, op8KtroR != null ? op8KtroR.f6rOkeW : null, false, uot3x38282.ADIKda), i4, uot3x38282.AAWjF6fH);
                z8QOJ.ETXmI(z8qoj2, uot3x38282, 0, Math.round(-xpzore.f6rOkeW.HFMOOd6dn()));
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ wN5Uvs(Object obj, int i, Object obj2, int i2) {
        this.ADIKda = i2;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = i;
        this.ETXmI = obj2;
    }

    public /* synthetic */ wN5Uvs(Object obj, Object obj2, int i, int i2) {
        this.ADIKda = i2;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.AAWjF6fH = i;
    }
}
