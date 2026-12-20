package defpackage;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.widget.VideoView;
import java.Ads_io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final /* synthetic */ class GLRender_p0i3W26S implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ GLRender_p0i3W26S(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
    }

    private final Object ul9uLJUM() {
        long j;
        List list;
        ShortBuffer shortBuffer;
        LinkedHashMap linkedHashMap;
        DataModel_yluye yluyeVar;
        GLRender_q04aYW q04ayw = (GLRender_q04aYW) this.AAWjF6fH;
        uIPuN uipun = (uIPuN) this.QVd7WzeM;
        SuirMGP suirMGP = (SuirMGP) this.ETXmI;
        NUDm3ByB nUDm3ByB = q04ayw.VqSO4Lt;
        boolean Ads_z = q04ayw.Nz1TwXGk;
        List list2 = suirMGP.f6rOkeW;
        List list3 = suirMGP.f6rOkeW;
        F6ohoFf f6ohoFf = suirMGP.ul9uLJUM;
        Map map = suirMGP.whjgU;
        Iterator it = list2.iterator();
        long j2 = 0;
        while (it.hasNext()) {
            Map map2 = map;
            Iterator it2 = it;
            j2 = H6OWkXZ5h.HFMOOd6dn(((NgIcUzJPz) it.next()).l844Z != null ? r10.capacity() : 0, 4L, (r14.whjgU.capacity() * 2) + (r14.f6rOkeW.capacity() * 4), j2);
            map = map2;
            it = it2;
        }
        Map map3 = map;
        long length = ((f6ohoFf != null ? ((int[]) f6ohoFf.f6rOkeW.K9OlLG).length : 0) * 64) + j2 + (f6ohoFf == null ? 0L : 64L);
        Iterator it3 = list2.iterator();
        long j3 = 0;
        while (it3.hasNext()) {
            long j4 = length;
            j3 += ((NgIcUzJPz) it3.next()).pCMOplmOO != null ? (((float[]) r15.UgSSdblux).length * 4) + (((float[]) r15.l844Z).length * 4) : 0L;
            length = j4;
        }
        long j5 = length + j3;
        Iterator it4 = map3.entrySet().iterator();
        long j6 = 0;
        while (true) {
            j = j5;
            if (!it4.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it4.next();
            tvAmOQAiJ tvamoqaij = (tvAmOQAiJ) entry.getKey();
            lSDO98 lsdo98 = (lSDO98) entry.getValue();
            j6 = ((((lsdo98.f6rOkeW * lsdo98.whjgU) * 4) * (tvamoqaij.UgSSdblux >= 9984 ? 4 : 3)) / 3) + j6;
            j5 = j;
            it4 = it4;
        }
        long j7 = j + j6;
        long j8 = ((q04ayw.LyrUgTu * 3) / 4) - 65536;
        if (j7 > j8) {
            Analytics_xd5R7wH.UgSSdblux("Model GPU budget exceeded");
            return null;
        }
        Collection whjgU = nUDm3ByB.whjgU();
        ArrayList arrayList = new ArrayList();
        for (Object obj : whjgU) {
            long j9 = j8;
            uIPuN uipun2 = (uIPuN) obj;
            if (uipun2 != uipun && uipun2.l844Z != null) {
                arrayList.add(obj);
            }
            j8 = j9;
        }
        long j10 = j8;
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            int i2 = i + 1;
            uIPuN uipun3 = (uIPuN) obj2;
            arrayList2.add(new DataModel_yluye(uipun3.f6rOkeW, Long.valueOf(uipun3.AAWjF6fH)));
            size = size;
            i = i2;
            j7 = j7;
        }
        long j11 = j7;
        HashSet hashSet = q04ayw.efpUr;
        hashSet.getClass();
        int i3 = 0;
        long j12 = 0;
        for (int size2 = arrayList2.size(); i3 < size2; size2 = size2) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            j12 = ((Number) ((DataModel_yluye) obj3).AAWjF6fH).longValue() + j12;
        }
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList2.size();
        long j13 = j12;
        int i4 = 0;
        while (i4 < size3) {
            Object obj4 = arrayList2.get(i4);
            i4++;
            DataModel_yluye yluyeVar2 = (DataModel_yluye) obj4;
            ArrayList arrayList4 = arrayList2;
            Object obj5 = yluyeVar2.ADIKda;
            long longValue = ((Number) yluyeVar2.AAWjF6fH).longValue();
            if (j13 + j11 <= j10) {
                break;
            }
            if (!hashSet.contains(obj5)) {
                arrayList3.add(obj5);
                j13 -= longValue;
            }
            arrayList2 = arrayList4;
        }
        int size4 = arrayList3.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj6 = arrayList3.get(i5);
            i5++;
            PoseTrack_WS0kg wS0kg = (PoseTrack_WS0kg) obj6;
            wS0kg.getClass();
            uIPuN uipun4 = (uIPuN) nUDm3ByB.f6rOkeW.remove(wS0kg);
            if (uipun4 != null) {
                q04ayw.O6GpiiET(uipun4);
            }
        }
        Iterator it5 = nUDm3ByB.whjgU().iterator();
        long j14 = 0;
        while (it5.hasNext()) {
            j14 += ((uIPuN) it5.next()).AAWjF6fH;
        }
        int i6 = 1;
        if (j14 + j11 > j10 && !q04ayw.wG8XtF) {
            q04ayw.wG8XtF = true;
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        try {
            GLES20.glActiveTexture(33984);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(P70L5.ABtCvv(map3.size()));
            Iterator it6 = map3.entrySet().iterator();
            while (it6.hasNext()) {
                Object next = it6.next();
                Object key = ((Map.Entry) next).getKey();
                Map.Entry entry2 = (Map.Entry) next;
                tvAmOQAiJ tvamoqaij2 = (tvAmOQAiJ) entry2.getKey();
                lSDO98 lsdo982 = (lSDO98) entry2.getValue();
                Iterator it7 = it6;
                int[] iArr = new int[i6];
                List list4 = list3;
                GLES20.glGenTextures(i6, iArr, 0);
                int i7 = iArr[0];
                arrayList6.add(Integer.valueOf(i7));
                GLES20.glBindTexture(3553, i7);
                int[] iArr2 = new int[i6];
                GLES20.glGetIntegerv(3317, iArr2, 0);
                int Ads_i8 = iArr2[0];
                try {
                    GLES20.glPixelStorei(3317, 1);
                    ByteBuffer put = ByteBuffer.allocateDirect(lsdo982.ezDzCv6.length).put(lsdo982.ezDzCv6);
                    put.position(0);
                    GLES20.glTexImage2D(3553, 0, 6408, lsdo982.f6rOkeW, lsdo982.whjgU, 0, 6408, 5121, put);
                    GLES20.glPixelStorei(3317, Ads_i8);
                    GLES20.glTexParameteri(3553, 10241, tvamoqaij2.UgSSdblux);
                    GLES20.glTexParameteri(3553, 10240, tvamoqaij2.HFMOOd6dn);
                    GLES20.glTexParameteri(3553, 10242, tvamoqaij2.ul9uLJUM);
                    GLES20.glTexParameteri(3553, 10243, tvamoqaij2.l844Z);
                    if (tvamoqaij2.UgSSdblux >= 9984) {
                        GLES20.glGenerateMipmap(3553);
                    }
                    if (GLES20.glGetError() != 0) {
                        throw new IllegalStateException("Model texture upload failed");
                    }
                    linkedHashMap2.put(key, Integer.valueOf(i7));
                    it6 = it7;
                    list3 = list4;
                    i6 = 1;
                } catch (Throwable th) {
                    GLES20.glPixelStorei(3317, Ads_i8);
                    throw th;
                }
            }
            List list5 = list3;
            List list6 = uipun.whjgU.ADIKda;
            int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list6, 10));
            if (ABtCvv < 16) {
                ABtCvv = 16;
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(ABtCvv);
            for (Object obj7 : list6) {
                linkedHashMap3.put(((kwxop) obj7).f6rOkeW, obj7);
            }
            ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(list2, 10));
            Iterator it8 = list2.iterator();
            while (it8.hasNext()) {
                NgIcUzJPz ngIcUzJPz = (NgIcUzJPz) it8.next();
                String str = ngIcUzJPz.ezDzCv6;
                FloatBuffer floatBuffer = ngIcUzJPz.l844Z;
                kwxop kwxopVar = (kwxop) P70L5.EdgpIq(str, linkedHashMap3);
                int UI_i9 = floatBuffer == null ? 2 : 3;
                Iterator it9 = it8;
                int[] iArr3 = new int[UI_i9];
                LinkedHashMap linkedHashMap4 = linkedHashMap3;
                GLES20.glGenBuffers(UI_i9, iArr3, 0);
                kD6XDyk.rinpGNjq6(vgE25n5N.jaf6vzc1U(iArr3), arrayList5);
                FloatBuffer duplicate = ngIcUzJPz.f6rOkeW.duplicate();
                duplicate.position(0);
                GLES20.glBindBuffer(34962, iArr3[0]);
                GLES20.glBufferData(34962, duplicate.capacity() * 4, duplicate, 35044);
                ShortBuffer duplicate2 = ngIcUzJPz.whjgU.duplicate();
                duplicate2.position(0);
                GLES20.glBindBuffer(34963, iArr3[1]);
                GLES20.glBufferData(34963, duplicate2.capacity() * 2, duplicate2, 35044);
                if (floatBuffer != null) {
                    FloatBuffer duplicate3 = floatBuffer.duplicate();
                    duplicate3.position(0);
                    GLES20.glBindBuffer(34962, iArr3[2]);
                    shortBuffer = duplicate2;
                    GLES20.glBufferData(34962, duplicate3.capacity() * 4, duplicate3, 35044);
                } else {
                    shortBuffer = duplicate2;
                }
                if (GLES20.glGetError() != 0) {
                    throw new IllegalStateException("Model mesh upload failed");
                }
                FloatBuffer floatBuffer2 = floatBuffer;
                int i10 = iArr3[0];
                ShortBuffer shortBuffer2 = shortBuffer;
                int i11 = iArr3[1];
                int capacity = shortBuffer2.capacity();
                Map map4 = kwxopVar.l844Z;
                Map map5 = kwxopVar.l844Z;
                tvAmOQAiJ tvamoqaij3 = (tvAmOQAiJ) map4.get("baseColorTexture");
                int intValue = tvamoqaij3 != null ? ((Number) P70L5.EdgpIq(tvamoqaij3, linkedHashMap2)).intValue() : 0;
                tvAmOQAiJ tvamoqaij4 = (tvAmOQAiJ) map5.get("emissiveTexture");
                int intValue2 = tvamoqaij4 != null ? ((Number) P70L5.EdgpIq(tvamoqaij4, linkedHashMap2)).intValue() : 0;
                List list7 = Model3D_skFP3.f6rOkeW;
                List ICM9sxe = BVWVeKmIb.ICM9sxe(Model3D_skFP3.f6rOkeW, 2);
                ArrayList arrayList8 = new ArrayList();
                Iterator it10 = ICM9sxe.iterator();
                while (it10.hasNext()) {
                    FloatBuffer floatBuffer3 = floatBuffer2;
                    l9QR6 l9qr6 = (l9QR6) it10.next();
                    Iterator it11 = it10;
                    tvAmOQAiJ tvamoqaij5 = (tvAmOQAiJ) map5.get(l9qr6.f6rOkeW);
                    if (tvamoqaij5 != null) {
                        linkedHashMap = linkedHashMap2;
                        yluyeVar = new DataModel_yluye(l9qr6.f6rOkeW, P70L5.EdgpIq(tvamoqaij5, linkedHashMap2));
                    } else {
                        linkedHashMap = linkedHashMap2;
                        yluyeVar = null;
                    }
                    if (yluyeVar != null) {
                        arrayList8.add(yluyeVar);
                    }
                    it10 = it11;
                    floatBuffer2 = floatBuffer3;
                    linkedHashMap2 = linkedHashMap;
                }
                FloatBuffer floatBuffer4 = floatBuffer2;
                LinkedHashMap linkedHashMap5 = linkedHashMap2;
                Map M2b6zB = P70L5.M2b6zB(arrayList8);
                int i12 = floatBuffer4 == null ? 0 : iArr3[2];
                int i13 = ngIcUzJPz.HFMOOd6dn;
                GLRender_hcmnrU0q hcmnru0q = ngIcUzJPz.pCMOplmOO;
                arrayList7.add(new tCjCjJDw9(i10, i11, capacity, kwxopVar, intValue, intValue2, M2b6zB, i12, i13, hcmnru0q != null ? GLRender_Nah0nt.w1oFEcp8(hcmnru0q, Ads_z, arrayList5, arrayList6) : null));
                it8 = it9;
                linkedHashMap3 = linkedHashMap4;
                linkedHashMap2 = linkedHashMap5;
            }
            uipun.l844Z = arrayList7;
            if (f6ohoFf != null) {
                int[] iArr4 = new int[1];
                GLES20.glGetIntegerv(3379, iArr4, 0);
                int i14 = iArr4[0];
                int[] iArr5 = (int[]) f6ohoFf.f6rOkeW.K9OlLG;
                int length2 = ((iArr5.length + i14) - 1) / i14;
                int length3 = ((iArr5.length + length2) - 1) / length2;
                int i15 = length2 * 4;
                if (i15 > i14) {
                    throw new IllegalArgumentException("Joint palette exceeds texture size");
                }
                int[] iArr6 = new int[1];
                GLES20.glGenTextures(1, iArr6, 0);
                int i16 = iArr6[0];
                arrayList6.add(Integer.valueOf(i16));
                GLES20.glBindTexture(3553, i16);
                GLES20.glTexImage2D(3553, 0, Ads_z ? 34836 : 6408, i15, length3, 0, 6408, 5126, null);
                for (DataModel_yluye yluyeVar3 : oq9Xze3p.w1oFEcp8(new DataModel_yluye(10241, 9728), new DataModel_yluye(10240, 9728), new DataModel_yluye(10242, 33071), new DataModel_yluye(10243, 33071))) {
                    GLES20.glTexParameteri(3553, ((Number) yluyeVar3.ADIKda).intValue(), ((Number) yluyeVar3.AAWjF6fH).intValue());
                }
                uipun.ETXmI = f6ohoFf;
                Integer num = uipun.f6rOkeW.LyrUgTu;
                if (num == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                uipun.yzolvGg = new GIicG(f6ohoFf, num.intValue());
                list = list5;
                ArrayList arrayList9 = new ArrayList(vughN.nRQYckxJL(list, 10));
                Iterator it12 = list.iterator();
                while (it12.hasNext()) {
                    QdZT73 qdZT73 = ((NgIcUzJPz) it12.next()).UgSSdblux;
                    if (qdZT73 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    arrayList9.add(qdZT73);
                }
                uipun.v1apS = arrayList9;
                uipun.kYyJL6z = EffectDef_mkhcLAB.ABtCvv(arrayList9);
                uipun.LyrUgTu = i16;
                uipun.qLct9R1Ik = length2;
                uipun.wZgCypW = ByteBuffer.allocateDirect(length2 * length3 * 64).order(ByteOrder.nativeOrder()).asFloatBuffer();
            } else {
                list = list5;
            }
            if (GLES20.glGetError() != 0) {
                throw new IllegalStateException("Model upload failed");
            }
            ArrayList arrayList10 = new ArrayList(vughN.nRQYckxJL(list, 10));
            Iterator it13 = list.iterator();
            while (it13.hasNext()) {
                arrayList10.add(((NgIcUzJPz) it13.next()).ul9uLJUM);
            }
            uipun.ADIKda = arrayList10;
            uipun.wG8XtF = suirMGP.l844Z;
            uipun.AAWjF6fH = j11;
            return RHta768t.f6rOkeW;
        } catch (Throwable th2) {
            GLES20.glDeleteBuffers(arrayList5.size(), BVWVeKmIb.VlVBNV4cW(arrayList5), 0);
            GLES20.glDeleteTextures(arrayList6.size(), BVWVeKmIb.VlVBNV4cW(arrayList6), 0);
            uipun.l844Z = null;
            uipun.ETXmI = null;
            uipun.yzolvGg = null;
            uipun.LyrUgTu = 0;
            uipun.wZgCypW = null;
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v128, types: [bcOBOeMNL] */
    /* JADX WARN: Type inference failed for: r25v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v31, types: [dLG4I] */
    /* JADX WARN: Type inference failed for: r5v43, types: [java.lang.Object] */
    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Object obj;
        nyPG7 nypg7;
        String str;
        HZG6iE9 hZG6iE9;
        Graphics_IEu2ot iEu2ot;
        Bitmap bitmap;
        GWVbJ gWVbJ;
        Object obj2;
        Object obj3;
        int i;
        List list;
        List<kQodHQ> list2;
        int i2 = this.ADIKda;
        float f = TimelineKeyframeEngine.ezDzCv6;
        int i3 = 0;
        int i4 = 1;
        Skjdi skjdi = null;
        wrznDVW wrzndvw = null;
        switch (i2) {
            case 0:
                return new mRYsLmT((psoBTDn) ((de0C1i) this.ETXmI).getValue(), (r6tv99dhV) this.AAWjF6fH, (Timeline_DK9QFO) this.QVd7WzeM);
            case 1:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) this.QVd7WzeM;
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) this.ETXmI;
                if (Timeline_G5BExk.uvZhFkX(bcoboemnl)) {
                    bcoboemnl.setValue(Boolean.FALSE);
                } else {
                    String str2 = (String) bcoboemnl2.getValue();
                    if (str2 != null && !ku1ncc8j.contains(str2)) {
                        ku1ncc8j.add(str2);
                    }
                    bcoboemnl.setValue(Boolean.TRUE);
                }
                return RHta768t.f6rOkeW;
            case 2:
                wrznDVW wrzndvw2 = (wrznDVW) this.AAWjF6fH;
                crDOFXJO crdofxjo = (crDOFXJO) this.QVd7WzeM;
                DataModel_ku1nCC8J ku1ncc8j2 = (DataModel_ku1nCC8J) this.ETXmI;
                String str3 = wrzndvw2.f6rOkeW;
                t1 t1Var = crdofxjo.ADIKda;
                if (!(t1Var.QVd7WzeM() instanceof Qr78hTiLm)) {
                    ListIterator listIterator = ku1ncc8j2.listIterator();
                    while (true) {
                        l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                        if (l3yuamda6.hasNext()) {
                            obj = l3yuamda6.next();
                            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str3)) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    wrznDVW wrzndvw3 = (wrznDVW) obj;
                    BR5hKZl9 bR5hKZl9 = wrzndvw3 != null ? wrzndvw3.ul9uLJUM : null;
                    FLGIkr fLGIkr = bR5hKZl9 instanceof FLGIkr ? (FLGIkr) bR5hKZl9 : null;
                    LQRhjGo lQRhjGo = (fLGIkr == null || (nypg7 = fLGIkr.ADIKda) == null) ? null : nypg7.pCMOplmOO;
                    t1Var.yzolvGg(str3);
                    if (lQRhjGo == null) {
                        lQRhjGo = t1.wZgCypW;
                    }
                    ((DataModel_V5wTnZ) t1Var.yzolvGg).setValue(lQRhjGo);
                    ((DataModel_V5wTnZ) t1Var.ETXmI).setValue(Boolean.TRUE);
                }
                return RHta768t.f6rOkeW;
            case 3:
                wrznDVW wrzndvw4 = (wrznDVW) this.AAWjF6fH;
                DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) this.ETXmI;
                rdgezzxe.ADIKda(3);
                bcoboemnl3.setValue((wrzndvw4 != null ? wrzndvw4.ul9uLJUM : null) instanceof uPkbNEF ? K0ByhRNIW.wZgCypW : K0ByhRNIW.LyrUgTu);
                return RHta768t.f6rOkeW;
            case 4:
                ((HZG6iE9) ((bcOBOeMNL) this.ETXmI).getValue()).invoke(((MnRVUi) this.AAWjF6fH).f6rOkeW, (String) this.QVd7WzeM);
                return RHta768t.f6rOkeW;
            case 5:
                ((HZG6iE9) this.AAWjF6fH).invoke(((MnRVUi) this.QVd7WzeM).f6rOkeW, ((byduVZTB) this.ETXmI).f6rOkeW);
                return RHta768t.f6rOkeW;
            case 6:
                UI_un0 un0Var = (UI_un0) this.AAWjF6fH;
                ((dLG4I) un0Var.ETXmI).invoke(EffectDef_uz.BeCsUfuE((String) un0Var.QVd7WzeM, ((HyAptSK) this.QVd7WzeM).ul9uLJUM(), (String) this.ETXmI));
                return RHta768t.f6rOkeW;
            case 7:
                ((dLG4I) this.AAWjF6fH).invoke(oV6mVb.f6rOkeW((oV6mVb) this.QVd7WzeM, (ou8pz) this.ETXmI, TimelineKeyframeEngine.ezDzCv6, 2));
                return RHta768t.f6rOkeW;
            case 8:
                OtmiHZcyb otmiHZcyb = (OtmiHZcyb) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) this.ETXmI;
                try {
                    new File(otmiHZcyb.f6rOkeW).delete();
                } catch (Throwable unused) {
                }
                bcoboemnl4.setValue(null);
                bcoboemnl5.setValue(Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
                return RHta768t.f6rOkeW;
            case 9:
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) this.QVd7WzeM;
                DataModel_rDGEZzxE rdgezzxe2 = (DataModel_rDGEZzxE) this.ETXmI;
                Integer num = (Integer) bcoboemnl6.getValue();
                if (num != null) {
                    int intValue = num.intValue();
                    VideoView videoView = (VideoView) bcoboemnl7.getValue();
                    if (videoView != null) {
                        videoView.seekTo(intValue);
                    }
                    rdgezzxe2.ADIKda(intValue);
                }
                bcoboemnl6.setValue(null);
                return RHta768t.f6rOkeW;
            case 10:
                ((bcOBOeMNL) this.ETXmI).setValue(new s19Jz0K(((uJmfAWFeB) ((KLmcl) this.AAWjF6fH)).f6rOkeW, (Fqod6) this.QVd7WzeM));
                return RHta768t.f6rOkeW;
            case 11:
                eJq77r6rn ejq77r6rn = (eJq77r6rn) this.AAWjF6fH;
                ?? r2 = (dLG4I) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) this.ETXmI;
                Zmx3Uz2p f6rOkeW = ((PoseTrack_K6gFHH5XA) ejq77r6rn).f6rOkeW();
                if (f6rOkeW != null && (str = f6rOkeW.AAWjF6fH) != null) {
                    String str4 = str.length() > 0 ? str : null;
                    if (str4 != null) {
                        bcoboemnl8.setValue(new TYxuuP(4, daAp3zg.whjgU, str4));
                        r2.invoke(str4);
                    }
                }
                return RHta768t.f6rOkeW;
            case 12:
                m9q5Xn8 m9q5xn8 = (m9q5Xn8) this.AAWjF6fH;
                OeH2scV0n oeH2scV0n = (OeH2scV0n) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) this.ETXmI;
                qJaJxNsSv qjajxnssv = qJaJxNsSv.f6rOkeW;
                if (EffectDef_kpF3wsvz.efpUr(m9q5xn8, qjajxnssv)) {
                    oeH2scV0n.f6rOkeW();
                } else if (m9q5xn8 instanceof kZP27GF) {
                    bcoboemnl9.setValue(qjajxnssv);
                } else if (m9q5xn8 instanceof a07sUSkW) {
                    bcoboemnl9.setValue(new kZP27GF(((a07sUSkW) m9q5xn8).f6rOkeW));
                } else if (m9q5xn8 instanceof sOUIo) {
                    bcoboemnl9.setValue(new kZP27GF(((sOUIo) m9q5xn8).f6rOkeW));
                } else {
                    if (!(m9q5xn8 instanceof D4PFovZdz)) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                    bcoboemnl9.setValue(((D4PFovZdz) m9q5xn8).UgSSdblux);
                }
                return RHta768t.f6rOkeW;
            case 13:
                dLG4I dlg4i = (dLG4I) this.AAWjF6fH;
                dxk4a dxk4aVar = (dxk4a) this.QVd7WzeM;
                ((bcOBOeMNL) this.ETXmI).setValue(null);
                dlg4i.invoke(Timeline_xc1.LjzdkTaiR(dxk4aVar.f6rOkeW));
                return RHta768t.f6rOkeW;
            case 14:
                DataModel_cC6426 cc6426 = (DataModel_cC6426) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl10 = (bcOBOeMNL) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl11 = (bcOBOeMNL) this.ETXmI;
                if (!((List) bcoboemnl10.getValue()).isEmpty()) {
                    cc6426.ADIKda(0L);
                    bcoboemnl11.setValue(Boolean.TRUE);
                }
                return RHta768t.f6rOkeW;
            case 15:
                GLRender_JSgGb7 jSgGb7 = (GLRender_JSgGb7) this.AAWjF6fH;
                wrznDVW wrzndvw5 = (wrznDVW) this.QVd7WzeM;
                yNf4kkN ynf4kkn = (yNf4kkN) this.ETXmI;
                try {
                    if (!jSgGb7.ezDzCv6.UhKhm3qDn && (hZG6iE9 = jSgGb7.ezDzCv6.udFZ2CUi) != null && (iEu2ot = (Graphics_IEu2ot) hZG6iE9.invoke(wrzndvw5, Float.valueOf(0.05f))) != null && (bitmap = iEu2ot.f6rOkeW) != null) {
                        bitmap.recycle();
                    }
                    jSgGb7.ABtCvv.remove(ynf4kkn);
                    jSgGb7.ADIKda.ul9uLJUM();
                    return RHta768t.f6rOkeW;
                } catch (Throwable th) {
                    jSgGb7.ABtCvv.remove(ynf4kkn);
                    jSgGb7.ADIKda.ul9uLJUM();
                    throw th;
                }
            case 16:
                RYpepIW rYpepIW = (RYpepIW) this.AAWjF6fH;
                PoseTrack_PGGFC5a1 pGGFC5a1 = (PoseTrack_PGGFC5a1) this.QVd7WzeM;
                elyh0W elyh0w = (elyh0W) this.ETXmI;
                gRf9DDm grf9ddm = (gRf9DDm) rYpepIW.getValue();
                return new qVxVfL(pGGFC5a1, grf9ddm, elyh0w, new WorkMgr_w0((yLL1s) pGGFC5a1.l844Z.UgSSdblux.getValue(), grf9ddm));
            case 17:
                dLG4I dlg4i2 = (dLG4I) this.AAWjF6fH;
                jKjpnh jkjpnh = (jKjpnh) this.QVd7WzeM;
                ((bcOBOeMNL) this.ETXmI).setValue(Boolean.FALSE);
                dlg4i2.invoke(jkjpnh);
                return RHta768t.f6rOkeW;
            case 18:
                dBb5moj dbb5moj = (dBb5moj) this.AAWjF6fH;
                umLoksz umloksz = (umLoksz) this.QVd7WzeM;
                dBb5moj dbb5moj2 = (dBb5moj) this.ETXmI;
                if (((Boolean) ((dLG4I) dbb5moj.ul9uLJUM.ul9uLJUM).invoke(tCoDq.AAWjF6fH)).booleanValue()) {
                    EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new sWlSqX(dbb5moj2, skjdi, 6), 3);
                }
                return Boolean.TRUE;
            case 19:
                hCqrQxGr hcqrqxgr = (hCqrQxGr) this.AAWjF6fH;
                GLRender_lv1 lv1Var = (GLRender_lv1) this.QVd7WzeM;
                hzOIza hzoiza = (hzOIza) this.ETXmI;
                lv1Var.getClass();
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                int i5 = iArr[0];
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, i5);
                int[] iArr2 = new int[1];
                GLES20.glGetIntegerv(3317, iArr2, 0);
                int i6 = iArr2[0];
                try {
                    GLES20.glPixelStorei(3317, 1);
                    ByteBuffer put = ByteBuffer.allocateDirect(hzoiza.ezDzCv6.length).put(hzoiza.ezDzCv6);
                    put.position(0);
                    GLES20.glTexImage2D(3553, 0, 6408, hzoiza.f6rOkeW, hzoiza.whjgU, 0, 6408, 5121, put);
                    GLES20.glPixelStorei(3317, i6);
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glTexParameteri(3553, 10240, 9729);
                    GLES20.glTexParameteri(3553, 10242, 33071);
                    GLES20.glTexParameteri(3553, 10243, 33071);
                    int glGetError = GLES20.glGetError();
                    if (glGetError == 0) {
                        hcqrqxgr.ezDzCv6 = i5;
                        return RHta768t.f6rOkeW;
                    }
                    GLES20.glDeleteTextures(1, new int[]{i5}, 0);
                    EffectDef_ahYTF0COw.u7AVZt5(16);
                    String num2 = Integer.toString(glGetError, 16);
                    num2.getClass();
                    throw new IllegalStateException("environment texture upload failed: 0x".concat(num2).toString());
                } catch (Throwable th2) {
                    GLES20.glPixelStorei(3317, i6);
                    throw th2;
                }
            case 20:
                GWVbJ gWVbJ2 = (GWVbJ) this.AAWjF6fH;
                GLRender_q04aYW q04ayw = (GLRender_q04aYW) this.QVd7WzeM;
                SM6IXxI sM6IXxI = (SM6IXxI) this.ETXmI;
                if (gWVbJ2 != null) {
                    gWVbJ2.ezDzCv6(sM6IXxI);
                    return gWVbJ2;
                }
                y7TgmE y7tgme = q04ayw.BeCsUfuE;
                LinkedHashMap linkedHashMap = (LinkedHashMap) y7tgme.ezDzCv6;
                s2M3Pjp s2m3pjp = (s2M3Pjp) linkedHashMap.remove(sM6IXxI);
                if (s2m3pjp != null) {
                    linkedHashMap.put(sM6IXxI, s2m3pjp);
                    s2m3pjp.whjgU.whjgU();
                    gWVbJ = s2m3pjp.f6rOkeW;
                } else {
                    gWVbJ = null;
                }
                if (gWVbJ != null) {
                    return gWVbJ;
                }
                while (!linkedHashMap.isEmpty()) {
                    if (linkedHashMap.size() < 3) {
                        Set keySet = linkedHashMap.keySet();
                        keySet.getClass();
                        Iterator it = keySet.iterator();
                        long j = 0;
                        while (it.hasNext()) {
                            j += ((SM6IXxI) it.next()).f6rOkeW();
                        }
                        if (sM6IXxI.f6rOkeW() + j <= y7tgme.f6rOkeW) {
                            GWVbJ gWVbJ3 = new GWVbJ((GLRender_lg0) y7tgme.whjgU);
                            gWVbJ3.ezDzCv6(sM6IXxI);
                            g50 g50Var = new g50();
                            s2M3Pjp s2m3pjp2 = new s2M3Pjp(gWVbJ3, g50Var);
                            g50Var.whjgU();
                            linkedHashMap.put(sM6IXxI, s2m3pjp2);
                            return gWVbJ3;
                        }
                    }
                    Set entrySet = linkedHashMap.entrySet();
                    entrySet.getClass();
                    Iterator it2 = entrySet.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj2 = it2.next();
                            if (!((s2M3Pjp) ((Map.Entry) obj2).getValue()).whjgU.whjgU) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    Map.Entry entry = (Map.Entry) obj2;
                    if (entry == null) {
                        Set entrySet2 = linkedHashMap.entrySet();
                        entrySet2.getClass();
                        Object vMWSEP5G = BVWVeKmIb.vMWSEP5G(entrySet2);
                        vMWSEP5G.getClass();
                        entry = (Map.Entry) vMWSEP5G;
                    }
                    linkedHashMap.remove(entry.getKey());
                    ((s2M3Pjp) entry.getValue()).f6rOkeW.whjgU();
                }
                GWVbJ gWVbJ32 = new GWVbJ((GLRender_lg0) y7tgme.whjgU);
                gWVbJ32.ezDzCv6(sM6IXxI);
                g50 g50Var2 = new g50();
                s2M3Pjp s2m3pjp22 = new s2M3Pjp(gWVbJ32, g50Var2);
                g50Var2.whjgU();
                linkedHashMap.put(sM6IXxI, s2m3pjp22);
                return gWVbJ32;
            case 21:
                return ul9uLJUM();
            case 22:
                PXmJg pXmJg = (PXmJg) this.AAWjF6fH;
                GLRender_q04aYW q04ayw2 = (GLRender_q04aYW) this.QVd7WzeM;
                daMj3 damj3 = (daMj3) this.ETXmI;
                if (pXmJg.ADIKda != null) {
                    uIPuN uipun = damj3.ezDzCv6;
                    float f2 = pXmJg.ul9uLJUM;
                    PoseTrack_oXtxfp9 oxtxfp9 = pXmJg.l844Z;
                    q04ayw2.getClass();
                    GLRender_q04aYW.udFZ2CUi(uipun, f2, oxtxfp9);
                }
                GLES20.glActiveTexture(33984);
                return RHta768t.f6rOkeW;
            case 23:
                lSDO98 lsdo98 = (lSDO98) this.AAWjF6fH;
                tvAmOQAiJ tvamoqaij = (tvAmOQAiJ) this.QVd7WzeM;
                OeH2scV0n oeH2scV0n2 = (OeH2scV0n) this.ETXmI;
                lSDO98 LjzdkTaiR = Timeline_lEaEuxc.LjzdkTaiR(lsdo98, tvamoqaij);
                oeH2scV0n2.f6rOkeW();
                return LjzdkTaiR;
            case 24:
                BNCXrIt bNCXrIt = (BNCXrIt) this.AAWjF6fH;
                GJCoMO1Io gJCoMO1Io = (GJCoMO1Io) this.QVd7WzeM;
                OeH2scV0n oeH2scV0n3 = (OeH2scV0n) this.ETXmI;
                List list3 = Model3D_kWqxv.f6rOkeW;
                bNCXrIt.getClass();
                String str5 = bNCXrIt.ADIKda;
                float f3 = bNCXrIt.pCMOplmOO;
                oeH2scV0n3.getClass();
                float f4 = bNCXrIt.UgSSdblux;
                double d = f4 / 200.0f;
                DataModel_yluye ezDzCv6 = Model3D_kWqxv.ezDzCv6(bNCXrIt, gJCoMO1Io);
                float floatValue = ((Number) ezDzCv6.ADIKda).floatValue();
                float floatValue2 = ((Number) ezDzCv6.AAWjF6fH).floatValue();
                float f5 = bNCXrIt.HFMOOd6dn;
                Ca20GQFeq ca20GQFeq = new Ca20GQFeq(f5, new float[]{TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, floatValue, floatValue2}, null);
                ArrayList arrayList = gJCoMO1Io.f6rOkeW;
                int size = arrayList.size();
                int i7 = 0;
                int Ads_i8 = 0;
                while (i7 < size) {
                    Object obj4 = arrayList.get(i7);
                    i7++;
                    int UI_i9 = Ads_i8 + 1;
                    if (Ads_i8 < 0) {
                        ?? r25 = skjdi;
                        oq9Xze3p.Je7HgT();
                        throw r25;
                    }
                    gJkQW gjkqw = (gJkQW) obj4;
                    oeH2scV0n3.f6rOkeW();
                    float f6 = f;
                    Skjdi skjdi2 = skjdi;
                    OeH2scV0n oeH2scV0n4 = oeH2scV0n3;
                    Iterator it3 = oq9Xze3p.w1oFEcp8((ogxSu6wQ) ca20GQFeq.ul9uLJUM, (ogxSu6wQ) ca20GQFeq.l844Z, (ogxSu6wQ) ca20GQFeq.UgSSdblux).iterator();
                    while (it3.hasNext()) {
                        ogxSu6wQ ogxsu6wq = (ogxSu6wQ) it3.next();
                        ogxsu6wq.ezDzCv6.add(new DataModel_yluye(Integer.valueOf(ogxsu6wq.whjgU.ezDzCv6), Integer.valueOf(Ads_i8)));
                        it3 = it3;
                        f5 = f5;
                    }
                    float UI_f7 = f5;
                    float f8 = gjkqw.whjgU;
                    ct5DDcp ct5ddcp = gjkqw.f6rOkeW;
                    final double d2 = f8 - gJCoMO1Io.whjgU;
                    final double d3 = gjkqw.ezDzCv6 - gJCoMO1Io.ezDzCv6;
                    final double d4 = d;
                    HZG6iE9 hZG6iE92 = new HZG6iE9() { // from class: yGrsGMV
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj5, Object obj6) {
                            double doubleValue = ((Double) obj5).doubleValue();
                            double doubleValue2 = ((Double) obj6).doubleValue();
                            double d5 = doubleValue + d2;
                            double d6 = d4;
                            return new DataModel_yluye(Float.valueOf((float) (d5 * d6)), Float.valueOf((float) ((doubleValue2 + d3) * d6)));
                        }
                    };
                    if (f3 <= f6 || UI_f7 <= f6) {
                        ca20GQFeq.whjgU(ct5ddcp.f6rOkeW(), hZG6iE92);
                    } else {
                        ca20GQFeq.ezDzCv6(YYuRW.ul9uLJUM(ct5ddcp, f3 * 200.0f, str5), f3 * f4, str5, hZG6iE92);
                    }
                    Ads_i8 = UI_i9;
                    d = d4;
                    f = f6;
                    skjdi = skjdi2;
                    oeH2scV0n3 = oeH2scV0n4;
                    f5 = UI_f7;
                }
                return ca20GQFeq.ADIKda();
            case 25:
                bcOBOeMNL bcoboemnl12 = (bcOBOeMNL) this.AAWjF6fH;
                kZy9MHOj kzy9mhoj = (kZy9MHOj) this.QVd7WzeM;
                ?? r0 = (bcOBOeMNL) this.ETXmI;
                vO6l5LZj vo6l5lzj = (vO6l5LZj) bcoboemnl12.getValue();
                ArrayList arrayList2 = vo6l5lzj.f6rOkeW.ezDzCv6;
                int size2 = arrayList2.size();
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (i10 < size2) {
                        Object obj5 = arrayList2.get(i10);
                        i10++;
                        if (((kZy9MHOj) obj5).f6rOkeW != kzy9mhoj.f6rOkeW) {
                            i11++;
                        }
                    } else {
                        i11 = -1;
                    }
                }
                kZy9MHOj kzy9mhoj2 = (kZy9MHOj) BVWVeKmIb.rhcemTaC(vo6l5lzj.f6rOkeW.ezDzCv6, i11);
                GXIrryl0 gXIrryl0 = kzy9mhoj2 != null ? new GXIrryl0(vo6l5lzj.f6rOkeW(kzy9mhoj2.whjgU, kzy9mhoj2.ezDzCv6, vo6l5lzj.ezDzCv6(i11))) : null;
                if (gXIrryl0 != null && EffectDef_s4.vw9q9qHLp(gXIrryl0.f6rOkeW)) {
                    r0.setValue(gXIrryl0);
                }
                if (gXIrryl0 == null || !EffectDef_s4.vw9q9qHLp(gXIrryl0.f6rOkeW)) {
                    return null;
                }
                return gXIrryl0;
            case 26:
                mZqYa7MrZ mzqya7mrz = (mZqYa7MrZ) this.AAWjF6fH;
                yCstJF ycstjf = (yCstJF) this.QVd7WzeM;
                PvaL6uX pvaL6uX = (PvaL6uX) this.ETXmI;
                if (mzqya7mrz != null) {
                    ycstjf.f6rOkeW(ycstjf.ezDzCv6(mzqya7mrz) - ycstjf.rGxYDgGQl);
                }
                List wG8XtF = ModelVideoImportPipeline.wG8XtF(ycstjf, null, ycstjf.rGxYDgGQl, null);
                PoseTrack_uDzdL5 udzdl5 = (PoseTrack_uDzdL5) BVWVeKmIb.NrZbcH(wG8XtF);
                Integer num3 = udzdl5 != null ? udzdl5.f6rOkeW : null;
                List K9OlLG = pvaL6uX.K9OlLG(num3);
                if (num3 != null && !K9OlLG.isEmpty()) {
                    PoseTrack_uDzdL5 udzdl52 = (PoseTrack_uDzdL5) BVWVeKmIb.K54fJgGL(K9OlLG);
                    List ICM9sxe = BVWVeKmIb.ICM9sxe(K9OlLG, 1);
                    udzdl52.getClass();
                    K9OlLG = BVWVeKmIb.UwABhz(ICM9sxe, Timeline_xc1.LjzdkTaiR(new PoseTrack_uDzdL5(null, num3)));
                }
                return BVWVeKmIb.UwABhz(K9OlLG, wG8XtF);
            case 27:
                AdiWBdA adiWBdA = (AdiWBdA) this.AAWjF6fH;
                wrznDVW wrzndvw6 = (wrznDVW) this.QVd7WzeM;
                clnTCv2M clntcv2m = (clnTCv2M) this.ETXmI;
                String str6 = wrzndvw6.f6rOkeW;
                adiWBdA.getClass();
                str6.getClass();
                clntcv2m.getClass();
                WcEWMG wcEWMG = adiWBdA.f6rOkeW;
                ListIterator listIterator2 = wcEWMG.f6rOkeW.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                    if (l3yuamda62.hasNext()) {
                        ?? next = l3yuamda62.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) next).f6rOkeW, str6)) {
                            wrzndvw = next;
                        }
                    }
                }
                wrznDVW wrzndvw7 = wrzndvw;
                if (wrzndvw7 != null && adiWBdA.f6rOkeW(wrzndvw7, 7, clntcv2m)) {
                    Set f14kZkD = BVWVeKmIb.f14kZkD(PoseTrack_HQZUzW.nccOKIk2y(wcEWMG.f6rOkeW));
                    List w1oFEcp8 = oq9Xze3p.w1oFEcp8(AdiWBdA.ADIKda(f14kZkD, clntcv2m.pr4YnSygx(), -30.0f, 30.0f, TimelineKeyframeEngine.ezDzCv6), AdiWBdA.ADIKda(f14kZkD, clntcv2m.PQh0UtMVR(), -30.0f, 30.0f, TimelineKeyframeEngine.ezDzCv6), AdiWBdA.ADIKda(f14kZkD, clntcv2m.Nm2t6(), -30.0f, 30.0f, TimelineKeyframeEngine.ezDzCv6), AdiWBdA.ADIKda(f14kZkD, clntcv2m.kStmBj4F(), TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f), AdiWBdA.ADIKda(f14kZkD, clntcv2m.VV7AWSP(), TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f), AdiWBdA.ADIKda(f14kZkD, clntcv2m.Txec8rBhB(), TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6), AdiWBdA.ADIKda(f14kZkD, clntcv2m.Eb9nqq(), -10.0f, 10.0f, TimelineKeyframeEngine.ezDzCv6));
                    Object ADIKda = wcEWMG.ADIKda();
                    wcEWMG.AAWjF6fH(str6, new pck673Gn(w1oFEcp8, 5));
                    wcEWMG.whjgU(ADIKda);
                    GkvO8DQb gkvO8DQb = adiWBdA.whjgU;
                    String str7 = ((fGWhN) BVWVeKmIb.K54fJgGL(w1oFEcp8)).f6rOkeW;
                    str7.getClass();
                    gkvO8DQb.l844Z("param:" + str7 + ":value");
                }
                return RHta768t.f6rOkeW;
            case 28:
                OeH2scV0n oeH2scV0n5 = (OeH2scV0n) this.AAWjF6fH;
                AdiWBdA adiWBdA2 = (AdiWBdA) this.QVd7WzeM;
                yGGlq ygglq = (yGGlq) this.ETXmI;
                oeH2scV0n5.f6rOkeW();
                m4qo7DR m4qo7dr = (m4qo7DR) ygglq;
                String str8 = m4qo7dr.f6rOkeW;
                String str9 = m4qo7dr.whjgU;
                GkvO8DQb gkvO8DQb2 = adiWBdA2.whjgU;
                str8.getClass();
                str9.getClass();
                WcEWMG wcEWMG2 = adiWBdA2.f6rOkeW;
                ListIterator listIterator3 = wcEWMG2.f6rOkeW.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator3;
                    if (l3yuamda63.hasNext()) {
                        obj3 = l3yuamda63.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj3).f6rOkeW, str8)) {
                        }
                    } else {
                        obj3 = null;
                    }
                }
                wrznDVW wrzndvw8 = (wrznDVW) obj3;
                if (wrzndvw8 != null) {
                    eCD0vO1o ecd0vo1o = wrzndvw8.VqSO4Lt;
                    if ((ecd0vo1o != null ? ecd0vo1o.ezDzCv6(str9) : null) != null) {
                        String VqSO4Lt = H6OWkXZ5h.VqSO4Lt("param:", str9, ":value");
                        Object ADIKda2 = wcEWMG2.ADIKda();
                        wcEWMG2.AAWjF6fH(str8, new dJXlO9avQ(str9, i3));
                        DataModel_ku1nCC8J ku1ncc8j3 = wcEWMG2.f6rOkeW;
                        ArrayList arrayList3 = new ArrayList();
                        ListIterator listIterator4 = ku1ncc8j3.listIterator();
                        while (true) {
                            l3YuaMdA6 l3yuamda64 = (l3YuaMdA6) listIterator4;
                            if (l3yuamda64.hasNext()) {
                                Object next2 = l3yuamda64.next();
                                wrznDVW wrzndvw9 = (wrznDVW) next2;
                                FibivntCh fibivntCh = wrzndvw9.qLct9R1Ik;
                                if (fibivntCh != null && (list2 = fibivntCh.f6rOkeW) != null && !list2.isEmpty()) {
                                    for (kQodHQ kqodhq : list2) {
                                        i = i3;
                                        if (!EffectDef_kpF3wsvz.efpUr(kqodhq.whjgU, str9) && !EffectDef_kpF3wsvz.efpUr(kqodhq.ul9uLJUM, str9)) {
                                            i3 = i;
                                        }
                                        arrayList3.add(next2);
                                        i3 = i;
                                    }
                                }
                                i = i3;
                                FibivntCh fibivntCh2 = wrzndvw9.qLct9R1Ik;
                                if (fibivntCh2 != null && (list = fibivntCh2.whjgU) != null && !list.isEmpty()) {
                                    Iterator it4 = list.iterator();
                                    while (it4.hasNext()) {
                                        if (EffectDef_kpF3wsvz.efpUr(((WnMok) it4.next()).f6rOkeW, str9)) {
                                            arrayList3.add(next2);
                                        }
                                    }
                                }
                                i3 = i;
                            } else {
                                int i12 = i3;
                                ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
                                int size3 = arrayList3.size();
                                int i13 = i12;
                                while (i13 < size3) {
                                    Object obj6 = arrayList3.get(i13);
                                    i13++;
                                    arrayList4.add(((wrznDVW) obj6).f6rOkeW);
                                }
                                int size4 = arrayList4.size();
                                int i14 = i12;
                                while (i14 < size4) {
                                    Object obj7 = arrayList4.get(i14);
                                    i14++;
                                    wcEWMG2.AAWjF6fH((String) obj7, new dJXlO9avQ(str9, i4));
                                }
                                adiWBdA2.VqSO4Lt(str8, VqSO4Lt, iSrlW8ZYG.ADIKda);
                                wcEWMG2.ezDzCv6.ul9uLJUM(str8, VqSO4Lt);
                                wcEWMG2.whjgU(ADIKda2);
                                if (EffectDef_kpF3wsvz.efpUr((String) gkvO8DQb2.whjgU.getValue(), VqSO4Lt)) {
                                    gkvO8DQb2.l844Z(null);
                                }
                            }
                        }
                    }
                }
                return RHta768t.f6rOkeW;
            default:
                OeH2scV0n oeH2scV0n6 = (OeH2scV0n) this.AAWjF6fH;
                dLG4I dlg4i3 = (dLG4I) this.QVd7WzeM;
                Iobgjo iobgjo = (Iobgjo) this.ETXmI;
                oeH2scV0n6.f6rOkeW();
                dlg4i3.invoke(iobgjo.f6rOkeW);
                return RHta768t.f6rOkeW;
        }
    }
}
