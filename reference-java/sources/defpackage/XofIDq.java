package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class XofIDq implements OeH2scV0n {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ bcOBOeMNL ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ NVU1I76T LyrUgTu;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ long wZgCypW;
    public final /* synthetic */ bcOBOeMNL yzolvGg;

    public /* synthetic */ XofIDq(long j, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, NVU1I76T nvu1i76t, long j2, DataModel_cC6426 cc6426, bcOBOeMNL bcoboemnl4) {
        this.AAWjF6fH = j;
        this.QVd7WzeM = bcoboemnl;
        this.ETXmI = bcoboemnl2;
        this.yzolvGg = bcoboemnl3;
        this.LyrUgTu = nvu1i76t;
        this.wZgCypW = j2;
        this.K9OlLG = cc6426;
        this.VqSO4Lt = bcoboemnl4;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        long longValue;
        boolean Ads_z = true;
        switch (this.ADIKda) {
            case 0:
                rTBE8GKt rtbe8gkt = (rTBE8GKt) this.K9OlLG;
                NVU1I76T nvu1i76t = this.LyrUgTu;
                long j = this.AAWjF6fH;
                long j2 = this.wZgCypW;
                xIoW1C xiow1c = (xIoW1C) this.VqSO4Lt;
                bcOBOeMNL bcoboemnl = this.QVd7WzeM;
                bcOBOeMNL bcoboemnl2 = this.ETXmI;
                bcOBOeMNL bcoboemnl3 = this.yzolvGg;
                if (rtbe8gkt.ul9uLJUM()) {
                    rtbe8gkt.f6rOkeW();
                } else if (nvu1i76t.pCMOplmOO()) {
                    nvu1i76t.AAWjF6fH();
                } else {
                    Long l = (Long) bcoboemnl.getValue();
                    longValue = l != null ? l.longValue() : 0L;
                    Long l2 = (Long) bcoboemnl2.getValue();
                    if (l2 != null) {
                        j = l2.longValue();
                    }
                    long min = Math.min(longValue, j);
                    long max = Math.max(longValue, j);
                    if (max - min >= 1) {
                        boolean booleanValue = ((Boolean) bcoboemnl3.getValue()).booleanValue();
                        rtbe8gkt.HFMOOd6dn.ADIKda(xiow1c.ezDzCv6);
                        zeF5q zef5q = new zeF5q(min, booleanValue, nvu1i76t, j2);
                        int i = rtbe8gkt.pCMOplmOO + 1;
                        rtbe8gkt.pCMOplmOO = i;
                        rtbe8gkt.l844Z.setValue(null);
                        rtbe8gkt.ezDzCv6.ADIKda(TimelineKeyframeEngine.ezDzCv6);
                        CeyymnWu ceyymnWu = new CeyymnWu(i, rtbe8gkt, min, zef5q);
                        GLRender_qcMlACWN qcmlacwn = YsU7tp.f6rOkeW;
                        GLRender_qcMlACWN qcmlacwn2 = YsU7tp.f6rOkeW;
                        if (qcmlacwn2 == null) {
                            Ads_z = false;
                        } else {
                            Rpx5juwcg rpx5juwcg = YsU7tp.ul9uLJUM;
                            if (rpx5juwcg != null) {
                                GLRender_Yh9SB1 yh9SB1 = qcmlacwn2.wZgCypW;
                                yh9SB1.getClass();
                                if (yh9SB1.w1oFEcp8 == rpx5juwcg) {
                                    yh9SB1.w1oFEcp8 = null;
                                }
                                yh9SB1.ezDzCv6.ul9uLJUM();
                            }
                            DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                            Graphics_EP5YqZ eP5YqZ = new Graphics_EP5YqZ(eyVXRY, 23, ceyymnWu);
                            Rpx5juwcg rpx5juwcg2 = new Rpx5juwcg();
                            rpx5juwcg2.ADIKda = min;
                            rpx5juwcg2.AAWjF6fH = max;
                            rpx5juwcg2.QVd7WzeM = eP5YqZ;
                            eyVXRY.ADIKda = rpx5juwcg2;
                            YsU7tp.ul9uLJUM = rpx5juwcg2;
                            YsU7tp.l844Z = new wGMl1V(min, max);
                            GLRender_Yh9SB1 yh9SB12 = qcmlacwn2.wZgCypW;
                            yh9SB12.getClass();
                            yh9SB12.UhKhm3qDn = new wGMl1V(min, max);
                            yh9SB12.w1oFEcp8 = rpx5juwcg2;
                            yh9SB12.ezDzCv6.ul9uLJUM();
                        }
                        rtbe8gkt.whjgU.setValue(Boolean.valueOf(Ads_z));
                        if (!Ads_z) {
                            zef5q.invoke(Long.valueOf(max));
                        }
                    }
                }
                break;
            default:
                long j3 = this.AAWjF6fH;
                bcOBOeMNL bcoboemnl4 = this.QVd7WzeM;
                bcOBOeMNL bcoboemnl5 = this.ETXmI;
                bcOBOeMNL bcoboemnl6 = this.yzolvGg;
                NVU1I76T nvu1i76t2 = this.LyrUgTu;
                long j4 = this.wZgCypW;
                DataModel_cC6426 cc6426 = (DataModel_cC6426) this.K9OlLG;
                bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) this.VqSO4Lt;
                Long l3 = (Long) bcoboemnl4.getValue();
                longValue = l3 != null ? l3.longValue() : 0L;
                Long l4 = (Long) bcoboemnl5.getValue();
                if (l4 != null) {
                    j3 = l4.longValue();
                }
                long min2 = Math.min(longValue, j3);
                long max2 = Math.max(longValue, j3);
                A9Yhkhh4I a9Yhkhh4I = max2 - min2 >= 1 ? new A9Yhkhh4I(min2, max2) : null;
                if (a9Yhkhh4I != null) {
                    if (EffectDef_kpF3wsvz.efpUr((A9Yhkhh4I) bcoboemnl6.getValue(), a9Yhkhh4I)) {
                        bcoboemnl7.setValue(Boolean.valueOf(!((Boolean) bcoboemnl7.getValue()).booleanValue()));
                    } else {
                        Timeline_G5BExk.LukGpD(nvu1i76t2, j4, cc6426);
                        bcoboemnl6.setValue(a9Yhkhh4I);
                        bcoboemnl7.setValue(Boolean.TRUE);
                    }
                }
                break;
        }
        return RHta768t.f6rOkeW;
    }

    public /* synthetic */ XofIDq(rTBE8GKt rtbe8gkt, NVU1I76T nvu1i76t, long j, long j2, xIoW1C xiow1c, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3) {
        this.K9OlLG = rtbe8gkt;
        this.LyrUgTu = nvu1i76t;
        this.AAWjF6fH = j;
        this.wZgCypW = j2;
        this.VqSO4Lt = xiow1c;
        this.QVd7WzeM = bcoboemnl;
        this.ETXmI = bcoboemnl2;
        this.yzolvGg = bcoboemnl3;
    }
}
