package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Billing_tJO1yKvz extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public Object ETXmI;
    public int QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Billing_tJO1yKvz(AssetMgmt_Yu0bm yu0bm, int i, trRDpaY trrdpay, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = yu0bm;
        this.QVd7WzeM = i;
        this.yzolvGg = trrdpay;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                return new Billing_tJO1yKvz((List) this.yzolvGg, skjdi);
            case 1:
                Billing_tJO1yKvz tjo1ykvz = new Billing_tJO1yKvz((PoseTrack_PGGFC5a1) this.yzolvGg, this.QVd7WzeM, skjdi);
                tjo1ykvz.ETXmI = obj;
                return tjo1ykvz;
            default:
                return new Billing_tJO1yKvz((AssetMgmt_Yu0bm) this.ETXmI, this.QVd7WzeM, (trRDpaY) this.yzolvGg, skjdi);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return ((Billing_tJO1yKvz) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 1:
                return ((Billing_tJO1yKvz) create((LFbKM) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            default:
                return ((Billing_tJO1yKvz) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
        }
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        int i;
        BillingSubscriptionManager zrEd35;
        int i2 = this.ADIKda;
        int i3 = 0;
        cHVQD chvqd = cHVQD.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.yzolvGg;
        switch (i2) {
            case 0:
                int i4 = this.QVd7WzeM;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            break;
                        } else {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            break;
                        }
                    } else {
                        i = this.AAWjF6fH;
                        it = (Iterator) this.ETXmI;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Iterable iterable = (List) obj2;
                    if (iterable == null) {
                        iterable = iSrlW8ZYG.ADIKda;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : iterable) {
                        if (((PxXg4w) obj3).f6rOkeW().contains("keyflow_pro")) {
                            arrayList.add(obj3);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj4 = arrayList.get(i5);
                        i5++;
                        PxXg4w pxXg4w = (PxXg4w) obj4;
                        BillingSubscriptionManager zrEd352 = BillingSubscriptionManager.f6rOkeW;
                        if (pxXg4w.whjgU() == 1) {
                            xTCUf4aI xtcuf4ai = v4DeuRv.f6rOkeW;
                            String str = pxXg4w.f6rOkeW;
                            str.getClass();
                            String str2 = pxXg4w.whjgU;
                            str2.getClass();
                            if (v4DeuRv.f6rOkeW(str, str2)) {
                                arrayList2.add(obj4);
                            }
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                Object obj5 = arrayList.get(i6);
                                i6++;
                                if (((PxXg4w) obj5).whjgU() == 2) {
                                    bW8tfPp bw8tfpp = BillingSubscriptionManager.ADIKda;
                                    Boolean bool = Boolean.TRUE;
                                    bw8tfpp.getClass();
                                    bw8tfpp.AAWjF6fH(null, bool);
                                    BillingSubscriptionManager.yzolvGg.VqSO4Lt(CJIR3A.f6rOkeW);
                                    zrEd35 = BillingSubscriptionManager.f6rOkeW;
                                    this.ETXmI = null;
                                    this.QVd7WzeM = 2;
                                    if (zrEd35.l844Z(this) == chvqd) {
                                    }
                                }
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size3 = arrayList.size();
                            while (true) {
                                if (i3 < size3) {
                                    Object obj6 = arrayList.get(i3);
                                    i3++;
                                    BillingSubscriptionManager zrEd353 = BillingSubscriptionManager.f6rOkeW;
                                    if (((PxXg4w) obj6).whjgU() == 1) {
                                        BillingSubscriptionManager.yzolvGg.VqSO4Lt(new shvNfoec(6));
                                    }
                                }
                            }
                        }
                        zrEd35 = BillingSubscriptionManager.f6rOkeW;
                        this.ETXmI = null;
                        this.QVd7WzeM = 2;
                        if (zrEd35.l844Z(this) == chvqd) {
                        }
                    } else {
                        bW8tfPp bw8tfpp2 = nz7Qygf.f6rOkeW;
                        BillingSubscriptionManager zrEd354 = BillingSubscriptionManager.f6rOkeW;
                        nz7Qygf.ul9uLJUM(BillingSubscriptionManager.ezDzCv6(arrayList2));
                        bW8tfPp bw8tfpp3 = BillingSubscriptionManager.ADIKda;
                        Boolean bool2 = Boolean.FALSE;
                        bw8tfpp3.getClass();
                        bw8tfpp3.AAWjF6fH(null, bool2);
                        ArrayList arrayList3 = new ArrayList();
                        int size4 = arrayList2.size();
                        int i7 = 0;
                        while (i7 < size4) {
                            Object obj7 = arrayList2.get(i7);
                            i7++;
                            if (!((PxXg4w) obj7).ezDzCv6.optBoolean("acknowledged", true)) {
                                arrayList3.add(obj7);
                            }
                        }
                        it = arrayList3.iterator();
                        i = 0;
                    }
                }
                while (it.hasNext()) {
                    PxXg4w pxXg4w2 = (PxXg4w) it.next();
                    BillingSubscriptionManager zrEd355 = BillingSubscriptionManager.f6rOkeW;
                    this.ETXmI = it;
                    this.AAWjF6fH = i;
                    this.QVd7WzeM = 1;
                    if (zrEd355.whjgU(pxXg4w2, this) == chvqd) {
                        break;
                    }
                }
                BillingSubscriptionManager.yzolvGg.VqSO4Lt(NwOykyBI.f6rOkeW);
                zrEd35 = BillingSubscriptionManager.f6rOkeW;
                this.ETXmI = null;
                this.QVd7WzeM = 2;
                if (zrEd35.l844Z(this) == chvqd) {
                }
                break;
            case 1:
                int Ads_i8 = this.AAWjF6fH;
                if (Ads_i8 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    PoseTrack_PGGFC5a1 pGGFC5a1 = (PoseTrack_PGGFC5a1) obj2;
                    hDB7w hdb7w = new hDB7w((LFbKM) this.ETXmI, pGGFC5a1, i3);
                    int UI_i9 = this.QVd7WzeM;
                    RIs4oPKOG rIs4oPKOG = ((IuXBIv8) pGGFC5a1.UgSSdblux.getValue()).ADIKda;
                    this.AAWjF6fH = 1;
                    if (Timeline_lw0.ETXmI(hdb7w, UI_i9, 100, rIs4oPKOG, this) == chvqd) {
                    }
                } else if (Ads_i8 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                break;
            default:
                int i10 = this.AAWjF6fH;
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 == 3) {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                break;
                            } else {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                break;
                            }
                        } else {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                        }
                    } else {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        this.AAWjF6fH = 2;
                        if (EffectDef_vg0.nccOKIk2y(700L, this) == chvqd) {
                        }
                    }
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (((AssetMgmt_Yu0bm) this.ETXmI).l844Z.HFMOOd6dn() != this.QVd7WzeM) {
                        Float f = new Float(1.0f);
                        this.AAWjF6fH = 1;
                        if (((trRDpaY) obj2).l844Z(this, f) == chvqd) {
                        }
                        this.AAWjF6fH = 2;
                        if (EffectDef_vg0.nccOKIk2y(700L, this) == chvqd) {
                        }
                    }
                }
                Float f2 = new Float(TimelineKeyframeEngine.ezDzCv6);
                vMk1WY JYycKj = EffectDef_vg0.JYycKj(250, 6, null);
                this.AAWjF6fH = 3;
                if (trRDpaY.ezDzCv6((trRDpaY) obj2, f2, JYycKj, null, this, 12) == chvqd) {
                }
                break;
        }
        return rHta768t;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Billing_tJO1yKvz(PoseTrack_PGGFC5a1 pGGFC5a1, int i, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = pGGFC5a1;
        this.QVd7WzeM = i;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Billing_tJO1yKvz(List list, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = list;
    }
}
