package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import com.alluka.keyflawx.playback.PlaybackScrubHelper;
import java.Ads_io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class BRbRmh4 {
    public final HashMap AAWjF6fH;
    public final HashMap ADIKda;
    public final GLRender_N2FX9 ETXmI;
    public Thread HFMOOd6dn;
    public volatile boolean QVd7WzeM;
    public volatile AudioTrack UgSSdblux;
    public final int ezDzCv6;
    public final HashSet f6rOkeW;
    public volatile boolean l844Z;
    public volatile zDpElX pCMOplmOO;
    public final AtomicReference ul9uLJUM;
    public final int whjgU;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BRbRmh4(Context context) {
        Object qTFpCLH;
        String property;
        Object valueOf;
        Integer num;
        int i;
        GZJKf1Pc.ezDzCv6(context);
        this.f6rOkeW = new HashSet();
        Object systemService = context.getApplicationContext().getSystemService("audio");
        Integer num2 = null;
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager != null) {
            try {
                property = audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            if (property != null) {
                valueOf = Integer.valueOf(Integer.parseInt(property));
                qTFpCLH = valueOf;
                num = (Integer) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
                if (num != null) {
                    int intValue = num.intValue();
                    if (8000 <= intValue && intValue < 192001) {
                        num2 = num;
                    }
                    if (num2 != null) {
                        i = num2.intValue();
                        this.whjgU = i;
                        int i2 = (i * 20) / 1000;
                        this.ezDzCv6 = i2 < 64 ? 64 : i2;
                        this.ul9uLJUM = new AtomicReference(new YeGQBPlQ(iSrlW8ZYG.ADIKda, 0L, false, 0L));
                        this.ADIKda = new HashMap();
                        this.AAWjF6fH = new HashMap();
                        this.ETXmI = new GLRender_N2FX9(3, this);
                        PlaybackScrubHelper.setAudioEngine(this);
                    }
                }
                i = 48000;
                this.whjgU = i;
                int i22 = (i * 20) / 1000;
                this.ezDzCv6 = i22 < 64 ? 64 : i22;
                this.ul9uLJUM = new AtomicReference(new YeGQBPlQ(iSrlW8ZYG.ADIKda, 0L, false, 0L));
                this.ADIKda = new HashMap();
                this.AAWjF6fH = new HashMap();
                this.ETXmI = new GLRender_N2FX9(3, this);
                PlaybackScrubHelper.setAudioEngine(this);
            }
        }
        valueOf = null;
        qTFpCLH = valueOf;
        num = (Integer) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
        if (num != null) {
        }
        i = 48000;
        this.whjgU = i;
        int i222 = (i * 20) / 1000;
        this.ezDzCv6 = i222 < 64 ? 64 : i222;
        this.ul9uLJUM = new AtomicReference(new YeGQBPlQ(iSrlW8ZYG.ADIKda, 0L, false, 0L));
        this.ADIKda = new HashMap();
        this.AAWjF6fH = new HashMap();
        this.ETXmI = new GLRender_N2FX9(3, this);
        PlaybackScrubHelper.setAudioEngine(this);
    }

    public static final void ezDzCv6(DataModel_fWKegs fwkegs, DataModel_fWKegs fwkegs2, DataModel_fWKegs fwkegs3, DataModel_fWKegs fwkegs4, DataModel_fWKegs fwkegs5, BRbRmh4 bRbRmh4, DataModel_fWKegs fwkegs6, DataModel_fWKegs fwkegs7, DataModel_fWKegs fwkegs8, DataModel_fWKegs fwkegs9, DataModel_fWKegs fwkegs10, DataModel_fWKegs fwkegs11, HashMap hashMap, Graphics_dVNAZ1rfE dvnaz1rfe, YeGQBPlQ yeGQBPlQ, String str) {
        long nanoTime = System.nanoTime();
        long j = yeGQBPlQ.whjgU;
        long j2 = nanoTime - yeGQBPlQ.ul9uLJUM;
        if (j2 < 0) {
            j2 = 0;
        }
        long j3 = (j2 / 1000000) + j;
        fwkegs.ADIKda = 0L;
        fwkegs2.ADIKda = fwkegs3.ADIKda;
        fwkegs4.ADIKda = 0L;
        fwkegs5.ADIKda = ((fwkegs3.ADIKda + j3) * bRbRmh4.whjgU) / 1000;
        fwkegs6.ADIKda = j3;
        fwkegs7.ADIKda = nanoTime;
        fwkegs8.ADIKda = 0L;
        fwkegs9.ADIKda = SystemClock.uptimeMillis();
        fwkegs10.ADIKda = -1L;
        fwkegs11.ADIKda = -1L;
        hashMap.clear();
        dvnaz1rfe.AAWjF6fH = -1L;
        dvnaz1rfe.ETXmI = null;
        dvnaz1rfe.QVd7WzeM = 0;
        JAvXTOIr7 jAvXTOIr7 = u0PklcW1.f6rOkeW;
        u0PklcW1.f6rOkeW(str + " at " + j3 + "ms (lead " + fwkegs3.ADIKda + "ms, snapshot age " + (j3 - yeGQBPlQ.whjgU) + "ms)");
    }

    public final void UgSSdblux(List list, long j, boolean Ads_z, long j2) {
        list.getClass();
        if (this.l844Z) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            J86R1 j86r1 = (J86R1) it.next();
            if (this.f6rOkeW.add(j86r1.whjgU)) {
                File file = GZJKf1Pc.f6rOkeW;
                String str = j86r1.whjgU;
                str.getClass();
                GZJKf1Pc.f6rOkeW(str, false);
            }
        }
        this.ul9uLJUM.set(new YeGQBPlQ(list, j, Ads_z, j2));
        if (this.HFMOOd6dn == null) {
            zDpElX zdpelx = new zDpElX(this);
            zdpelx.start();
            this.pCMOplmOO = zdpelx;
            Thread thread = new Thread(new Graphics_lLZOWzJQI(16, this), "keyflow-audio-mix");
            thread.setDaemon(true);
            thread.start();
            this.HFMOOd6dn = thread;
        }
    }

    public final AudioTrack f6rOkeW() {
        Object qTFpCLH;
        AudioTrack audioTrack = this.UgSSdblux;
        if (audioTrack != null) {
            return audioTrack;
        }
        try {
            qTFpCLH = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(4).setSampleRate(this.whjgU).setChannelMask(12).build()).setBufferSizeInBytes(Math.max(AudioTrack.getMinBufferSize(this.whjgU, 12, 4), this.ezDzCv6 * 48)).setTransferMode(1).build();
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
            qTFpCLH = null;
        }
        AudioTrack audioTrack2 = (AudioTrack) qTFpCLH;
        this.UgSSdblux = audioTrack2;
        return audioTrack2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x02c4, code lost:
    
        r5 = new defpackage.MediaCodec_N3R6yINNc(r3.whjgU, r22.ETXmI);
        r23.put(r3.f6rOkeW, r5);
        r12 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l844Z(HashMap hashMap, YeGQBPlQ yeGQBPlQ, long j, zDpElX zdpelx, long j2, boolean Ads_z) {
        int i;
        int i2;
        double longValue;
        boolean z2;
        long j3;
        long j4;
        ArrayList arrayList;
        List list = yeGQBPlQ.f6rOkeW;
        long j5 = yeGQBPlQ.whjgU;
        long j6 = j2 + 520;
        Set keySet = hashMap.keySet();
        keySet.getClass();
        GLRender_D8woYK d8woYK = new GLRender_D8woYK(hashMap, 2);
        list.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            J86R1 j86r1 = (J86R1) next;
            j86r1.getClass();
            ArrayList arrayList3 = arrayList2;
            long j7 = j86r1.ezDzCv6;
            if (j5 < j7) {
                j3 = j6;
                j4 = j7 - j5;
            } else {
                j3 = j6;
                long j8 = j86r1.ul9uLJUM;
                j4 = j5 >= j8 ? j5 - j8 : 0L;
            }
            Iterator it2 = it;
            if (j86r1.ADIKda > TimelineKeyframeEngine.ezDzCv6) {
                long j9 = j4;
                long j10 = j86r1.ul9uLJUM;
                if (j10 > j7 && (j5 < j10 ? j9 <= 1500 : j9 <= 500)) {
                    arrayList = arrayList3;
                    arrayList.add(next);
                    arrayList2 = arrayList;
                    j6 = j3;
                    it = it2;
                }
            }
            arrayList = arrayList3;
            arrayList2 = arrayList;
            j6 = j3;
            it = it2;
        }
        long j11 = j6;
        ArrayList arrayList4 = arrayList2;
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList4.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList4.get(i3);
            i3++;
            J86R1 j86r12 = (J86R1) obj;
            if (j5 >= j86r12.ul9uLJUM || j86r12.ezDzCv6 - j5 > j11) {
                arrayList6.add(obj);
            } else {
                arrayList5.add(obj);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        int size2 = arrayList5.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList5.get(i4);
            i4++;
            if (((Boolean) d8woYK.invoke(obj2)).booleanValue()) {
                arrayList7.add(obj2);
            } else {
                arrayList8.add(obj2);
            }
        }
        int size3 = arrayList8.size();
        int i5 = 1;
        ArrayList arrayList9 = arrayList8;
        if (size3 > 12) {
            arrayList9 = BVWVeKmIb.tDwmhV29(BVWVeKmIb.pKfbhz1(new lfRFENUDn(arrayList8), new c4uZ0(new pLeqNID(8, keySet), i5, keySet)), 12);
        }
        int size4 = 4 - arrayList9.size();
        List pKfbhz1 = BVWVeKmIb.pKfbhz1(arrayList6, Timeline_vOY1MgJ.ETXmI(new APYNkonMU(j5, 9), new APYNkonMU(j5, 10)));
        ArrayList arrayList10 = new ArrayList();
        for (Object obj3 : pKfbhz1) {
            if (!((Boolean) d8woYK.invoke((J86R1) obj3)).booleanValue()) {
                if (size4 > 0) {
                    size4--;
                } else {
                    z2 = false;
                    if (!z2) {
                        arrayList10.add(obj3);
                    }
                }
            }
            z2 = true;
            if (!z2) {
            }
        }
        List<J86R1> pKfbhz12 = BVWVeKmIb.pKfbhz1(BVWVeKmIb.UwABhz(arrayList10, BVWVeKmIb.UwABhz(arrayList9, arrayList7)), new dNQcGzg(j5, i5));
        if (pKfbhz12.isEmpty()) {
            i = 0;
        } else {
            Iterator it3 = pKfbhz12.iterator();
            i = 0;
            while (it3.hasNext()) {
                MediaCodec_N3R6yINNc n3R6yINNc = (MediaCodec_N3R6yINNc) hashMap.get(((J86R1) it3.next()).f6rOkeW);
                if (n3R6yINNc == null || n3R6yINNc.UgSSdblux == null) {
                    i++;
                    if (i < 0) {
                        oq9Xze3p.VIhQS3();
                        throw null;
                    }
                }
            }
        }
        this.QVd7WzeM = i > 4;
        HashSet hashSet = new HashSet();
        Iterator it4 = pKfbhz12.iterator();
        while (it4.hasNext()) {
            hashSet.add(((J86R1) it4.next()).f6rOkeW);
        }
        Set keySet2 = hashMap.keySet();
        keySet2.getClass();
        ArrayList arrayList11 = new ArrayList();
        for (Object obj4 : keySet2) {
            if (!hashSet.contains((String) obj4)) {
                arrayList11.add(obj4);
            }
        }
        int size5 = arrayList11.size();
        int i6 = 0;
        int i7 = 0;
        while (i6 < size5) {
            Object obj5 = arrayList11.get(i6);
            i6++;
            String str = (String) obj5;
            MediaCodec_N3R6yINNc n3R6yINNc2 = (MediaCodec_N3R6yINNc) hashMap.remove(str);
            if (n3R6yINNc2 != null) {
                zdpelx.whjgU(n3R6yINNc2);
                i7 = 1;
            }
            this.ADIKda.remove(str);
            this.AAWjF6fH.remove(str);
        }
        for (J86R1 j86r13 : pKfbhz12) {
            MediaCodec_N3R6yINNc n3R6yINNc3 = (MediaCodec_N3R6yINNc) hashMap.get(j86r13.f6rOkeW);
            if (n3R6yINNc3 != null && !EffectDef_kpF3wsvz.efpUr(n3R6yINNc3.f6rOkeW, j86r13.whjgU)) {
                zdpelx.whjgU(n3R6yINNc3);
                hashMap.remove(j86r13.f6rOkeW);
                n3R6yINNc3 = null;
            }
            if (n3R6yINNc3 != null && n3R6yINNc3.AAWjF6fH && !n3R6yINNc3.QVd7WzeM) {
                Long l = (Long) this.ADIKda.get(j86r13.f6rOkeW);
                if (l == null) {
                    Long l2 = (Long) this.AAWjF6fH.get(j86r13.f6rOkeW);
                    long longValue2 = l2 != null ? l2.longValue() : 250L;
                    this.ADIKda.put(j86r13.f6rOkeW, Long.valueOf(j + longValue2));
                    HashMap hashMap2 = this.AAWjF6fH;
                    String str2 = j86r13.f6rOkeW;
                    long j12 = longValue2 * 2;
                    if (j12 > 4000) {
                        j12 = 4000;
                    }
                    hashMap2.put(str2, Long.valueOf(j12));
                } else if (j >= l.longValue()) {
                    JAvXTOIr7 jAvXTOIr7 = u0PklcW1.f6rOkeW;
                    String str3 = j86r13.whjgU;
                    u0PklcW1.f6rOkeW("rebuilding audio reader for ".concat(FrFCZD.qKXwb9(str3, '/', str3)));
                    zdpelx.whjgU(n3R6yINNc3);
                    hashMap.remove(j86r13.f6rOkeW);
                    this.ADIKda.remove(j86r13.f6rOkeW);
                    n3R6yINNc3 = null;
                }
            }
            if (!yeGQBPlQ.ezDzCv6 || Ads_z || yeGQBPlQ.whjgU < j86r13.ezDzCv6) {
                long j13 = yeGQBPlQ.whjgU;
                long j14 = j86r13.ezDzCv6;
                if (j13 < j14) {
                    Long l3 = j86r13.pCMOplmOO;
                    longValue = l3 != null ? l3.longValue() : j86r13.l844Z;
                    i2 = i7;
                } else {
                    i2 = i7;
                    if (j13 < j86r13.ul9uLJUM) {
                        Long l4 = j86r13.pCMOplmOO;
                        longValue = l4 != null ? l4.longValue() : (j13 - j14) + j86r13.l844Z;
                    }
                }
                n3R6yINNc3.yzolvGg = longValue;
            } else {
                i2 = i7;
            }
            i7 = i2;
            i5 = 1;
        }
        if (i7 != 0) {
            Collection values = hashMap.values();
            values.getClass();
            List ChGta = BVWVeKmIb.ChGta(values);
            zdpelx.getClass();
            zdpelx.ADIKda = ChGta;
        }
        zdpelx.f6rOkeW();
    }

    public final void ul9uLJUM() {
        AudioTrack audioTrack = this.UgSSdblux;
        if (audioTrack == null) {
            return;
        }
        this.UgSSdblux = null;
        try {
            audioTrack.pause();
        } catch (Throwable unused) {
        }
        try {
            audioTrack.flush();
        } catch (Throwable unused2) {
        }
        try {
            audioTrack.release();
        } catch (Throwable unused3) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(26:(6:299|300|301|(1:303)|304|(29:306|40|41|(1:298)(5:45|46|47|(7:49|50|51|52|(1:54)|55|(11:57|(2:61|(9:69|70|(3:72|(1:74)(2:286|(1:288)(1:289))|75)(1:290)|(3:77|78|(6:80|(1:82)|83|(3:276|277|278)(2:85|(3:87|88|89)(1:274))|275|89))(1:285)|284|83|(0)(0)|275|89))|291|70|(0)(0)|(0)(0)|284|83|(0)(0)|275|89)(1:292))(1:297)|293)|90|91|(1:93)(1:268)|(3:95|(1:97)|98)(4:243|(8:246|247|248|249|250|(3:260|261|262)(5:252|253|(1:255)(1:259)|256|257)|258|244)|266|267)|99|100|(1:102)|103|104|(2:106|(1:(2:108|(1:110)(4:111|112|(1:114)(1:207)|115))(2:208|209)))(1:210)|116|(24:155|156|157|(1:159)|160|(2:163|161)|164|165|(3:167|(2:169|170)(1:172)|171)|173|174|(2:177|175)|178|179|(2:182|180)|183|184|(2:187|185)|188|(2:198|199)|200|(1:202)|203|199)(1:118)|119|(1:121)|122|123|124|(2:150|151)|126|127|128|129|(1:131)|132|(2:134|(1:136)(1:141))(2:142|(1:144)(5:145|146|138|139|140))))|90|91|(0)(0)|(0)(0)|99|100|(0)|103|104|(0)(0)|116|(0)(0)|119|(0)|122|123|124|(0)|126|127|128|129|(0)|132|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x089d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x089e, code lost:
    
        r0 = defpackage.UI_s6jImW7A.QVd7WzeM(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0861  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0873 A[Catch: Exception -> 0x029d, InterruptedException -> 0x02a2, all -> 0x052f, LOOP:2: B:120:0x0871->B:121:0x0873, LOOP_END, TryCatch #6 {all -> 0x052f, blocks: (B:91:0x0590, B:95:0x05a2, B:98:0x05ac, B:104:0x0659, B:108:0x0664, B:110:0x066a, B:112:0x066d, B:115:0x0697, B:157:0x06de, B:160:0x06e6, B:161:0x0708, B:163:0x070e, B:165:0x0739, B:167:0x0745, B:169:0x075f, B:174:0x0765, B:175:0x0776, B:177:0x077c, B:179:0x0789, B:180:0x079b, B:182:0x07a1, B:184:0x07ae, B:185:0x07c1, B:187:0x07c7, B:190:0x07d6, B:121:0x0873, B:123:0x0882, B:129:0x08a2, B:132:0x08ae, B:134:0x08b6, B:136:0x08c2, B:144:0x08d3, B:145:0x0906, B:149:0x089e, B:154:0x088e, B:200:0x07ea, B:203:0x0814, B:206:0x06da, B:207:0x0688, B:243:0x05bc, B:244:0x05e7, B:88:0x04c1, B:391:0x0945, B:382:0x094f, B:395:0x0941), top: B:90:0x0590 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x08b6 A[Catch: Exception -> 0x029d, InterruptedException -> 0x02a2, all -> 0x052f, TryCatch #6 {all -> 0x052f, blocks: (B:91:0x0590, B:95:0x05a2, B:98:0x05ac, B:104:0x0659, B:108:0x0664, B:110:0x066a, B:112:0x066d, B:115:0x0697, B:157:0x06de, B:160:0x06e6, B:161:0x0708, B:163:0x070e, B:165:0x0739, B:167:0x0745, B:169:0x075f, B:174:0x0765, B:175:0x0776, B:177:0x077c, B:179:0x0789, B:180:0x079b, B:182:0x07a1, B:184:0x07ae, B:185:0x07c1, B:187:0x07c7, B:190:0x07d6, B:121:0x0873, B:123:0x0882, B:129:0x08a2, B:132:0x08ae, B:134:0x08b6, B:136:0x08c2, B:144:0x08d3, B:145:0x0906, B:149:0x089e, B:154:0x088e, B:200:0x07ea, B:203:0x0814, B:206:0x06da, B:207:0x0688, B:243:0x05bc, B:244:0x05e7, B:88:0x04c1, B:391:0x0945, B:382:0x094f, B:395:0x0941), top: B:90:0x0590 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0889 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x06d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x09d7 A[LOOP:8: B:217:0x09d1->B:219:0x09d7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x09f9 A[LOOP:9: B:227:0x09f3->B:229:0x09f9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x09b0 A[LOOP:10: B:236:0x09aa->B:238:0x09b0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x05bc A[Catch: Exception -> 0x029d, InterruptedException -> 0x02a2, all -> 0x052f, TryCatch #6 {all -> 0x052f, blocks: (B:91:0x0590, B:95:0x05a2, B:98:0x05ac, B:104:0x0659, B:108:0x0664, B:110:0x066a, B:112:0x066d, B:115:0x0697, B:157:0x06de, B:160:0x06e6, B:161:0x0708, B:163:0x070e, B:165:0x0739, B:167:0x0745, B:169:0x075f, B:174:0x0765, B:175:0x0776, B:177:0x077c, B:179:0x0789, B:180:0x079b, B:182:0x07a1, B:184:0x07ae, B:185:0x07c1, B:187:0x07c7, B:190:0x07d6, B:121:0x0873, B:123:0x0882, B:129:0x08a2, B:132:0x08ae, B:134:0x08b6, B:136:0x08c2, B:144:0x08d3, B:145:0x0906, B:149:0x089e, B:154:0x088e, B:200:0x07ea, B:203:0x0814, B:206:0x06da, B:207:0x0688, B:243:0x05bc, B:244:0x05e7, B:88:0x04c1, B:391:0x0945, B:382:0x094f, B:395:0x0941), top: B:90:0x0590 }] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x094d  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x092d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:397:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x03b2 A[Catch: all -> 0x0314, Exception -> 0x0316, InterruptedException -> 0x0318, TryCatch #30 {InterruptedException -> 0x0318, Exception -> 0x0316, all -> 0x0314, blocks: (B:36:0x02dd, B:301:0x02fb, B:304:0x0303, B:306:0x030b, B:40:0x031c, B:46:0x0332, B:52:0x034a, B:55:0x0354, B:57:0x035c, B:61:0x037c, B:69:0x0399, B:70:0x03aa, B:72:0x03b2, B:77:0x03cf, B:296:0x0346, B:309:0x02f7), top: B:35:0x02dd }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03cf A[Catch: all -> 0x0314, Exception -> 0x0316, InterruptedException -> 0x0318, TRY_LEAVE, TryCatch #30 {InterruptedException -> 0x0318, Exception -> 0x0316, all -> 0x0314, blocks: (B:36:0x02dd, B:301:0x02fb, B:304:0x0303, B:306:0x030b, B:40:0x031c, B:46:0x0332, B:52:0x034a, B:55:0x0354, B:57:0x035c, B:61:0x037c, B:69:0x0399, B:70:0x03aa, B:72:0x03b2, B:77:0x03cf, B:296:0x0346, B:309:0x02f7), top: B:35:0x02dd }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x05a2 A[Catch: Exception -> 0x029d, InterruptedException -> 0x02a2, all -> 0x052f, TryCatch #6 {all -> 0x052f, blocks: (B:91:0x0590, B:95:0x05a2, B:98:0x05ac, B:104:0x0659, B:108:0x0664, B:110:0x066a, B:112:0x066d, B:115:0x0697, B:157:0x06de, B:160:0x06e6, B:161:0x0708, B:163:0x070e, B:165:0x0739, B:167:0x0745, B:169:0x075f, B:174:0x0765, B:175:0x0776, B:177:0x077c, B:179:0x0789, B:180:0x079b, B:182:0x07a1, B:184:0x07ae, B:185:0x07c1, B:187:0x07c7, B:190:0x07d6, B:121:0x0873, B:123:0x0882, B:129:0x08a2, B:132:0x08ae, B:134:0x08b6, B:136:0x08c2, B:144:0x08d3, B:145:0x0906, B:149:0x089e, B:154:0x088e, B:200:0x07ea, B:203:0x0814, B:206:0x06da, B:207:0x0688, B:243:0x05bc, B:244:0x05e7, B:88:0x04c1, B:391:0x0945, B:382:0x094f, B:395:0x0941), top: B:90:0x0590 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void whjgU() {
        BRbRmh4 bRbRmh4;
        HashMap hashMap;
        DataModel_EyVXRY eyVXRY;
        boolean Ads_z;
        DataModel_fWKegs fwkegs;
        boolean z2;
        HashMap hashMap2;
        long j;
        zDpElX zdpelx;
        long j2;
        Object obj;
        AudioTimestamp audioTimestamp;
        DataModel_fWKegs fwkegs2;
        DataModel_fWKegs fwkegs3;
        DataModel_fWKegs fwkegs4;
        DataModel_fWKegs fwkegs5;
        boolean z3;
        int i;
        float[] fArr;
        DataModel_fWKegs fwkegs6;
        DataModel_fWKegs fwkegs7;
        HashMap hashMap3;
        DataModel_fWKegs fwkegs8;
        HashMap hashMap4;
        DataModel_fWKegs fwkegs9;
        DataModel_fWKegs fwkegs10;
        DataModel_fWKegs fwkegs11;
        Graphics_dVNAZ1rfE dvnaz1rfe;
        DataModel_fWKegs fwkegs12;
        DataModel_EyVXRY eyVXRY2;
        int i2;
        float[] fArr2;
        AudioTrack audioTrack;
        DataModel_fWKegs fwkegs13;
        DataModel_fWKegs fwkegs14;
        DataModel_fWKegs fwkegs15;
        DataModel_fWKegs fwkegs16;
        DataModel_fWKegs fwkegs17;
        DataModel_fWKegs fwkegs18;
        DataModel_fWKegs fwkegs19;
        DataModel_fWKegs fwkegs20;
        DataModel_fWKegs fwkegs21;
        BRbRmh4 bRbRmh42;
        int i3;
        YeGQBPlQ yeGQBPlQ;
        String str;
        DataModel_EyVXRY eyVXRY3;
        DataModel_fWKegs fwkegs22;
        DataModel_fWKegs fwkegs23;
        DataModel_fWKegs fwkegs24;
        DataModel_fWKegs fwkegs25;
        DataModel_fWKegs fwkegs26;
        DataModel_fWKegs fwkegs27;
        DataModel_fWKegs fwkegs28;
        DataModel_fWKegs fwkegs29;
        DataModel_fWKegs fwkegs30;
        DataModel_fWKegs fwkegs31;
        DataModel_fWKegs fwkegs32;
        Object QVd7WzeM;
        long j3;
        DataModel_fWKegs fwkegs33;
        DataModel_fWKegs fwkegs34;
        DataModel_fWKegs fwkegs35;
        DataModel_fWKegs fwkegs36;
        AudioTrack audioTrack2;
        DataModel_fWKegs fwkegs37;
        DataModel_EyVXRY eyVXRY4;
        DataModel_fWKegs fwkegs38;
        DataModel_fWKegs fwkegs39;
        HashMap hashMap5;
        String str2;
        boolean Ads_z4;
        DataModel_EyVXRY eyVXRY5;
        DataModel_fWKegs fwkegs40;
        float f;
        boolean z5;
        HashMap hashMap6;
        HashMap hashMap7;
        DataModel_fWKegs fwkegs41;
        DataModel_fWKegs fwkegs42;
        int i4;
        Object QVd7WzeM2;
        long j4;
        DataModel_fWKegs fwkegs43;
        int i5;
        int i6;
        Object QVd7WzeM3;
        int intValue;
        Object QVd7WzeM4;
        Long l;
        Long whjgU;
        long j5;
        long j6;
        long j7;
        DataModel_fWKegs fwkegs44;
        DataModel_fWKegs fwkegs45;
        long j8;
        BRbRmh4 bRbRmh43 = this;
        Process.setThreadPriority(-16);
        zDpElX zdpelx2 = bRbRmh43.pCMOplmOO;
        if (zdpelx2 == null) {
            return;
        }
        HashMap hashMap8 = new HashMap();
        HashMap hashMap9 = new HashMap();
        int i7 = bRbRmh43.ezDzCv6 * 2;
        float[] fArr3 = new float[i7];
        AudioTimestamp audioTimestamp2 = new AudioTimestamp();
        Graphics_dVNAZ1rfE dvnaz1rfe2 = new Graphics_dVNAZ1rfE(1);
        DataModel_fWKegs fwkegs46 = new DataModel_fWKegs();
        DataModel_fWKegs fwkegs47 = new DataModel_fWKegs();
        DataModel_fWKegs fwkegs48 = new DataModel_fWKegs();
        DataModel_fWKegs fwkegs49 = new DataModel_fWKegs();
        DataModel_fWKegs fwkegs50 = new DataModel_fWKegs();
        DataModel_fWKegs fwkegs51 = new DataModel_fWKegs();
        DataModel_fWKegs fwkegs52 = new DataModel_fWKegs();
        DataModel_fWKegs fwkegs53 = new DataModel_fWKegs();
        boolean z6 = false;
        DataModel_fWKegs fwkegs54 = new DataModel_fWKegs();
        int Ads_i8 = i7;
        DataModel_fWKegs fwkegs55 = new DataModel_fWKegs();
        long j9 = -1;
        fwkegs55.ADIKda = -1L;
        float[] fArr4 = fArr3;
        DataModel_fWKegs fwkegs56 = new DataModel_fWKegs();
        fwkegs56.ADIKda = -1L;
        DataModel_fWKegs fwkegs57 = fwkegs54;
        DataModel_fWKegs fwkegs58 = fwkegs55;
        boolean z7 = false;
        int UI_i9 = 0;
        int i10 = 0;
        int i11 = 0;
        YeGQBPlQ yeGQBPlQ2 = null;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        while (!bRbRmh43.l844Z) {
            try {
                try {
                    try {
                        DataModel_EyVXRY eyVXRY6 = new DataModel_EyVXRY();
                        eyVXRY6.ADIKda = bRbRmh43.ul9uLJUM.get();
                        long uptimeMillis = SystemClock.uptimeMillis();
                        Object obj2 = eyVXRY6.ADIKda;
                        try {
                            if (!((YeGQBPlQ) obj2).ezDzCv6 && obj2 == yeGQBPlQ2 && uptimeMillis - j10 < 150) {
                                hashMap2 = hashMap8;
                                zdpelx = zdpelx2;
                                eyVXRY = eyVXRY6;
                                j2 = j10;
                                j = uptimeMillis;
                                z2 = true;
                                fwkegs = fwkegs51;
                                YeGQBPlQ yeGQBPlQ3 = yeGQBPlQ2;
                                if (bRbRmh43.UgSSdblux == null) {
                                    try {
                                        if (!((YeGQBPlQ) eyVXRY.ADIKda).f6rOkeW.isEmpty()) {
                                            bRbRmh43.f6rOkeW();
                                        }
                                    } catch (InterruptedException unused) {
                                        bRbRmh4 = bRbRmh43;
                                        zdpelx2 = zdpelx;
                                        hashMap = hashMap2;
                                        try {
                                            Thread.currentThread().interrupt();
                                            Collection<MediaCodec_N3R6yINNc> values = hashMap.values();
                                            values.getClass();
                                            while (r0.hasNext()) {
                                            }
                                            hashMap.clear();
                                            bRbRmh4.ADIKda.clear();
                                            bRbRmh4.AAWjF6fH.clear();
                                            zdpelx2.ezDzCv6();
                                            bRbRmh4.ul9uLJUM();
                                        } catch (Throwable th) {
                                            th = th;
                                            Collection<MediaCodec_N3R6yINNc> values2 = hashMap.values();
                                            values2.getClass();
                                            for (MediaCodec_N3R6yINNc n3R6yINNc : values2) {
                                                n3R6yINNc.getClass();
                                                zdpelx2.whjgU(n3R6yINNc);
                                            }
                                            hashMap.clear();
                                            bRbRmh4.ADIKda.clear();
                                            bRbRmh4.AAWjF6fH.clear();
                                            zdpelx2.ezDzCv6();
                                            bRbRmh4.ul9uLJUM();
                                            throw th;
                                        }
                                    } catch (Exception unused2) {
                                        bRbRmh4 = bRbRmh43;
                                        zdpelx2 = zdpelx;
                                        hashMap = hashMap2;
                                        Collection<MediaCodec_N3R6yINNc> values3 = hashMap.values();
                                        values3.getClass();
                                        while (r0.hasNext()) {
                                        }
                                        hashMap.clear();
                                        bRbRmh4.ADIKda.clear();
                                        bRbRmh4.AAWjF6fH.clear();
                                        zdpelx2.ezDzCv6();
                                        bRbRmh4.ul9uLJUM();
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bRbRmh4 = bRbRmh43;
                                        zdpelx2 = zdpelx;
                                        hashMap = hashMap2;
                                        Collection<MediaCodec_N3R6yINNc> values22 = hashMap.values();
                                        values22.getClass();
                                        while (r1.hasNext()) {
                                        }
                                        hashMap.clear();
                                        bRbRmh4.ADIKda.clear();
                                        bRbRmh4.AAWjF6fH.clear();
                                        zdpelx2.ezDzCv6();
                                        bRbRmh4.ul9uLJUM();
                                        throw th;
                                    }
                                }
                                obj = eyVXRY.ADIKda;
                                if (((YeGQBPlQ) obj).ezDzCv6 || ((YeGQBPlQ) obj).f6rOkeW.isEmpty()) {
                                    bRbRmh4 = bRbRmh43;
                                    audioTimestamp = audioTimestamp2;
                                    fwkegs2 = fwkegs46;
                                    fwkegs3 = fwkegs47;
                                    fwkegs4 = fwkegs52;
                                    fwkegs5 = fwkegs53;
                                    z3 = z6;
                                    i = Ads_i8;
                                    fArr = fArr4;
                                    fwkegs6 = fwkegs58;
                                    fwkegs7 = fwkegs;
                                    hashMap3 = hashMap2;
                                    fwkegs8 = fwkegs56;
                                    hashMap4 = hashMap9;
                                    fwkegs9 = fwkegs49;
                                    fwkegs10 = fwkegs50;
                                    fwkegs11 = fwkegs57;
                                    dvnaz1rfe = dvnaz1rfe2;
                                    fwkegs12 = fwkegs48;
                                    if (!z7) {
                                        try {
                                            AudioTrack audioTrack3 = bRbRmh4.UgSSdblux;
                                            if (audioTrack3 != null) {
                                                audioTrack3.pause();
                                            }
                                            AudioTrack audioTrack4 = bRbRmh4.UgSSdblux;
                                            if (audioTrack4 != null) {
                                                audioTrack4.flush();
                                            }
                                        } catch (Throwable th3) {
                                            UI_s6jImW7A.QVd7WzeM(th3);
                                        }
                                        fwkegs3.ADIKda = 0L;
                                        hashMap4.clear();
                                        z7 = z3;
                                    }
                                    Thread.sleep(25L);
                                } else {
                                    AudioTrack f6rOkeW = bRbRmh43.f6rOkeW();
                                    if (f6rOkeW == null) {
                                        Thread.sleep(25L);
                                        fwkegs51 = fwkegs;
                                        zdpelx2 = zdpelx;
                                        hashMap8 = hashMap2;
                                        yeGQBPlQ2 = yeGQBPlQ3;
                                        j10 = j2;
                                        j9 = -1;
                                    } else {
                                        if (z7) {
                                            eyVXRY2 = eyVXRY;
                                            audioTimestamp = audioTimestamp2;
                                            fwkegs20 = fwkegs46;
                                            fwkegs18 = fwkegs47;
                                            fwkegs15 = fwkegs49;
                                            fwkegs13 = fwkegs50;
                                            fwkegs14 = fwkegs53;
                                            i2 = Ads_i8;
                                            fArr2 = fArr4;
                                            fwkegs19 = fwkegs;
                                            audioTrack = f6rOkeW;
                                            fwkegs17 = fwkegs56;
                                            fwkegs21 = fwkegs48;
                                            fwkegs16 = fwkegs52;
                                        } else {
                                            try {
                                                f6rOkeW.flush();
                                                f6rOkeW.play();
                                            } catch (Throwable th4) {
                                                try {
                                                    UI_s6jImW7A.QVd7WzeM(th4);
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    bRbRmh4 = this;
                                                    zdpelx2 = zdpelx;
                                                    hashMap = hashMap2;
                                                    Collection<MediaCodec_N3R6yINNc> values222 = hashMap.values();
                                                    values222.getClass();
                                                    while (r1.hasNext()) {
                                                    }
                                                    hashMap.clear();
                                                    bRbRmh4.ADIKda.clear();
                                                    bRbRmh4.AAWjF6fH.clear();
                                                    zdpelx2.ezDzCv6();
                                                    bRbRmh4.ul9uLJUM();
                                                    throw th;
                                                }
                                            }
                                            Object obj3 = bRbRmh43.ul9uLJUM.get();
                                            eyVXRY.ADIKda = obj3;
                                            obj3.getClass();
                                            DataModel_fWKegs fwkegs59 = fwkegs46;
                                            BRbRmh4 bRbRmh44 = bRbRmh43;
                                            eyVXRY2 = eyVXRY;
                                            audioTimestamp = audioTimestamp2;
                                            DataModel_fWKegs fwkegs60 = fwkegs47;
                                            DataModel_fWKegs fwkegs61 = fwkegs48;
                                            DataModel_fWKegs fwkegs62 = fwkegs49;
                                            DataModel_fWKegs fwkegs63 = fwkegs52;
                                            DataModel_fWKegs fwkegs64 = fwkegs53;
                                            i2 = Ads_i8;
                                            fArr2 = fArr4;
                                            DataModel_fWKegs fwkegs65 = fwkegs57;
                                            DataModel_fWKegs fwkegs66 = fwkegs58;
                                            DataModel_fWKegs fwkegs67 = fwkegs;
                                            audioTrack = f6rOkeW;
                                            DataModel_fWKegs fwkegs68 = fwkegs50;
                                            ezDzCv6(fwkegs60, fwkegs68, fwkegs67, fwkegs64, fwkegs59, bRbRmh44, fwkegs61, fwkegs62, fwkegs63, fwkegs65, fwkegs66, fwkegs56, hashMap9, dvnaz1rfe2, (YeGQBPlQ) obj3, "play");
                                            fwkegs13 = fwkegs68;
                                            fwkegs14 = fwkegs64;
                                            fwkegs15 = fwkegs62;
                                            fwkegs16 = fwkegs63;
                                            fwkegs57 = fwkegs65;
                                            fwkegs58 = fwkegs66;
                                            fwkegs17 = fwkegs56;
                                            fwkegs18 = fwkegs60;
                                            fwkegs19 = fwkegs67;
                                            fwkegs20 = fwkegs59;
                                            fwkegs21 = fwkegs61;
                                            z7 = z2;
                                            UI_i9 = 0;
                                        }
                                        DataModel_EyVXRY eyVXRY7 = eyVXRY2;
                                        try {
                                            long f6rOkeW2 = (((YeGQBPlQ) eyVXRY7.ADIKda).f6rOkeW() - fwkegs15.ADIKda) / 1000000;
                                            if (Math.abs(((YeGQBPlQ) eyVXRY7.ADIKda).whjgU - (fwkegs21.ADIKda + f6rOkeW2)) > 120) {
                                                try {
                                                    try {
                                                        Object obj4 = eyVXRY7.ADIKda;
                                                        obj4.getClass();
                                                        YeGQBPlQ yeGQBPlQ4 = (YeGQBPlQ) obj4;
                                                        long j13 = fwkegs19.ADIKda;
                                                        DataModel_fWKegs fwkegs69 = fwkegs19;
                                                        DataModel_fWKegs fwkegs70 = fwkegs20;
                                                        zdpelx2 = zdpelx;
                                                        BRbRmh4 bRbRmh45 = this;
                                                        hashMap8 = hashMap2;
                                                        try {
                                                            bRbRmh45.l844Z(hashMap8, yeGQBPlQ4, j, zdpelx2, j13, true);
                                                            try {
                                                                audioTrack.pause();
                                                                audioTrack.flush();
                                                                audioTrack.play();
                                                            } catch (Throwable th6) {
                                                                try {
                                                                    UI_s6jImW7A.QVd7WzeM(th6);
                                                                } catch (InterruptedException unused3) {
                                                                    bRbRmh4 = this;
                                                                    hashMap = hashMap8;
                                                                    Thread.currentThread().interrupt();
                                                                    Collection<MediaCodec_N3R6yINNc> values4 = hashMap.values();
                                                                    values4.getClass();
                                                                    while (r0.hasNext()) {
                                                                    }
                                                                    hashMap.clear();
                                                                    bRbRmh4.ADIKda.clear();
                                                                    bRbRmh4.AAWjF6fH.clear();
                                                                    zdpelx2.ezDzCv6();
                                                                    bRbRmh4.ul9uLJUM();
                                                                } catch (Exception unused4) {
                                                                    bRbRmh4 = this;
                                                                    hashMap = hashMap8;
                                                                    Collection<MediaCodec_N3R6yINNc> values32 = hashMap.values();
                                                                    values32.getClass();
                                                                    while (r0.hasNext()) {
                                                                    }
                                                                    hashMap.clear();
                                                                    bRbRmh4.ADIKda.clear();
                                                                    bRbRmh4.AAWjF6fH.clear();
                                                                    zdpelx2.ezDzCv6();
                                                                    bRbRmh4.ul9uLJUM();
                                                                } catch (Throwable th7) {
                                                                    th = th7;
                                                                    bRbRmh45 = this;
                                                                    hashMap = hashMap8;
                                                                    bRbRmh4 = bRbRmh45;
                                                                    Collection<MediaCodec_N3R6yINNc> values2222 = hashMap.values();
                                                                    values2222.getClass();
                                                                    while (r1.hasNext()) {
                                                                    }
                                                                    hashMap.clear();
                                                                    bRbRmh4.ADIKda.clear();
                                                                    bRbRmh4.AAWjF6fH.clear();
                                                                    zdpelx2.ezDzCv6();
                                                                    bRbRmh4.ul9uLJUM();
                                                                    throw th;
                                                                }
                                                            }
                                                            i3 = UI_i9 + 1;
                                                            Object obj5 = eyVXRY7.ADIKda;
                                                            obj5.getClass();
                                                            yeGQBPlQ = (YeGQBPlQ) obj5;
                                                            str = "resync #" + i3 + " (playhead jumped from " + (fwkegs21.ADIKda + f6rOkeW2) + "ms)";
                                                            hashMap = hashMap8;
                                                            zdpelx = zdpelx2;
                                                            eyVXRY3 = eyVXRY7;
                                                            fwkegs22 = fwkegs21;
                                                            fwkegs23 = fwkegs15;
                                                            fwkegs24 = fwkegs13;
                                                            fwkegs25 = fwkegs16;
                                                            fwkegs5 = fwkegs14;
                                                            fwkegs26 = fwkegs17;
                                                            fwkegs27 = fwkegs70;
                                                            fwkegs28 = fwkegs57;
                                                            fwkegs29 = fwkegs18;
                                                            fwkegs30 = fwkegs58;
                                                            fwkegs31 = fwkegs69;
                                                        } catch (Throwable th8) {
                                                            th = th8;
                                                        }
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        bRbRmh42 = this;
                                                        hashMap = hashMap2;
                                                    }
                                                } catch (InterruptedException unused5) {
                                                    bRbRmh4 = this;
                                                    zdpelx2 = zdpelx;
                                                    hashMap = hashMap2;
                                                    Thread.currentThread().interrupt();
                                                    Collection<MediaCodec_N3R6yINNc> values42 = hashMap.values();
                                                    values42.getClass();
                                                    for (MediaCodec_N3R6yINNc n3R6yINNc2 : values42) {
                                                        n3R6yINNc2.getClass();
                                                        zdpelx2.whjgU(n3R6yINNc2);
                                                    }
                                                    hashMap.clear();
                                                    bRbRmh4.ADIKda.clear();
                                                    bRbRmh4.AAWjF6fH.clear();
                                                    zdpelx2.ezDzCv6();
                                                    bRbRmh4.ul9uLJUM();
                                                } catch (Exception unused6) {
                                                    bRbRmh4 = this;
                                                    zdpelx2 = zdpelx;
                                                    hashMap = hashMap2;
                                                    Collection<MediaCodec_N3R6yINNc> values322 = hashMap.values();
                                                    values322.getClass();
                                                    for (MediaCodec_N3R6yINNc n3R6yINNc3 : values322) {
                                                        n3R6yINNc3.getClass();
                                                        zdpelx2.whjgU(n3R6yINNc3);
                                                    }
                                                    hashMap.clear();
                                                    bRbRmh4.ADIKda.clear();
                                                    bRbRmh4.AAWjF6fH.clear();
                                                    zdpelx2.ezDzCv6();
                                                    bRbRmh4.ul9uLJUM();
                                                }
                                                try {
                                                    ezDzCv6(fwkegs29, fwkegs24, fwkegs31, fwkegs5, fwkegs27, this, fwkegs22, fwkegs23, fwkegs25, fwkegs28, fwkegs30, fwkegs26, hashMap9, dvnaz1rfe2, yeGQBPlQ, str);
                                                    fwkegs18 = fwkegs29;
                                                    bRbRmh42 = this;
                                                    UI_i9 = i3;
                                                    fwkegs58 = fwkegs30;
                                                } catch (InterruptedException unused7) {
                                                    bRbRmh4 = this;
                                                    zdpelx2 = zdpelx;
                                                    Thread.currentThread().interrupt();
                                                    Collection<MediaCodec_N3R6yINNc> values422 = hashMap.values();
                                                    values422.getClass();
                                                    while (r0.hasNext()) {
                                                    }
                                                    hashMap.clear();
                                                    bRbRmh4.ADIKda.clear();
                                                    bRbRmh4.AAWjF6fH.clear();
                                                    zdpelx2.ezDzCv6();
                                                    bRbRmh4.ul9uLJUM();
                                                } catch (Exception unused8) {
                                                    bRbRmh4 = this;
                                                    zdpelx2 = zdpelx;
                                                    Collection<MediaCodec_N3R6yINNc> values3222 = hashMap.values();
                                                    values3222.getClass();
                                                    while (r0.hasNext()) {
                                                    }
                                                    hashMap.clear();
                                                    bRbRmh4.ADIKda.clear();
                                                    bRbRmh4.AAWjF6fH.clear();
                                                    zdpelx2.ezDzCv6();
                                                    bRbRmh4.ul9uLJUM();
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    bRbRmh42 = this;
                                                    bRbRmh4 = bRbRmh42;
                                                    zdpelx2 = zdpelx;
                                                    Collection<MediaCodec_N3R6yINNc> values22222 = hashMap.values();
                                                    values22222.getClass();
                                                    while (r1.hasNext()) {
                                                    }
                                                    hashMap.clear();
                                                    bRbRmh4.ADIKda.clear();
                                                    bRbRmh4.AAWjF6fH.clear();
                                                    zdpelx2.ezDzCv6();
                                                    bRbRmh4.ul9uLJUM();
                                                    throw th;
                                                }
                                            } else {
                                                fwkegs31 = fwkegs19;
                                                eyVXRY3 = eyVXRY7;
                                                fwkegs27 = fwkegs20;
                                                fwkegs22 = fwkegs21;
                                                fwkegs23 = fwkegs15;
                                                fwkegs24 = fwkegs13;
                                                fwkegs25 = fwkegs16;
                                                fwkegs5 = fwkegs14;
                                                fwkegs26 = fwkegs17;
                                                fwkegs28 = fwkegs57;
                                                hashMap = hashMap2;
                                                bRbRmh42 = this;
                                            }
                                            fwkegs32 = fwkegs22;
                                        } catch (InterruptedException unused9) {
                                            bRbRmh4 = this;
                                            hashMap = hashMap2;
                                            zdpelx2 = zdpelx;
                                            Thread.currentThread().interrupt();
                                            Collection<MediaCodec_N3R6yINNc> values4222 = hashMap.values();
                                            values4222.getClass();
                                            while (r0.hasNext()) {
                                            }
                                            hashMap.clear();
                                            bRbRmh4.ADIKda.clear();
                                            bRbRmh4.AAWjF6fH.clear();
                                            zdpelx2.ezDzCv6();
                                            bRbRmh4.ul9uLJUM();
                                        } catch (Exception unused10) {
                                            bRbRmh4 = this;
                                            hashMap = hashMap2;
                                            zdpelx2 = zdpelx;
                                            Collection<MediaCodec_N3R6yINNc> values32222 = hashMap.values();
                                            values32222.getClass();
                                            while (r0.hasNext()) {
                                            }
                                            hashMap.clear();
                                            bRbRmh4.ADIKda.clear();
                                            bRbRmh4.AAWjF6fH.clear();
                                            zdpelx2.ezDzCv6();
                                            bRbRmh4.ul9uLJUM();
                                        } catch (Throwable th11) {
                                            th = th11;
                                            bRbRmh4 = this;
                                            hashMap = hashMap2;
                                            zdpelx2 = zdpelx;
                                            Collection<MediaCodec_N3R6yINNc> values222222 = hashMap.values();
                                            values222222.getClass();
                                            while (r1.hasNext()) {
                                            }
                                            hashMap.clear();
                                            bRbRmh4.ADIKda.clear();
                                            bRbRmh4.AAWjF6fH.clear();
                                            zdpelx2.ezDzCv6();
                                            bRbRmh4.ul9uLJUM();
                                            throw th;
                                        }
                                        try {
                                            long uptimeMillis2 = SystemClock.uptimeMillis();
                                            try {
                                                try {
                                                    if (fwkegs26.ADIKda < 0) {
                                                        try {
                                                            QVd7WzeM = Integer.valueOf(audioTrack.getPlaybackHeadPosition());
                                                        } catch (Throwable th12) {
                                                            QVd7WzeM = UI_s6jImW7A.QVd7WzeM(th12);
                                                        }
                                                        if (DataModel_YFwOZ.whjgU(QVd7WzeM)) {
                                                            QVd7WzeM = 0;
                                                        }
                                                        if (((Number) QVd7WzeM).intValue() > 0) {
                                                            j3 = 0;
                                                            fwkegs26.ADIKda = uptimeMillis2 - fwkegs28.ADIKda;
                                                            if (uptimeMillis2 - fwkegs25.ADIKda >= 1000 || uptimeMillis2 - j11 < 250) {
                                                                fwkegs33 = fwkegs27;
                                                                fwkegs9 = fwkegs23;
                                                                fwkegs34 = fwkegs28;
                                                                fwkegs35 = fwkegs18;
                                                                fwkegs36 = fwkegs26;
                                                                dvnaz1rfe = dvnaz1rfe2;
                                                                fwkegs12 = fwkegs32;
                                                                audioTrack2 = audioTrack;
                                                                fwkegs37 = fwkegs58;
                                                                eyVXRY4 = eyVXRY3;
                                                                fwkegs10 = fwkegs24;
                                                                fwkegs38 = fwkegs31;
                                                                fwkegs39 = fwkegs25;
                                                                hashMap5 = hashMap9;
                                                                bRbRmh4 = bRbRmh42;
                                                                str2 = "ms";
                                                            } else {
                                                                if (fwkegs18.ADIKda > j3) {
                                                                    AudioTrack audioTrack5 = audioTrack;
                                                                    AudioTimestamp audioTimestamp3 = audioTimestamp;
                                                                    try {
                                                                        QVd7WzeM4 = Boolean.valueOf(audioTrack5.getTimestamp(audioTimestamp3));
                                                                    } catch (Throwable th13) {
                                                                        QVd7WzeM4 = UI_s6jImW7A.QVd7WzeM(th13);
                                                                    }
                                                                    Boolean bool = Boolean.FALSE;
                                                                    if (DataModel_YFwOZ.whjgU(QVd7WzeM4)) {
                                                                        QVd7WzeM4 = bool;
                                                                    }
                                                                    if (((Boolean) QVd7WzeM4).booleanValue()) {
                                                                        long nanoTime = System.nanoTime();
                                                                        DataModel_fWKegs fwkegs71 = fwkegs26;
                                                                        hashMap5 = hashMap9;
                                                                        long j14 = audioTimestamp3.nanoTime;
                                                                        long j15 = (nanoTime - j14) / 1000000;
                                                                        long j16 = (j14 - fwkegs23.ADIKda) / 1000000;
                                                                        if (j3 <= j15 && j15 < 501) {
                                                                            long j17 = audioTimestamp3.framePosition;
                                                                            long j18 = fwkegs18.ADIKda;
                                                                            long j19 = fwkegs24.ADIKda;
                                                                            int i12 = bRbRmh42.whjgU;
                                                                            if (j17 > j3 && j17 <= j18 && j16 >= j3 && i12 > 0) {
                                                                                l = Long.valueOf((j16 - ((j17 * 1000) / i12)) - j19);
                                                                                whjgU = dvnaz1rfe2.whjgU(audioTimestamp3.framePosition, l);
                                                                                if (whjgU == null) {
                                                                                    long longValue = whjgU.longValue();
                                                                                    if (longValue <= 50) {
                                                                                        j8 = j3;
                                                                                    } else {
                                                                                        j8 = 600;
                                                                                        if (longValue <= 600) {
                                                                                            j8 = longValue;
                                                                                        }
                                                                                    }
                                                                                    j5 = j8;
                                                                                } else {
                                                                                    j5 = j3;
                                                                                }
                                                                                if (whjgU == null) {
                                                                                    audioTimestamp = audioTimestamp3;
                                                                                    audioTrack2 = audioTrack5;
                                                                                    long longValue2 = whjgU.longValue();
                                                                                    if (longValue2 < -70) {
                                                                                        j6 = -longValue2;
                                                                                        if (j6 > 250) {
                                                                                            j6 = 250;
                                                                                        }
                                                                                        fwkegs9 = fwkegs23;
                                                                                        fwkegs12 = fwkegs32;
                                                                                        fwkegs35 = fwkegs18;
                                                                                        if (j5 > j3) {
                                                                                            try {
                                                                                                fwkegs27.ADIKda += (bRbRmh42.whjgU * j5) / 1000;
                                                                                                long j20 = fwkegs24.ADIKda + j5;
                                                                                                fwkegs24.ADIKda = j20;
                                                                                                fwkegs31.ADIKda = EffectDef_p54LN8d.BeCsUfuE(j20, 0L, 600L);
                                                                                                fwkegs25.ADIKda = uptimeMillis2;
                                                                                                fwkegs33 = fwkegs27;
                                                                                                j7 = uptimeMillis2;
                                                                                                dvnaz1rfe2.AAWjF6fH = -1L;
                                                                                                dvnaz1rfe2.ETXmI = null;
                                                                                                dvnaz1rfe2.QVd7WzeM = 0;
                                                                                                hashMap5.clear();
                                                                                                JAvXTOIr7 jAvXTOIr7 = u0PklcW1.f6rOkeW;
                                                                                                DataModel_EyVXRY eyVXRY8 = eyVXRY3;
                                                                                                long DataModel_j21 = ((YeGQBPlQ) eyVXRY8.ADIKda).whjgU;
                                                                                                fwkegs44 = fwkegs25;
                                                                                                fwkegs34 = fwkegs28;
                                                                                                long j22 = fwkegs31.ADIKda;
                                                                                                fwkegs45 = fwkegs31;
                                                                                                eyVXRY4 = eyVXRY8;
                                                                                                DataModel_fWKegs fwkegs72 = fwkegs58;
                                                                                                fwkegs10 = fwkegs24;
                                                                                                long j23 = fwkegs72.ADIKda;
                                                                                                fwkegs37 = fwkegs72;
                                                                                                fwkegs36 = fwkegs71;
                                                                                                u0PklcW1.f6rOkeW("lag " + whjgU + "ms at " + DataModel_j21 + "ms -> skipped " + j5 + "ms, lead now " + j22 + "ms (first sound " + j23 + "ms, head moved " + fwkegs36.ADIKda + "ms after play)");
                                                                                                bRbRmh4 = this;
                                                                                            } catch (InterruptedException unused11) {
                                                                                                bRbRmh4 = this;
                                                                                                zdpelx2 = zdpelx;
                                                                                                Thread.currentThread().interrupt();
                                                                                                Collection<MediaCodec_N3R6yINNc> values42222 = hashMap.values();
                                                                                                values42222.getClass();
                                                                                                while (r0.hasNext()) {
                                                                                                }
                                                                                                hashMap.clear();
                                                                                                bRbRmh4.ADIKda.clear();
                                                                                                bRbRmh4.AAWjF6fH.clear();
                                                                                                zdpelx2.ezDzCv6();
                                                                                                bRbRmh4.ul9uLJUM();
                                                                                            } catch (Exception unused12) {
                                                                                                bRbRmh4 = this;
                                                                                                zdpelx2 = zdpelx;
                                                                                                Collection<MediaCodec_N3R6yINNc> values322222 = hashMap.values();
                                                                                                values322222.getClass();
                                                                                                while (r0.hasNext()) {
                                                                                                }
                                                                                                hashMap.clear();
                                                                                                bRbRmh4.ADIKda.clear();
                                                                                                bRbRmh4.AAWjF6fH.clear();
                                                                                                zdpelx2.ezDzCv6();
                                                                                                bRbRmh4.ul9uLJUM();
                                                                                            } catch (Throwable th14) {
                                                                                                th = th14;
                                                                                                bRbRmh4 = this;
                                                                                                zdpelx2 = zdpelx;
                                                                                                Collection<MediaCodec_N3R6yINNc> values2222222 = hashMap.values();
                                                                                                values2222222.getClass();
                                                                                                while (r1.hasNext()) {
                                                                                                }
                                                                                                hashMap.clear();
                                                                                                bRbRmh4.ADIKda.clear();
                                                                                                bRbRmh4.AAWjF6fH.clear();
                                                                                                zdpelx2.ezDzCv6();
                                                                                                bRbRmh4.ul9uLJUM();
                                                                                                throw th;
                                                                                            }
                                                                                        } else {
                                                                                            fwkegs45 = fwkegs31;
                                                                                            fwkegs34 = fwkegs28;
                                                                                            fwkegs37 = fwkegs58;
                                                                                            eyVXRY4 = eyVXRY3;
                                                                                            fwkegs10 = fwkegs24;
                                                                                            fwkegs33 = fwkegs27;
                                                                                            long j24 = j6;
                                                                                            fwkegs44 = fwkegs25;
                                                                                            fwkegs36 = fwkegs71;
                                                                                            if (j24 > j3) {
                                                                                                bRbRmh4 = this;
                                                                                                fwkegs5.ADIKda = (bRbRmh4.whjgU * j24) / 1000;
                                                                                                long j25 = fwkegs10.ADIKda - j24;
                                                                                                fwkegs10.ADIKda = j25;
                                                                                                fwkegs38 = fwkegs45;
                                                                                                fwkegs38.ADIKda = EffectDef_p54LN8d.BeCsUfuE(j25, 0L, 600L);
                                                                                                fwkegs39 = fwkegs44;
                                                                                                fwkegs39.ADIKda = uptimeMillis2;
                                                                                                j7 = uptimeMillis2;
                                                                                                dvnaz1rfe2.AAWjF6fH = -1L;
                                                                                                dvnaz1rfe2.ETXmI = null;
                                                                                                dvnaz1rfe2.QVd7WzeM = 0;
                                                                                                hashMap5.clear();
                                                                                                JAvXTOIr7 jAvXTOIr72 = u0PklcW1.f6rOkeW;
                                                                                                dvnaz1rfe = dvnaz1rfe2;
                                                                                                long j26 = ((YeGQBPlQ) eyVXRY4.ADIKda).whjgU;
                                                                                                eyVXRY4 = eyVXRY4;
                                                                                                long j27 = fwkegs38.ADIKda;
                                                                                                fwkegs10 = fwkegs10;
                                                                                                StringBuilder sb = new StringBuilder();
                                                                                                sb.append("lag ");
                                                                                                sb.append(whjgU);
                                                                                                sb.append("ms at ");
                                                                                                sb.append(j26);
                                                                                                sb.append("ms -> padded ");
                                                                                                sb.append(j24);
                                                                                                sb.append("ms, lead now ");
                                                                                                sb.append(j27);
                                                                                                str2 = "ms";
                                                                                                sb.append(str2);
                                                                                                u0PklcW1.f6rOkeW(sb.toString());
                                                                                                j11 = j7;
                                                                                            } else {
                                                                                                bRbRmh4 = this;
                                                                                                j7 = uptimeMillis2;
                                                                                            }
                                                                                        }
                                                                                        str2 = "ms";
                                                                                        fwkegs39 = fwkegs44;
                                                                                        fwkegs38 = fwkegs45;
                                                                                        dvnaz1rfe = dvnaz1rfe2;
                                                                                        j11 = j7;
                                                                                    }
                                                                                } else {
                                                                                    audioTimestamp = audioTimestamp3;
                                                                                    audioTrack2 = audioTrack5;
                                                                                }
                                                                                j6 = j3;
                                                                                fwkegs9 = fwkegs23;
                                                                                fwkegs12 = fwkegs32;
                                                                                fwkegs35 = fwkegs18;
                                                                                if (j5 > j3) {
                                                                                }
                                                                                str2 = "ms";
                                                                                fwkegs39 = fwkegs44;
                                                                                fwkegs38 = fwkegs45;
                                                                                dvnaz1rfe = dvnaz1rfe2;
                                                                                j11 = j7;
                                                                            }
                                                                        }
                                                                        l = null;
                                                                        whjgU = dvnaz1rfe2.whjgU(audioTimestamp3.framePosition, l);
                                                                        if (whjgU == null) {
                                                                        }
                                                                        if (whjgU == null) {
                                                                        }
                                                                        j6 = j3;
                                                                        fwkegs9 = fwkegs23;
                                                                        fwkegs12 = fwkegs32;
                                                                        fwkegs35 = fwkegs18;
                                                                        if (j5 > j3) {
                                                                        }
                                                                        str2 = "ms";
                                                                        fwkegs39 = fwkegs44;
                                                                        fwkegs38 = fwkegs45;
                                                                        dvnaz1rfe = dvnaz1rfe2;
                                                                        j11 = j7;
                                                                    } else {
                                                                        fwkegs33 = fwkegs27;
                                                                        audioTimestamp = audioTimestamp3;
                                                                        audioTrack2 = audioTrack5;
                                                                        fwkegs9 = fwkegs23;
                                                                        fwkegs34 = fwkegs28;
                                                                        fwkegs35 = fwkegs18;
                                                                        fwkegs36 = fwkegs26;
                                                                        hashMap5 = hashMap9;
                                                                        dvnaz1rfe = dvnaz1rfe2;
                                                                        fwkegs12 = fwkegs32;
                                                                        fwkegs37 = fwkegs58;
                                                                        eyVXRY4 = eyVXRY3;
                                                                        fwkegs10 = fwkegs24;
                                                                        fwkegs38 = fwkegs31;
                                                                        fwkegs39 = fwkegs25;
                                                                    }
                                                                } else {
                                                                    fwkegs33 = fwkegs27;
                                                                    fwkegs9 = fwkegs23;
                                                                    fwkegs34 = fwkegs28;
                                                                    fwkegs35 = fwkegs18;
                                                                    fwkegs36 = fwkegs26;
                                                                    dvnaz1rfe = dvnaz1rfe2;
                                                                    fwkegs12 = fwkegs32;
                                                                    audioTrack2 = audioTrack;
                                                                    fwkegs37 = fwkegs58;
                                                                    eyVXRY4 = eyVXRY3;
                                                                    fwkegs10 = fwkegs24;
                                                                    fwkegs38 = fwkegs31;
                                                                    fwkegs39 = fwkegs25;
                                                                    hashMap5 = hashMap9;
                                                                }
                                                                bRbRmh4 = bRbRmh42;
                                                                str2 = "ms";
                                                            }
                                                            fArr = fArr2;
                                                            Arrays.fill(fArr, TimelineKeyframeEngine.ezDzCv6);
                                                            long j28 = fwkegs5.ADIKda;
                                                            Ads_z4 = j28 <= j3 ? z2 : false;
                                                            if (Ads_z4) {
                                                                eyVXRY5 = eyVXRY4;
                                                                Object obj6 = eyVXRY5.ADIKda;
                                                                fwkegs40 = fwkegs33;
                                                                f = 0.0f;
                                                                z5 = Ads_z4;
                                                                for (VWbw5CGEi vWbw5CGEi : EffectDef_t4.ul9uLJUM(((YeGQBPlQ) obj6).f6rOkeW, fwkegs40.ADIKda, bRbRmh4.ezDzCv6, bRbRmh4.whjgU, ((YeGQBPlQ) obj6).whjgU)) {
                                                                    try {
                                                                        hashMap7 = hashMap;
                                                                    } catch (Throwable th15) {
                                                                        th = th15;
                                                                        zdpelx2 = zdpelx;
                                                                        Collection<MediaCodec_N3R6yINNc> values22222222 = hashMap.values();
                                                                        values22222222.getClass();
                                                                        while (r1.hasNext()) {
                                                                        }
                                                                        hashMap.clear();
                                                                        bRbRmh4.ADIKda.clear();
                                                                        bRbRmh4.AAWjF6fH.clear();
                                                                        zdpelx2.ezDzCv6();
                                                                        bRbRmh4.ul9uLJUM();
                                                                        throw th;
                                                                    }
                                                                    try {
                                                                        MediaCodec_N3R6yINNc n3R6yINNc4 = (MediaCodec_N3R6yINNc) hashMap7.get(vWbw5CGEi.f6rOkeW);
                                                                        if (n3R6yINNc4 == null) {
                                                                            hashMap = hashMap7;
                                                                        } else {
                                                                            HashMap hashMap10 = hashMap5;
                                                                            Float f2 = (Float) hashMap10.get(vWbw5CGEi.f6rOkeW);
                                                                            n3R6yINNc4.ezDzCv6(fArr, vWbw5CGEi, f2 != null ? f2.floatValue() : vWbw5CGEi.UgSSdblux, vWbw5CGEi.UgSSdblux);
                                                                            hashMap10.put(vWbw5CGEi.f6rOkeW, Float.valueOf(vWbw5CGEi.UgSSdblux));
                                                                            hashMap = hashMap7;
                                                                            hashMap5 = hashMap10;
                                                                        }
                                                                    } catch (InterruptedException unused13) {
                                                                        hashMap = hashMap7;
                                                                        zdpelx2 = zdpelx;
                                                                        Thread.currentThread().interrupt();
                                                                        Collection<MediaCodec_N3R6yINNc> values422222 = hashMap.values();
                                                                        values422222.getClass();
                                                                        while (r0.hasNext()) {
                                                                        }
                                                                        hashMap.clear();
                                                                        bRbRmh4.ADIKda.clear();
                                                                        bRbRmh4.AAWjF6fH.clear();
                                                                        zdpelx2.ezDzCv6();
                                                                        bRbRmh4.ul9uLJUM();
                                                                    } catch (Exception unused14) {
                                                                        hashMap = hashMap7;
                                                                        zdpelx2 = zdpelx;
                                                                        Collection<MediaCodec_N3R6yINNc> values3222222 = hashMap.values();
                                                                        values3222222.getClass();
                                                                        while (r0.hasNext()) {
                                                                        }
                                                                        hashMap.clear();
                                                                        bRbRmh4.ADIKda.clear();
                                                                        bRbRmh4.AAWjF6fH.clear();
                                                                        zdpelx2.ezDzCv6();
                                                                        bRbRmh4.ul9uLJUM();
                                                                    } catch (Throwable th16) {
                                                                        th = th16;
                                                                        hashMap = hashMap7;
                                                                        zdpelx2 = zdpelx;
                                                                        Collection<MediaCodec_N3R6yINNc> values222222222 = hashMap.values();
                                                                        values222222222.getClass();
                                                                        while (r1.hasNext()) {
                                                                        }
                                                                        hashMap.clear();
                                                                        bRbRmh4.ADIKda.clear();
                                                                        bRbRmh4.AAWjF6fH.clear();
                                                                        zdpelx2.ezDzCv6();
                                                                        bRbRmh4.ul9uLJUM();
                                                                        throw th;
                                                                    }
                                                                }
                                                                hashMap6 = hashMap5;
                                                                hashMap7 = hashMap;
                                                                zdpelx.f6rOkeW();
                                                            } else {
                                                                long j29 = j28 - bRbRmh4.ezDzCv6;
                                                                if (j29 < j3) {
                                                                    j29 = j3;
                                                                }
                                                                fwkegs5.ADIKda = j29;
                                                                f = 0.0f;
                                                                hashMap6 = hashMap5;
                                                                fwkegs40 = fwkegs33;
                                                                eyVXRY5 = eyVXRY4;
                                                                hashMap7 = hashMap;
                                                                z5 = Ads_z4;
                                                            }
                                                            if (SystemClock.uptimeMillis() - j > 20) {
                                                                i10++;
                                                            }
                                                            hashMap3 = hashMap7;
                                                            fwkegs7 = fwkegs38;
                                                            int i13 = i10;
                                                            fwkegs41 = fwkegs37;
                                                            if (fwkegs41.ADIKda >= j3) {
                                                                i4 = i2;
                                                                int i14 = 0;
                                                                while (true) {
                                                                    if (i14 >= i4) {
                                                                        fwkegs4 = fwkegs39;
                                                                        hashMap4 = hashMap6;
                                                                        fwkegs42 = fwkegs34;
                                                                        break;
                                                                    }
                                                                    if (fArr[i14] == f) {
                                                                        i14++;
                                                                    } else {
                                                                        fwkegs4 = fwkegs39;
                                                                        fwkegs42 = fwkegs34;
                                                                        long uptimeMillis3 = SystemClock.uptimeMillis() - fwkegs42.ADIKda;
                                                                        fwkegs41.ADIKda = uptimeMillis3;
                                                                        JAvXTOIr7 jAvXTOIr73 = u0PklcW1.f6rOkeW;
                                                                        hashMap4 = hashMap6;
                                                                        long j30 = fwkegs36.ADIKda;
                                                                        u0PklcW1.f6rOkeW("first sound " + uptimeMillis3 + "ms after play (head moved: " + (j30 < j3 ? "not yet" : j30 + str2) + ")");
                                                                    }
                                                                }
                                                            } else {
                                                                fwkegs4 = fwkegs39;
                                                                hashMap4 = hashMap6;
                                                                fwkegs42 = fwkegs34;
                                                                i4 = i2;
                                                            }
                                                            if (j - j12 < 5000) {
                                                                try {
                                                                    QVd7WzeM2 = Integer.valueOf(audioTrack2.getUnderrunCount());
                                                                } catch (Throwable th17) {
                                                                    QVd7WzeM2 = UI_s6jImW7A.QVd7WzeM(th17);
                                                                }
                                                                if (DataModel_YFwOZ.whjgU(QVd7WzeM2)) {
                                                                    QVd7WzeM2 = 0;
                                                                }
                                                                int intValue2 = ((Number) QVd7WzeM2).intValue();
                                                                int i15 = intValue2 - i11;
                                                                Set entrySet = hashMap3.entrySet();
                                                                entrySet.getClass();
                                                                Set<Map.Entry> set = entrySet;
                                                                j4 = 2;
                                                                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(set, 10));
                                                                for (Map.Entry entry : set) {
                                                                    entry.getClass();
                                                                    Object key = entry.getKey();
                                                                    key.getClass();
                                                                    Object value = entry.getValue();
                                                                    value.getClass();
                                                                    arrayList.add(MediaCodec_L8WylxF6.LjzdkTaiR((String) key, Long.valueOf(((MediaCodec_N3R6yINNc) value).yzolvGg())));
                                                                }
                                                                ArrayList arrayList2 = new ArrayList();
                                                                int size = arrayList.size();
                                                                int i16 = 0;
                                                                while (i16 < size) {
                                                                    int i17 = intValue2;
                                                                    Object obj7 = arrayList.get(i16);
                                                                    i16++;
                                                                    if (((Number) ((DataModel_yluye) obj7).ul9uLJUM()).longValue() > j3) {
                                                                        arrayList2.add(obj7);
                                                                    }
                                                                    intValue2 = i17;
                                                                }
                                                                int i18 = intValue2;
                                                                Collection values5 = hashMap3.values();
                                                                values5.getClass();
                                                                Iterator it = values5.iterator();
                                                                long j31 = j3;
                                                                while (it.hasNext()) {
                                                                    j31 += ((MediaCodec_N3R6yINNc) it.next()).QVd7WzeM();
                                                                }
                                                                Collection values6 = hashMap3.values();
                                                                values6.getClass();
                                                                Iterator it2 = values6.iterator();
                                                                fwkegs8 = fwkegs36;
                                                                fwkegs6 = fwkegs41;
                                                                long j32 = j3;
                                                                while (it2.hasNext()) {
                                                                    j32 += ((MediaCodec_N3R6yINNc) it2.next()).ETXmI();
                                                                }
                                                                Collection values7 = hashMap3.values();
                                                                values7.getClass();
                                                                Iterator it3 = values7.iterator();
                                                                fwkegs11 = fwkegs42;
                                                                fwkegs43 = fwkegs40;
                                                                long j33 = j3;
                                                                while (it3.hasNext()) {
                                                                    j33 += ((MediaCodec_N3R6yINNc) it3.next()).ADIKda();
                                                                }
                                                                if (i15 <= 0 && arrayList2.isEmpty() && i13 <= 0 && j31 <= j3 && j32 <= 2) {
                                                                    i5 = i4;
                                                                    i11 = i18;
                                                                    j12 = j;
                                                                    i10 = 0;
                                                                }
                                                                JAvXTOIr7 jAvXTOIr74 = u0PklcW1.f6rOkeW;
                                                                i5 = i4;
                                                                long j34 = j33;
                                                                long j35 = ((YeGQBPlQ) eyVXRY5.ADIKda).whjgU;
                                                                String RB9Whqf = BVWVeKmIb.RB9Whqf(arrayList2, null, null, null, new Graphics_EP5YqZ(eyVXRY5, 7, bRbRmh4), 31);
                                                                if (RB9Whqf.length() == 0) {
                                                                    RB9Whqf = "none";
                                                                }
                                                                u0PklcW1.f6rOkeW("audio health at " + j35 + "ms: underruns +" + i15 + ", slow blocks " + i13 + ", ring resets " + j31 + ", seeks " + j32 + ", gaps " + j34 + ", starved " + ((Object) RB9Whqf));
                                                                i11 = i18;
                                                                j12 = j;
                                                                i10 = 0;
                                                            } else {
                                                                fwkegs8 = fwkegs36;
                                                                fwkegs6 = fwkegs41;
                                                                i5 = i4;
                                                                fwkegs11 = fwkegs42;
                                                                fwkegs43 = fwkegs40;
                                                                j4 = 2;
                                                                i10 = i13;
                                                            }
                                                            i = i5;
                                                            for (i6 = 0; i6 < i; i6++) {
                                                                fArr[i6] = EffectDef_p54LN8d.j8bBm6Bc(fArr[i6], -1.0f, 1.0f);
                                                            }
                                                            if (audioTrack2.getPlayState() != 3) {
                                                                try {
                                                                    audioTrack2.play();
                                                                } catch (Throwable th18) {
                                                                    UI_s6jImW7A.QVd7WzeM(th18);
                                                                }
                                                            }
                                                            z3 = false;
                                                            QVd7WzeM3 = Integer.valueOf(audioTrack2.write(fArr, 0, i, 0));
                                                            if (DataModel_YFwOZ.whjgU(QVd7WzeM3)) {
                                                                QVd7WzeM3 = -1;
                                                            }
                                                            intValue = ((Number) QVd7WzeM3).intValue();
                                                            if (intValue <= 0) {
                                                                long j36 = intValue / j4;
                                                                fwkegs3 = fwkegs35;
                                                                fwkegs3.ADIKda += j36;
                                                                if (z5) {
                                                                    fwkegs2 = fwkegs43;
                                                                } else {
                                                                    fwkegs2 = fwkegs43;
                                                                    fwkegs2.ADIKda += j36;
                                                                }
                                                            } else {
                                                                fwkegs2 = fwkegs43;
                                                                fwkegs3 = fwkegs35;
                                                                if (intValue == 0) {
                                                                    Thread.sleep(j4);
                                                                } else {
                                                                    bRbRmh4.ul9uLJUM();
                                                                    Thread.sleep(25L);
                                                                    z6 = false;
                                                                    z7 = false;
                                                                    bRbRmh43 = bRbRmh4;
                                                                    fwkegs53 = fwkegs5;
                                                                    Ads_i8 = i;
                                                                    fwkegs56 = fwkegs8;
                                                                    hashMap9 = hashMap4;
                                                                    fwkegs52 = fwkegs4;
                                                                    dvnaz1rfe2 = dvnaz1rfe;
                                                                    fwkegs49 = fwkegs9;
                                                                    fwkegs48 = fwkegs12;
                                                                    fwkegs50 = fwkegs10;
                                                                    zdpelx2 = zdpelx;
                                                                    fwkegs57 = fwkegs11;
                                                                    yeGQBPlQ2 = yeGQBPlQ3;
                                                                    fwkegs51 = fwkegs7;
                                                                    j10 = j2;
                                                                    fwkegs58 = fwkegs6;
                                                                    audioTimestamp2 = audioTimestamp;
                                                                    j9 = -1;
                                                                    fArr4 = fArr;
                                                                    fwkegs46 = fwkegs2;
                                                                    fwkegs47 = fwkegs3;
                                                                    hashMap8 = hashMap3;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    fArr = fArr2;
                                                    Arrays.fill(fArr, TimelineKeyframeEngine.ezDzCv6);
                                                    long j282 = fwkegs5.ADIKda;
                                                    if (j282 <= j3) {
                                                    }
                                                    if (Ads_z4) {
                                                    }
                                                    if (SystemClock.uptimeMillis() - j > 20) {
                                                    }
                                                    hashMap3 = hashMap7;
                                                    fwkegs7 = fwkegs38;
                                                    int i132 = i10;
                                                    fwkegs41 = fwkegs37;
                                                    if (fwkegs41.ADIKda >= j3) {
                                                    }
                                                    if (j - j12 < 5000) {
                                                    }
                                                    i = i5;
                                                    while (i6 < i) {
                                                    }
                                                    if (audioTrack2.getPlayState() != 3) {
                                                    }
                                                    z3 = false;
                                                    QVd7WzeM3 = Integer.valueOf(audioTrack2.write(fArr, 0, i, 0));
                                                    if (DataModel_YFwOZ.whjgU(QVd7WzeM3)) {
                                                    }
                                                    intValue = ((Number) QVd7WzeM3).intValue();
                                                    if (intValue <= 0) {
                                                    }
                                                } catch (Throwable th19) {
                                                    th = th19;
                                                }
                                            } catch (InterruptedException unused15) {
                                            } catch (Exception unused16) {
                                            }
                                            j3 = 0;
                                            if (uptimeMillis2 - fwkegs25.ADIKda >= 1000) {
                                            }
                                            fwkegs33 = fwkegs27;
                                            fwkegs9 = fwkegs23;
                                            fwkegs34 = fwkegs28;
                                            fwkegs35 = fwkegs18;
                                            fwkegs36 = fwkegs26;
                                            dvnaz1rfe = dvnaz1rfe2;
                                            fwkegs12 = fwkegs32;
                                            audioTrack2 = audioTrack;
                                            fwkegs37 = fwkegs58;
                                            eyVXRY4 = eyVXRY3;
                                            fwkegs10 = fwkegs24;
                                            fwkegs38 = fwkegs31;
                                            fwkegs39 = fwkegs25;
                                            hashMap5 = hashMap9;
                                            bRbRmh4 = bRbRmh42;
                                            str2 = "ms";
                                        } catch (InterruptedException unused17) {
                                            bRbRmh4 = bRbRmh42;
                                        } catch (Exception unused18) {
                                            bRbRmh4 = bRbRmh42;
                                        } catch (Throwable th20) {
                                            th = th20;
                                            bRbRmh4 = bRbRmh42;
                                            zdpelx2 = zdpelx;
                                            Collection<MediaCodec_N3R6yINNc> values2222222222 = hashMap.values();
                                            values2222222222.getClass();
                                            while (r1.hasNext()) {
                                            }
                                            hashMap.clear();
                                            bRbRmh4.ADIKda.clear();
                                            bRbRmh4.AAWjF6fH.clear();
                                            zdpelx2.ezDzCv6();
                                            bRbRmh4.ul9uLJUM();
                                            throw th;
                                        }
                                    }
                                }
                                z6 = z3;
                                bRbRmh43 = bRbRmh4;
                                fwkegs53 = fwkegs5;
                                Ads_i8 = i;
                                fwkegs56 = fwkegs8;
                                hashMap9 = hashMap4;
                                fwkegs52 = fwkegs4;
                                dvnaz1rfe2 = dvnaz1rfe;
                                fwkegs49 = fwkegs9;
                                fwkegs48 = fwkegs12;
                                fwkegs50 = fwkegs10;
                                zdpelx2 = zdpelx;
                                fwkegs57 = fwkegs11;
                                yeGQBPlQ2 = yeGQBPlQ3;
                                fwkegs51 = fwkegs7;
                                j10 = j2;
                                fwkegs58 = fwkegs6;
                                audioTimestamp2 = audioTimestamp;
                                j9 = -1;
                                fArr4 = fArr;
                                fwkegs46 = fwkegs2;
                                fwkegs47 = fwkegs3;
                                hashMap8 = hashMap3;
                            }
                            if (bRbRmh43.UgSSdblux == null) {
                            }
                            obj = eyVXRY.ADIKda;
                            if (((YeGQBPlQ) obj).ezDzCv6) {
                            }
                            bRbRmh4 = bRbRmh43;
                            audioTimestamp = audioTimestamp2;
                            fwkegs2 = fwkegs46;
                            fwkegs3 = fwkegs47;
                            fwkegs4 = fwkegs52;
                            fwkegs5 = fwkegs53;
                            z3 = z6;
                            i = Ads_i8;
                            fArr = fArr4;
                            fwkegs6 = fwkegs58;
                            fwkegs7 = fwkegs;
                            hashMap3 = hashMap2;
                            fwkegs8 = fwkegs56;
                            hashMap4 = hashMap9;
                            fwkegs9 = fwkegs49;
                            fwkegs10 = fwkegs50;
                            fwkegs11 = fwkegs57;
                            dvnaz1rfe = dvnaz1rfe2;
                            fwkegs12 = fwkegs48;
                            if (!z7) {
                            }
                            Thread.sleep(25L);
                            z6 = z3;
                            bRbRmh43 = bRbRmh4;
                            fwkegs53 = fwkegs5;
                            Ads_i8 = i;
                            fwkegs56 = fwkegs8;
                            hashMap9 = hashMap4;
                            fwkegs52 = fwkegs4;
                            dvnaz1rfe2 = dvnaz1rfe;
                            fwkegs49 = fwkegs9;
                            fwkegs48 = fwkegs12;
                            fwkegs50 = fwkegs10;
                            zdpelx2 = zdpelx;
                            fwkegs57 = fwkegs11;
                            yeGQBPlQ2 = yeGQBPlQ3;
                            fwkegs51 = fwkegs7;
                            j10 = j2;
                            fwkegs58 = fwkegs6;
                            audioTimestamp2 = audioTimestamp;
                            j9 = -1;
                            fArr4 = fArr;
                            fwkegs46 = fwkegs2;
                            fwkegs47 = fwkegs3;
                            hashMap8 = hashMap3;
                        } catch (InterruptedException unused19) {
                            bRbRmh4 = bRbRmh43;
                        } catch (Exception unused20) {
                            bRbRmh4 = bRbRmh43;
                        } catch (Throwable th21) {
                            th = th21;
                            bRbRmh4 = bRbRmh43;
                        }
                        obj2.getClass();
                        YeGQBPlQ yeGQBPlQ5 = (YeGQBPlQ) obj2;
                        long j37 = fwkegs51.ADIKda;
                        if (!((YeGQBPlQ) eyVXRY6.ADIKda).ezDzCv6 || z7) {
                            eyVXRY = eyVXRY6;
                            Ads_z = z6;
                        } else {
                            eyVXRY = eyVXRY6;
                            Ads_z = true;
                        }
                        fwkegs = fwkegs51;
                        z2 = true;
                        bRbRmh43.l844Z(hashMap8, yeGQBPlQ5, uptimeMillis, zdpelx2, j37, Ads_z);
                        hashMap2 = hashMap8;
                        j = uptimeMillis;
                        zdpelx = zdpelx2;
                        yeGQBPlQ2 = (YeGQBPlQ) eyVXRY.ADIKda;
                        j2 = j;
                        YeGQBPlQ yeGQBPlQ32 = yeGQBPlQ2;
                    } catch (Throwable th22) {
                        th = th22;
                        bRbRmh4 = bRbRmh43;
                        hashMap = hashMap8;
                    }
                } catch (Throwable th23) {
                    th = th23;
                    bRbRmh4 = bRbRmh43;
                    hashMap = hashMap8;
                }
            } catch (InterruptedException unused21) {
                bRbRmh4 = bRbRmh43;
            } catch (Exception unused22) {
                bRbRmh4 = bRbRmh43;
            }
        }
        bRbRmh4 = bRbRmh43;
        hashMap = hashMap8;
        zDpElX zdpelx3 = zdpelx2;
        Collection<MediaCodec_N3R6yINNc> values8 = hashMap.values();
        values8.getClass();
        for (MediaCodec_N3R6yINNc n3R6yINNc5 : values8) {
            n3R6yINNc5.getClass();
            zdpelx3.whjgU(n3R6yINNc5);
        }
        zdpelx2 = zdpelx3;
        hashMap.clear();
        bRbRmh4.ADIKda.clear();
        bRbRmh4.AAWjF6fH.clear();
        zdpelx2.ezDzCv6();
        bRbRmh4.ul9uLJUM();
    }
}
