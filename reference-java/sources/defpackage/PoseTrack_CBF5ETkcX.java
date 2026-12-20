package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class PoseTrack_CBF5ETkcX implements PointerInputEventHandler {
    public final /* synthetic */ bcOBOeMNL AAWjF6fH;
    public final /* synthetic */ bcOBOeMNL ADIKda;
    public final /* synthetic */ bcOBOeMNL ETXmI;
    public final /* synthetic */ bcOBOeMNL HFMOOd6dn;
    public final /* synthetic */ bcOBOeMNL K9OlLG;
    public final /* synthetic */ bcOBOeMNL LyrUgTu;
    public final /* synthetic */ bcOBOeMNL O6GpiiET;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;
    public final /* synthetic */ float UgSSdblux;
    public final /* synthetic */ bcOBOeMNL VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL ezDzCv6;
    public final /* synthetic */ MnRVUi f6rOkeW;
    public final /* synthetic */ bcOBOeMNL l844Z;
    public final /* synthetic */ bcOBOeMNL pCMOplmOO;
    public final /* synthetic */ bcOBOeMNL qLct9R1Ik;
    public final /* synthetic */ int rGxYDgGQl;
    public final /* synthetic */ long rj2oTU;
    public final /* synthetic */ bcOBOeMNL ul9uLJUM;
    public final /* synthetic */ bcOBOeMNL v1apS;
    public final /* synthetic */ bcOBOeMNL wZgCypW;
    public final /* synthetic */ bcOBOeMNL whjgU;
    public final /* synthetic */ bcOBOeMNL yzolvGg;

    public PoseTrack_CBF5ETkcX(MnRVUi mnRVUi, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, float f, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, bcOBOeMNL bcoboemnl7, bcOBOeMNL bcoboemnl8, bcOBOeMNL bcoboemnl9, bcOBOeMNL bcoboemnl10, bcOBOeMNL bcoboemnl11, bcOBOeMNL bcoboemnl12, bcOBOeMNL bcoboemnl13, bcOBOeMNL bcoboemnl14, bcOBOeMNL bcoboemnl15, bcOBOeMNL bcoboemnl16, long j, int i, bcOBOeMNL bcoboemnl17, bcOBOeMNL bcoboemnl18) {
        this.f6rOkeW = mnRVUi;
        this.whjgU = bcoboemnl;
        this.ezDzCv6 = bcoboemnl2;
        this.ul9uLJUM = bcoboemnl3;
        this.l844Z = bcoboemnl4;
        this.UgSSdblux = f;
        this.HFMOOd6dn = bcoboemnl5;
        this.pCMOplmOO = bcoboemnl6;
        this.ADIKda = bcoboemnl7;
        this.AAWjF6fH = bcoboemnl8;
        this.QVd7WzeM = bcoboemnl9;
        this.ETXmI = bcoboemnl10;
        this.yzolvGg = bcoboemnl11;
        this.LyrUgTu = bcoboemnl12;
        this.wZgCypW = bcoboemnl13;
        this.K9OlLG = bcoboemnl14;
        this.VqSO4Lt = bcoboemnl15;
        this.qLct9R1Ik = bcoboemnl16;
        this.rj2oTU = j;
        this.rGxYDgGQl = i;
        this.O6GpiiET = bcoboemnl17;
        this.v1apS = bcoboemnl18;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(final XNqlM46 xNqlM46, Skjdi skjdi) {
        Object ADIKda;
        final MnRVUi mnRVUi = this.f6rOkeW;
        final bcOBOeMNL bcoboemnl = this.whjgU;
        final bcOBOeMNL bcoboemnl2 = this.ezDzCv6;
        final bcOBOeMNL bcoboemnl3 = this.ul9uLJUM;
        final bcOBOeMNL bcoboemnl4 = this.l844Z;
        final float f = this.UgSSdblux;
        final bcOBOeMNL bcoboemnl5 = this.HFMOOd6dn;
        final bcOBOeMNL bcoboemnl6 = this.pCMOplmOO;
        final bcOBOeMNL bcoboemnl7 = this.ADIKda;
        final bcOBOeMNL bcoboemnl8 = this.AAWjF6fH;
        final bcOBOeMNL bcoboemnl9 = this.QVd7WzeM;
        final bcOBOeMNL bcoboemnl10 = this.ETXmI;
        final bcOBOeMNL bcoboemnl11 = this.yzolvGg;
        final bcOBOeMNL bcoboemnl12 = this.LyrUgTu;
        final bcOBOeMNL bcoboemnl13 = this.wZgCypW;
        final bcOBOeMNL bcoboemnl14 = this.K9OlLG;
        final bcOBOeMNL bcoboemnl15 = this.VqSO4Lt;
        final bcOBOeMNL bcoboemnl16 = this.qLct9R1Ik;
        ADIKda = StY3WZPBH.ADIKda(xNqlM46, new dLG4I() { // from class: VGzUY4R3
            /* JADX WARN: Removed duplicated region for block: B:38:0x013c  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0171  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x0189  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0176  */
            @Override // defpackage.dLG4I
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj) {
                Object obj2;
                Long l;
                bcOBOeMNL bcoboemnl17;
                Object next;
                char c;
                GXIrryl0 gXIrryl0 = (GXIrryl0) obj;
                float f2 = TimelineKeyframeEngine.f6rOkeW;
                String str = (String) bcoboemnl2.getValue();
                MnRVUi mnRVUi2 = MnRVUi.this;
                String str2 = mnRVUi2.f6rOkeW;
                boolean efpUr = EffectDef_kpF3wsvz.efpUr(str, str2);
                Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
                Iterator it = ((List) bcoboemnl3.getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (EffectDef_kpF3wsvz.efpUr(((MnRVUi) obj2).f6rOkeW, str2)) {
                        break;
                    }
                }
                MnRVUi mnRVUi3 = (MnRVUi) obj2;
                long j = mnRVUi3 != null ? mnRVUi3.ul9uLJUM : mnRVUi2.ul9uLJUM;
                if (mnRVUi3 != null) {
                    mnRVUi2 = mnRVUi3;
                }
                long j2 = mnRVUi2.l844Z;
                Set set = (Set) bcoboemnl4.getValue();
                LinkedHashSet AAWjF6fH = MediaCodec_L8WylxF6.AAWjF6fH((Set) bcoboemnl.getValue(), set);
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : AAWjF6fH) {
                    long longValue = ((Number) obj3).longValue();
                    if (j <= longValue && longValue <= j2) {
                        arrayList.add(obj3);
                    }
                }
                if (efpUr) {
                    Iterator it2 = arrayList.iterator();
                    boolean hasNext = it2.hasNext();
                    float f3 = f;
                    char c2 = ' ';
                    if (hasNext) {
                        next = it2.next();
                        if (it2.hasNext()) {
                            float abs = Math.abs(((TimelineKeyframeEngine.wZgCypW(((Number) next).longValue(), f3) - TimelineKeyframeEngine.wZgCypW(j, f3)) - TimelineKeyframeEngine.ezDzCv6) - Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> 32)));
                            while (true) {
                                Object next2 = it2.next();
                                c = c2;
                                float abs2 = Math.abs(((TimelineKeyframeEngine.wZgCypW(((Number) next2).longValue(), f3) - TimelineKeyframeEngine.wZgCypW(j, f3)) - TimelineKeyframeEngine.ezDzCv6) - Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> c)));
                                if (Float.compare(abs, abs2) > 0) {
                                    abs = abs2;
                                    next = next2;
                                }
                                if (!it2.hasNext()) {
                                    break;
                                }
                                c2 = c;
                            }
                        } else {
                            c = ' ';
                        }
                    } else {
                        c = ' ';
                        next = null;
                    }
                    Long l2 = (Long) next;
                    if (l2 != null && Math.abs(((TimelineKeyframeEngine.wZgCypW(l2.longValue(), f3) - TimelineKeyframeEngine.wZgCypW(j, f3)) - TimelineKeyframeEngine.ezDzCv6) - Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> c))) <= ((PoseTrack_QktTpJUK) xNqlM46).f6rOkeW() * 14.0f) {
                        l = l2;
                        bcoboemnl17 = bcoboemnl5;
                        bcoboemnl17.setValue(l);
                        String str3 = "all";
                        if (((Long) bcoboemnl17.getValue()) != null) {
                            if (BVWVeKmIb.IlzY9q(set, (Long) bcoboemnl17.getValue())) {
                                str3 = (String) bcoboemnl6.getValue();
                                if (str3 == null) {
                                    str3 = "Anim Strength";
                                }
                            } else {
                                String str4 = (String) bcoboemnl7.getValue();
                                if (str4 != null) {
                                    str3 = str4;
                                }
                            }
                        }
                        bcoboemnl8.setValue(str3);
                        bcoboemnl9.setValue(Float.valueOf(((Long) bcoboemnl17.getValue()) == null ? r2.longValue() : 0L));
                        Long l3 = (Long) bcoboemnl17.getValue();
                        Long valueOf2 = Long.valueOf(l3 != null ? l3.longValue() : 0L);
                        bcOBOeMNL bcoboemnl18 = bcoboemnl10;
                        bcoboemnl18.setValue(valueOf2);
                        bcoboemnl11.setValue(Long.valueOf(((Number) bcoboemnl18.getValue()).longValue()));
                        bcoboemnl12.setValue(0);
                        bcoboemnl13.setValue(valueOf);
                        bcoboemnl14.setValue(valueOf);
                        bcoboemnl15.setValue(Float.valueOf(j));
                        bcoboemnl16.setValue(Long.valueOf(j));
                        return RHta768t.f6rOkeW;
                    }
                }
                l = null;
                bcoboemnl17 = bcoboemnl5;
                bcoboemnl17.setValue(l);
                String str32 = "all";
                if (((Long) bcoboemnl17.getValue()) != null) {
                }
                bcoboemnl8.setValue(str32);
                bcoboemnl9.setValue(Float.valueOf(((Long) bcoboemnl17.getValue()) == null ? r2.longValue() : 0L));
                Long l32 = (Long) bcoboemnl17.getValue();
                Long valueOf22 = Long.valueOf(l32 != null ? l32.longValue() : 0L);
                bcOBOeMNL bcoboemnl182 = bcoboemnl10;
                bcoboemnl182.setValue(valueOf22);
                bcoboemnl11.setValue(Long.valueOf(((Number) bcoboemnl182.getValue()).longValue()));
                bcoboemnl12.setValue(0);
                bcoboemnl13.setValue(valueOf);
                bcoboemnl14.setValue(valueOf);
                bcoboemnl15.setValue(Float.valueOf(j));
                bcoboemnl16.setValue(Long.valueOf(j));
                return RHta768t.f6rOkeW;
            }
        }, new gt9xXj4M1(1), new gt9xXj4M1(2), new aLwG33Q(f, this.rj2oTU, mnRVUi, xNqlM46, bcoboemnl3, bcoboemnl5, bcoboemnl8, bcoboemnl9, this.rGxYDgGQl, bcoboemnl11, this.O6GpiiET, bcoboemnl10, bcoboemnl13, bcoboemnl14, bcoboemnl12, bcoboemnl15, bcoboemnl16, this.v1apS), skjdi);
        return ADIKda == cHVQD.ADIKda ? ADIKda : RHta768t.f6rOkeW;
    }
}
