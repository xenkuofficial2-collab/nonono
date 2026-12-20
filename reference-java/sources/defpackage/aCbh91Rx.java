package defpackage;

import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final /* synthetic */ class aCbh91Rx extends igZqu implements dLG4I {
    public final /* synthetic */ int VqSO4Lt;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public aCbh91Rx(ILDk5Jx iLDk5Jx) {
        super(1, iLDk5Jx, ILDk5Jx.class, "audioRequest", "audioRequest(Ljava/util/Map;)Lcom/angkin/keyflow/model/effect/SpectrumRequest;", 0, 0);
        this.VqSO4Lt = 3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0241, code lost:
    
        if (defpackage.Mq05oTB05.f6rOkeW(defpackage.EffectDef_lr.HFMOOd6dn(r14.getKeyCode()), defpackage.bb5cXM.HFMOOd6dn) != false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0317, code lost:
    
        if (defpackage.Mq05oTB05.f6rOkeW(r5, defpackage.bb5cXM.qLct9R1Ik) != false) goto L138;
     */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x021b  */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        iE1Yf3yp UgSSdblux;
        ovfyZe ovfyze;
        cyc7ehmu cyc7ehmuVar;
        VaAjn vaAjn;
        TYxuuP tYxuuP;
        QBBDZ qbbdz;
        cyc7ehmu cyc7ehmuVar2;
        Integer valueOf;
        boolean Ads_z = true;
        switch (this.VqSO4Lt) {
            case 0:
                String str = (String) obj;
                str.getClass();
                PoseLandmarkData qkmlijf3 = (PoseLandmarkData) this.AAWjF6fH;
                qkmlijf3.getClass();
                long nanoTime = System.nanoTime();
                synchronized (qkmlijf3.wZgCypW) {
                    DataModel_yluye yluyeVar = (DataModel_yluye) qkmlijf3.qLct9R1Ik.get(str);
                    if (yluyeVar != null) {
                        UgSSdblux = (iE1Yf3yp) yluyeVar.ADIKda;
                        if (nanoTime - ((Number) yluyeVar.AAWjF6fH).longValue() < 500000000) {
                        }
                    }
                    PoseTrack_enhMgvW enhmgvw = PoseTrack_enhMgvW.f6rOkeW;
                    UgSSdblux = PoseTrack_enhMgvW.UgSSdblux(str);
                    synchronized (qkmlijf3.wZgCypW) {
                        qkmlijf3.qLct9R1Ik.put(str, new DataModel_yluye(UgSSdblux, Long.valueOf(nanoTime)));
                        if (qkmlijf3.qLct9R1Ik.size() > 64) {
                            HashMap hashMap = qkmlijf3.qLct9R1Ik;
                            Set keySet = hashMap.keySet();
                            keySet.getClass();
                            hashMap.remove(BVWVeKmIb.vMWSEP5G(keySet));
                        }
                    }
                }
                return UgSSdblux;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                ((PoseTrack_enhMgvW) this.AAWjF6fH).getClass();
                return PoseTrack_enhMgvW.UgSSdblux(str2);
            case 2:
                BNCXrIt bNCXrIt = (BNCXrIt) obj;
                bNCXrIt.getClass();
                ((Tk7Rnue) this.AAWjF6fH).getClass();
                return Tk7Rnue.f6rOkeW(bNCXrIt);
            case 3:
                Map map = (Map) obj;
                map.getClass();
                ((ILDk5Jx) this.AAWjF6fH).getClass();
                if (ModelVideoImportPipeline.JYycKj(ILDk5Jx.ezDzCv6("reactMapTo", map)) == 0 || ILDk5Jx.ezDzCv6("reactStrength", map) <= TimelineKeyframeEngine.ezDzCv6) {
                    return new fMqRtYF0(20.0f, 40.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, 1);
                }
                float ezDzCv6 = ILDk5Jx.ezDzCv6("reactFrequency", map);
                if (ezDzCv6 < TimelineKeyframeEngine.ezDzCv6) {
                    ezDzCv6 = 0.0f;
                }
                float ezDzCv62 = ILDk5Jx.ezDzCv6("reactWidth", map);
                if (ezDzCv62 < 1.0f) {
                    ezDzCv62 = 1.0f;
                }
                float f = ezDzCv62 / 2.0f;
                float f2 = ezDzCv6 - f;
                if (f2 < TimelineKeyframeEngine.ezDzCv6) {
                    f2 = 0.0f;
                }
                return new fMqRtYF0(f2, ezDzCv6 + f, 90.0f, ILDk5Jx.ezDzCv6("reactTimeOffset", map), 1);
            case 4:
                return ((RVPYx) this.AAWjF6fH).HyZdy.BgB5JR2b(((Number) obj).intValue());
            case 5:
                return ((RVPYx) this.AAWjF6fH).HyZdy.BgB5JR2b(((Number) obj).intValue());
            case 6:
                float floatValue = ((Number) obj).floatValue();
                AssetMgmt_Yu0bm yu0bm = (AssetMgmt_Yu0bm) this.AAWjF6fH;
                yu0bm.getClass();
                yu0bm.ul9uLJUM.ADIKda(EffectDef_p54LN8d.j8bBm6Bc(floatValue, 6.0f, 80.0f));
                DataModel_rDGEZzxE rdgezzxe = yu0bm.l844Z;
                rdgezzxe.ADIKda(rdgezzxe.HFMOOd6dn() + 1);
                return RHta768t.f6rOkeW;
            case 7:
                float floatValue2 = ((Number) obj).floatValue();
                AssetMgmt_Yu0bm yu0bm2 = (AssetMgmt_Yu0bm) this.AAWjF6fH;
                yu0bm2.getClass();
                yu0bm2.ul9uLJUM.ADIKda(EffectDef_p54LN8d.j8bBm6Bc(floatValue2, 6.0f, 80.0f));
                DataModel_rDGEZzxE rdgezzxe2 = yu0bm2.l844Z;
                rdgezzxe2.ADIKda(rdgezzxe2.HFMOOd6dn() + 1);
                return RHta768t.f6rOkeW;
            case 8:
                String str3 = (String) obj;
                str3.getClass();
                return ((psoBTDn) this.AAWjF6fH).HFMOOd6dn(str3);
            case 9:
                String str4 = (String) obj;
                str4.getClass();
                return ((psoBTDn) this.AAWjF6fH).f6rOkeW(str4);
            case 10:
                String str5 = (String) obj;
                str5.getClass();
                return ((psoBTDn) this.AAWjF6fH).pCMOplmOO(str5);
            case 11:
                String str6 = (String) obj;
                str6.getClass();
                return Boolean.valueOf(((psoBTDn) this.AAWjF6fH).l844Z(str6));
            case 12:
                long j = ((GXIrryl0) obj).f6rOkeW;
                SLGfkW sLGfkW = (SLGfkW) this.AAWjF6fH;
                sLGfkW.getClass();
                WHZuh wHZuh = (WHZuh) GLRender_Nah0nt.u7AVZt5(sLGfkW, blasLsZbZ.f6rOkeW);
                if (wHZuh != null) {
                    EffectDef_kpF3wsvz.udFZ2CUi(sLGfkW.Wfzx5PyIL(), null, null, new eC9x0(sLGfkW, wHZuh, new szmz13q3h(sLGfkW, j), null, 14), 3);
                }
                return RHta768t.f6rOkeW;
            case 13:
                ((QQ2dl) this.AAWjF6fH).whjgU.f6rOkeW((dLG4I) obj);
                return RHta768t.f6rOkeW;
            default:
                KeyEvent keyEvent = ((rT3Jgt) obj).f6rOkeW;
                Qxa4ZEgas qxa4ZEgas = (Qxa4ZEgas) this.AAWjF6fH;
                PegnbfUs pegnbfUs = qxa4ZEgas.UgSSdblux;
                boolean z2 = qxa4ZEgas.ul9uLJUM;
                cyc7ehmu cyc7ehmuVar3 = null;
                if (keyEvent.getAction() == 0 && !Character.isISOControl(keyEvent.getUnicodeChar())) {
                    QZWxWHyV qZWxWHyV = qxa4ZEgas.ADIKda;
                    qZWxWHyV.getClass();
                    int unicodeChar = keyEvent.getUnicodeChar();
                    if ((Integer.MIN_VALUE & unicodeChar) != 0) {
                        qZWxWHyV.f6rOkeW = Integer.valueOf(unicodeChar & Integer.MAX_VALUE);
                        valueOf = null;
                    } else {
                        Integer num = qZWxWHyV.f6rOkeW;
                        if (num != null) {
                            qZWxWHyV.f6rOkeW = null;
                            int deadChar = KeyCharacterMap.getDeadChar(num.intValue(), unicodeChar);
                            Integer valueOf2 = Integer.valueOf(deadChar);
                            if (deadChar == 0) {
                                valueOf2 = null;
                            }
                            if (valueOf2 != null) {
                                unicodeChar = valueOf2.intValue();
                            }
                            valueOf = Integer.valueOf(unicodeChar);
                        } else {
                            valueOf = Integer.valueOf(unicodeChar);
                        }
                    }
                    if (valueOf != null) {
                        ovfyze = new ovfyZe(new StringBuilder().appendCodePoint(valueOf.intValue()).toString(), 1);
                        if (ovfyze == null) {
                            if (z2) {
                                qxa4ZEgas.f6rOkeW(Timeline_xc1.LjzdkTaiR(ovfyze));
                                pegnbfUs.f6rOkeW = null;
                            }
                            Ads_z = false;
                        } else {
                            if (EffectDef_ahYTF0COw.jFnKp(keyEvent) == 2) {
                                qxa4ZEgas.AAWjF6fH.getClass();
                                if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
                                    long HFMOOd6dn = EffectDef_lr.HFMOOd6dn(keyEvent.getKeyCode());
                                    if (Mq05oTB05.f6rOkeW(HFMOOd6dn, bb5cXM.ADIKda)) {
                                        cyc7ehmuVar = cyc7ehmu.Je7HgT;
                                    } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn, bb5cXM.AAWjF6fH)) {
                                        cyc7ehmuVar = cyc7ehmu.nRQYckxJL;
                                    } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn, bb5cXM.QVd7WzeM)) {
                                        cyc7ehmuVar = cyc7ehmu.udFZ2CUi;
                                    } else {
                                        if (Mq05oTB05.f6rOkeW(HFMOOd6dn, bb5cXM.ETXmI)) {
                                            cyc7ehmuVar = cyc7ehmu.NypfFTf;
                                        }
                                        cyc7ehmuVar = null;
                                    }
                                    if (cyc7ehmuVar == null) {
                                    }
                                    if (cyc7ehmuVar != null) {
                                    }
                                } else {
                                    if (keyEvent.isAltPressed()) {
                                        long HFMOOd6dn2 = EffectDef_lr.HFMOOd6dn(keyEvent.getKeyCode());
                                        if (Mq05oTB05.f6rOkeW(HFMOOd6dn2, bb5cXM.ADIKda)) {
                                            cyc7ehmuVar = cyc7ehmu.qLct9R1Ik;
                                        } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn2, bb5cXM.AAWjF6fH)) {
                                            cyc7ehmuVar = cyc7ehmu.rj2oTU;
                                        } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn2, bb5cXM.QVd7WzeM)) {
                                            cyc7ehmuVar = cyc7ehmu.u7AVZt5;
                                        } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn2, bb5cXM.ETXmI)) {
                                            cyc7ehmuVar = cyc7ehmu.nccOKIk2y;
                                        }
                                        if (cyc7ehmuVar == null) {
                                            Ads_rg0 rg0Var = Kn9B9QX.f6rOkeW;
                                            rg0Var.getClass();
                                            if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
                                                long HFMOOd6dn3 = EffectDef_lr.HFMOOd6dn(keyEvent.getKeyCode());
                                                if (Mq05oTB05.f6rOkeW(HFMOOd6dn3, bb5cXM.ADIKda)) {
                                                    cyc7ehmuVar2 = cyc7ehmu.w1oFEcp8;
                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn3, bb5cXM.AAWjF6fH)) {
                                                    cyc7ehmuVar2 = cyc7ehmu.UhKhm3qDn;
                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn3, bb5cXM.QVd7WzeM)) {
                                                    cyc7ehmuVar2 = cyc7ehmu.ABtCvv;
                                                } else {
                                                    if (Mq05oTB05.f6rOkeW(HFMOOd6dn3, bb5cXM.ETXmI)) {
                                                        cyc7ehmuVar2 = cyc7ehmu.EdgpIq;
                                                    }
                                                    cyc7ehmuVar2 = null;
                                                }
                                                if (cyc7ehmuVar2 == null) {
                                                }
                                            } else if (keyEvent.isCtrlPressed()) {
                                                long HFMOOd6dn4 = EffectDef_lr.HFMOOd6dn(keyEvent.getKeyCode());
                                                if (Mq05oTB05.f6rOkeW(HFMOOd6dn4, bb5cXM.ADIKda)) {
                                                    cyc7ehmuVar2 = cyc7ehmu.yzolvGg;
                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn4, bb5cXM.AAWjF6fH)) {
                                                    cyc7ehmuVar2 = cyc7ehmu.ETXmI;
                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn4, bb5cXM.QVd7WzeM)) {
                                                    cyc7ehmuVar2 = cyc7ehmu.wZgCypW;
                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn4, bb5cXM.ETXmI)) {
                                                    cyc7ehmuVar2 = cyc7ehmu.LyrUgTu;
                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn4, bb5cXM.ezDzCv6)) {
                                                    cyc7ehmuVar2 = cyc7ehmu.wDcZsq;
                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn4, bb5cXM.v1apS)) {
                                                    cyc7ehmuVar2 = cyc7ehmu.lfEweIeJ;
                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn4, bb5cXM.O6GpiiET)) {
                                                    cyc7ehmuVar2 = cyc7ehmu.rDKpR1;
                                                } else {
                                                    if (Mq05oTB05.f6rOkeW(HFMOOd6dn4, bb5cXM.pCMOplmOO)) {
                                                        cyc7ehmuVar2 = cyc7ehmu.vm8bbaTX;
                                                    }
                                                    cyc7ehmuVar2 = null;
                                                }
                                                if (cyc7ehmuVar2 == null) {
                                                    Object obj2 = rg0Var.AAWjF6fH;
                                                    cyc7ehmu cyc7ehmuVar4 = cyc7ehmu.efpUr;
                                                    cyc7ehmu cyc7ehmuVar5 = cyc7ehmu.YjE2wtb2;
                                                    cyc7ehmu cyc7ehmuVar6 = cyc7ehmu.oi1me3gJ;
                                                    cyc7ehmu cyc7ehmuVar7 = cyc7ehmu.wG8XtF;
                                                    int i = KMHBF.K9OlLG;
                                                    if (keyEvent.isCtrlPressed() && keyEvent.isShiftPressed()) {
                                                        break;
                                                    } else if (keyEvent.isCtrlPressed()) {
                                                        long rDKpR1 = EffectDef_ahYTF0COw.rDKpR1(keyEvent);
                                                        if (!Mq05oTB05.f6rOkeW(rDKpR1, bb5cXM.whjgU) && !Mq05oTB05.f6rOkeW(rDKpR1, bb5cXM.qLct9R1Ik)) {
                                                            if (!Mq05oTB05.f6rOkeW(rDKpR1, bb5cXM.ul9uLJUM)) {
                                                                if (!Mq05oTB05.f6rOkeW(rDKpR1, bb5cXM.UgSSdblux)) {
                                                                    if (Mq05oTB05.f6rOkeW(rDKpR1, bb5cXM.f6rOkeW)) {
                                                                        cyc7ehmuVar3 = cyc7ehmu.IexGxNR;
                                                                    } else {
                                                                        if (!Mq05oTB05.f6rOkeW(rDKpR1, bb5cXM.l844Z)) {
                                                                            if (Mq05oTB05.f6rOkeW(rDKpR1, bb5cXM.HFMOOd6dn)) {
                                                                                cyc7ehmuVar3 = cyc7ehmu.rinpGNjq6;
                                                                            }
                                                                        }
                                                                        cyc7ehmuVar3 = cyc7ehmuVar6;
                                                                    }
                                                                    cyc7ehmuVar = cyc7ehmuVar3;
                                                                }
                                                                cyc7ehmuVar3 = cyc7ehmuVar5;
                                                                cyc7ehmuVar = cyc7ehmuVar3;
                                                            }
                                                            cyc7ehmuVar3 = cyc7ehmuVar7;
                                                            cyc7ehmuVar = cyc7ehmuVar3;
                                                        }
                                                        cyc7ehmuVar3 = cyc7ehmuVar4;
                                                        cyc7ehmuVar = cyc7ehmuVar3;
                                                    } else {
                                                        if (!keyEvent.isCtrlPressed()) {
                                                            if (keyEvent.isShiftPressed()) {
                                                                long HFMOOd6dn5 = EffectDef_lr.HFMOOd6dn(keyEvent.getKeyCode());
                                                                if (!Mq05oTB05.f6rOkeW(HFMOOd6dn5, bb5cXM.ADIKda)) {
                                                                    if (!Mq05oTB05.f6rOkeW(HFMOOd6dn5, bb5cXM.AAWjF6fH)) {
                                                                        if (!Mq05oTB05.f6rOkeW(HFMOOd6dn5, bb5cXM.QVd7WzeM)) {
                                                                            if (!Mq05oTB05.f6rOkeW(HFMOOd6dn5, bb5cXM.ETXmI)) {
                                                                                if (!Mq05oTB05.f6rOkeW(HFMOOd6dn5, bb5cXM.LyrUgTu)) {
                                                                                    if (!Mq05oTB05.f6rOkeW(HFMOOd6dn5, bb5cXM.wZgCypW)) {
                                                                                        if (!Mq05oTB05.f6rOkeW(HFMOOd6dn5, bb5cXM.K9OlLG)) {
                                                                                            if (!Mq05oTB05.f6rOkeW(HFMOOd6dn5, bb5cXM.VqSO4Lt)) {
                                                                                                break;
                                                                                            } else {
                                                                                                cyc7ehmuVar3 = cyc7ehmu.VIhQS3;
                                                                                            }
                                                                                        } else {
                                                                                            cyc7ehmuVar3 = cyc7ehmu.A05T2PMh;
                                                                                        }
                                                                                    } else {
                                                                                        cyc7ehmuVar3 = cyc7ehmu.vnhhF08tq;
                                                                                    }
                                                                                } else {
                                                                                    cyc7ehmuVar3 = cyc7ehmu.nxY6Wnl;
                                                                                }
                                                                            } else {
                                                                                cyc7ehmuVar3 = cyc7ehmu.DeqBrqJkz;
                                                                            }
                                                                        } else {
                                                                            cyc7ehmuVar3 = cyc7ehmu.HyZdy;
                                                                        }
                                                                    } else {
                                                                        cyc7ehmuVar3 = cyc7ehmu.jFnKp;
                                                                    }
                                                                } else {
                                                                    cyc7ehmuVar3 = cyc7ehmu.BeCsUfuE;
                                                                }
                                                            } else {
                                                                long HFMOOd6dn6 = EffectDef_lr.HFMOOd6dn(keyEvent.getKeyCode());
                                                                if (Mq05oTB05.f6rOkeW(HFMOOd6dn6, bb5cXM.ADIKda)) {
                                                                    cyc7ehmuVar3 = cyc7ehmu.AAWjF6fH;
                                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn6, bb5cXM.AAWjF6fH)) {
                                                                    cyc7ehmuVar3 = cyc7ehmu.QVd7WzeM;
                                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn6, bb5cXM.QVd7WzeM)) {
                                                                    cyc7ehmuVar3 = cyc7ehmu.rGxYDgGQl;
                                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn6, bb5cXM.ETXmI)) {
                                                                    cyc7ehmuVar3 = cyc7ehmu.O6GpiiET;
                                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn6, bb5cXM.yzolvGg)) {
                                                                    cyc7ehmuVar3 = cyc7ehmu.v1apS;
                                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn6, bb5cXM.LyrUgTu)) {
                                                                    cyc7ehmuVar3 = cyc7ehmu.LjzdkTaiR;
                                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn6, bb5cXM.wZgCypW)) {
                                                                    cyc7ehmuVar3 = cyc7ehmu.kYyJL6z;
                                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn6, bb5cXM.K9OlLG)) {
                                                                    cyc7ehmuVar3 = cyc7ehmu.K9OlLG;
                                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn6, bb5cXM.VqSO4Lt)) {
                                                                    cyc7ehmuVar3 = cyc7ehmu.VqSO4Lt;
                                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn6, bb5cXM.rj2oTU) || Mq05oTB05.f6rOkeW(HFMOOd6dn6, bb5cXM.rGxYDgGQl)) {
                                                                    cyc7ehmuVar3 = cyc7ehmu.QsFrG;
                                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn6, bb5cXM.O6GpiiET)) {
                                                                    cyc7ehmuVar3 = cyc7ehmu.wDcZsq;
                                                                } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn6, bb5cXM.v1apS)) {
                                                                    cyc7ehmuVar3 = cyc7ehmu.JDp16;
                                                                } else {
                                                                    if (!Mq05oTB05.f6rOkeW(HFMOOd6dn6, bb5cXM.LjzdkTaiR)) {
                                                                        if (!Mq05oTB05.f6rOkeW(HFMOOd6dn6, bb5cXM.kYyJL6z)) {
                                                                            if (!Mq05oTB05.f6rOkeW(HFMOOd6dn6, bb5cXM.u7AVZt5)) {
                                                                                if (Mq05oTB05.f6rOkeW(HFMOOd6dn6, bb5cXM.nccOKIk2y)) {
                                                                                    cyc7ehmuVar3 = cyc7ehmu.CaRhJh1;
                                                                                }
                                                                            }
                                                                            cyc7ehmuVar3 = cyc7ehmuVar4;
                                                                        }
                                                                        cyc7ehmuVar3 = cyc7ehmuVar5;
                                                                    }
                                                                    cyc7ehmuVar3 = cyc7ehmuVar7;
                                                                }
                                                            }
                                                        }
                                                        cyc7ehmuVar = cyc7ehmuVar3;
                                                    }
                                                } else {
                                                    cyc7ehmuVar = cyc7ehmuVar2;
                                                }
                                            } else if (keyEvent.isShiftPressed()) {
                                                long HFMOOd6dn7 = EffectDef_lr.HFMOOd6dn(keyEvent.getKeyCode());
                                                if (Mq05oTB05.f6rOkeW(HFMOOd6dn7, bb5cXM.K9OlLG)) {
                                                    cyc7ehmuVar2 = cyc7ehmu.A05T2PMh;
                                                } else {
                                                    if (Mq05oTB05.f6rOkeW(HFMOOd6dn7, bb5cXM.VqSO4Lt)) {
                                                        cyc7ehmuVar2 = cyc7ehmu.VIhQS3;
                                                    }
                                                    cyc7ehmuVar2 = null;
                                                }
                                                if (cyc7ehmuVar2 == null) {
                                                }
                                            } else {
                                                if (keyEvent.isAltPressed()) {
                                                    long HFMOOd6dn8 = EffectDef_lr.HFMOOd6dn(keyEvent.getKeyCode());
                                                    if (Mq05oTB05.f6rOkeW(HFMOOd6dn8, bb5cXM.O6GpiiET)) {
                                                        cyc7ehmuVar2 = cyc7ehmu.j8bBm6Bc;
                                                    } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn8, bb5cXM.v1apS)) {
                                                        cyc7ehmuVar2 = cyc7ehmu.Nz1TwXGk;
                                                    }
                                                    if (cyc7ehmuVar2 == null) {
                                                    }
                                                }
                                                cyc7ehmuVar2 = null;
                                                if (cyc7ehmuVar2 == null) {
                                                }
                                            }
                                        }
                                        if (cyc7ehmuVar != null && (!cyc7ehmuVar.ADIKda || z2)) {
                                            DataModel_TXEfk3 tXEfk3 = new DataModel_TXEfk3();
                                            tXEfk3.ADIKda = true;
                                            XtY40Oh6S xtY40Oh6S = new XtY40Oh6S(8, cyc7ehmuVar, qxa4ZEgas, tXEfk3);
                                            tYxuuP = qxa4ZEgas.ezDzCv6;
                                            vaAjn = new VaAjn(tYxuuP, qxa4ZEgas.HFMOOd6dn, qxa4ZEgas.f6rOkeW.ul9uLJUM(), pegnbfUs);
                                            xtY40Oh6S.invoke(vaAjn);
                                            if (daAp3zg.whjgU(vaAjn.UgSSdblux, tYxuuP.whjgU) || !EffectDef_kpF3wsvz.efpUr(vaAjn.HFMOOd6dn, tYxuuP.f6rOkeW)) {
                                                qxa4ZEgas.QVd7WzeM.invoke(TYxuuP.f6rOkeW(tYxuuP, vaAjn.HFMOOd6dn, vaAjn.UgSSdblux, 4));
                                            }
                                            qbbdz = qxa4ZEgas.pCMOplmOO;
                                            if (qbbdz != null) {
                                                qbbdz.l844Z = true;
                                            }
                                            Ads_z = tXEfk3.ADIKda;
                                        }
                                    }
                                    cyc7ehmuVar = null;
                                    if (cyc7ehmuVar == null) {
                                    }
                                    if (cyc7ehmuVar != null) {
                                        DataModel_TXEfk3 tXEfk32 = new DataModel_TXEfk3();
                                        tXEfk32.ADIKda = true;
                                        XtY40Oh6S xtY40Oh6S2 = new XtY40Oh6S(8, cyc7ehmuVar, qxa4ZEgas, tXEfk32);
                                        tYxuuP = qxa4ZEgas.ezDzCv6;
                                        vaAjn = new VaAjn(tYxuuP, qxa4ZEgas.HFMOOd6dn, qxa4ZEgas.f6rOkeW.ul9uLJUM(), pegnbfUs);
                                        xtY40Oh6S2.invoke(vaAjn);
                                        if (daAp3zg.whjgU(vaAjn.UgSSdblux, tYxuuP.whjgU)) {
                                        }
                                        qxa4ZEgas.QVd7WzeM.invoke(TYxuuP.f6rOkeW(tYxuuP, vaAjn.HFMOOd6dn, vaAjn.UgSSdblux, 4));
                                        qbbdz = qxa4ZEgas.pCMOplmOO;
                                        if (qbbdz != null) {
                                        }
                                        Ads_z = tXEfk32.ADIKda;
                                    }
                                }
                            }
                            Ads_z = false;
                        }
                        return Boolean.valueOf(Ads_z);
                    }
                }
                ovfyze = null;
                if (ovfyze == null) {
                }
                return Boolean.valueOf(Ads_z);
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ aCbh91Rx(int i, Object obj, Class cls, String str, String str2, int i2, int i3, int i4) {
        super(i, obj, cls, str, str2, i2, i3);
        this.VqSO4Lt = i4;
    }
}
