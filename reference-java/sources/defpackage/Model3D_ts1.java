package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.Editable;
import android.text.Selection;
import com.google.mediapipe.framework.AssetCacheDbHelper;
import java.Ads_io.BufferedInputStream;
import java.Ads_io.BufferedOutputStream;
import java.Ads_io.DataInputStream;
import java.Ads_io.DataOutputStream;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.Ads_io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public class Model3D_ts1 implements cIa0MIvb, LZfHUBot, uv2HvE, pb3dsSK, VNma8S, qrBxFI, XGjaVQZv {
    public final /* synthetic */ int ADIKda;
    public static final Model3D_ts1 AAWjF6fH = new Model3D_ts1(0);
    public static final Model3D_ts1 QVd7WzeM = new Model3D_ts1(1);
    public static final Model3D_ts1 ETXmI = new Model3D_ts1(2);
    public static final Model3D_ts1 yzolvGg = new Model3D_ts1(3);
    public static final Model3D_ts1 LyrUgTu = new Model3D_ts1(4);
    public static final Model3D_ts1 wZgCypW = new Model3D_ts1(5);
    public static final Model3D_ts1 K9OlLG = new Model3D_ts1(6);
    public static final Model3D_ts1 VqSO4Lt = new Model3D_ts1(7);
    public static final Model3D_ts1 qLct9R1Ik = new Model3D_ts1(8);
    public static final Model3D_ts1 rj2oTU = new Model3D_ts1(9);

    public /* synthetic */ Model3D_ts1(int i) {
        this.ADIKda = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0045, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0082, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0075, code lost:
    
        if (r11 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00a2, code lost:
    
        if (r10 != (-1)) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean LjzdkTaiR(mw99yA1 mw99ya1, Editable editable, int i, int i2, boolean Ads_z) {
        int min;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (Ads_z) {
                    int max = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && max >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (max == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart >= 0) {
                                    char charAt = editable.charAt(selectionStart);
                                    if (z2) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt)) {
                                        max--;
                                    } else {
                                        if (Character.isHighSurrogate(charAt)) {
                                            break loop0;
                                        }
                                        z2 = true;
                                    }
                                } else if (!z2) {
                                    selectionStart = 0;
                                }
                            }
                            max--;
                        }
                    }
                    selectionStart = -1;
                    int max2 = Math.max(i2, 0);
                    min = editable.length();
                    if (selectionEnd >= 0 && min >= selectionEnd && max2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (max2 == 0) {
                                    min = selectionEnd;
                                    break loop2;
                                }
                                if (selectionEnd < min) {
                                    char charAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt2)) {
                                        max2--;
                                        selectionEnd++;
                                    } else {
                                        if (Character.isLowSurrogate(charAt2)) {
                                            break loop2;
                                        }
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                }
                            }
                            max2--;
                            selectionEnd++;
                        }
                    }
                    min = -1;
                    if (selectionStart != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    min = Math.min(selectionEnd + i2, editable.length());
                }
                Graphics_eneUEb2z9[] eneueb2z9Arr = (Graphics_eneUEb2z9[]) editable.getSpans(selectionStart, min, Graphics_eneUEb2z9.class);
                if (eneueb2z9Arr != null && eneueb2z9Arr.length > 0) {
                    for (Graphics_eneUEb2z9 eneueb2z9 : eneueb2z9Arr) {
                        int spanStart = editable.getSpanStart(eneueb2z9);
                        int spanEnd = editable.getSpanEnd(eneueb2z9);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    mw99ya1.beginBatchEdit();
                    editable.delete(max3, min2);
                    mw99ya1.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static GrZwg LyrUgTu(String str) {
        Object obj;
        str.getClass();
        OymPr oymPr = GrZwg.wZgCypW;
        oymPr.getClass();
        BKDHLJ bkdhlj = new BKDHLJ(oymPr);
        while (true) {
            if (!bkdhlj.hasNext()) {
                obj = null;
                break;
            }
            obj = bkdhlj.next();
            if (((GrZwg) obj).ADIKda.equals(str)) {
                break;
            }
        }
        GrZwg grZwg = (GrZwg) obj;
        return grZwg == null ? GrZwg.yzolvGg : grZwg;
    }

    public static void Nz1TwXGk(File file, oc864eBag oc864ebag, MLInfer_qojzka qojzkaVar, Hgara hgara, OeH2scV0n oeH2scV0n) {
        byte[] rDKpR1 = rDKpR1(oc864ebag, oeH2scV0n);
        File file2 = new File(file.getParentFile(), file.getName() + "." + UUID.randomUUID() + ".tmp");
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file2), 8192));
            try {
                dataOutputStream.writeInt(1262899799);
                dataOutputStream.writeInt(1);
                dataOutputStream.writeInt(hgara.f6rOkeW());
                dataOutputStream.writeInt(qojzkaVar.f6rOkeW.size());
                dataOutputStream.write(rDKpR1);
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] bytes = qojzkaVar.f6rOkeW().getBytes(ePEtAg9.f6rOkeW);
                bytes.getClass();
                dataOutputStream.write(messageDigest.digest(bytes));
                int f6rOkeW = hgara.f6rOkeW();
                for (int i = 0; i < f6rOkeW; i++) {
                    if (i % 4096 == 0) {
                        oeH2scV0n.f6rOkeW();
                    }
                    int i2 = i * 4;
                    dataOutputStream.write(hgara.f6rOkeW, i2, 4);
                    for (int i3 = 0; i3 < 4; i3++) {
                        dataOutputStream.writeFloat(hgara.whjgU[i2 + i3]);
                    }
                }
                dataOutputStream.close();
                oeH2scV0n.f6rOkeW();
                try {
                    Files.move(file2.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                } catch (AtomicMoveNotSupportedException unused) {
                    Files.move(file2.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
                }
            } finally {
            }
        } finally {
            file2.delete();
        }
    }

    public static String O6GpiiET(hdYbi hdybi) {
        if (hdYbi.yzolvGg.contains(hdybi)) {
            return "kfPos*";
        }
        if (hdYbi.LyrUgTu.contains(hdybi)) {
            return "kfRot*";
        }
        return null;
    }

    public static final float QVd7WzeM(float f, float[] fArr, float[] fArr2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float abs = Math.abs(f);
        float signum = Math.signum(f);
        int binarySearch = Arrays.binarySearch(fArr, abs);
        if (binarySearch >= 0) {
            return signum * fArr2[binarySearch];
        }
        int i = -(binarySearch + 1);
        int i2 = i - 1;
        if (i2 >= fArr.length - 1) {
            float f6 = fArr[fArr.length - 1];
            return f6 == TimelineKeyframeEngine.ezDzCv6 ? TimelineKeyframeEngine.ezDzCv6 : (fArr2[fArr.length - 1] / f6) * f;
        }
        if (i2 == -1) {
            float UI_f7 = fArr[0];
            f4 = fArr2[0];
            f5 = UI_f7;
            f3 = 0.0f;
            f2 = 0.0f;
        } else {
            float f8 = fArr[i2];
            float Ads_f9 = fArr[i];
            f2 = fArr2[i2];
            f3 = f8;
            f4 = fArr2[i];
            f5 = Ads_f9;
        }
        return (((f4 - f2) * Math.max(TimelineKeyframeEngine.ezDzCv6, Math.min(1.0f, f3 == f5 ? 0.0f : (abs - f3) / (f5 - f3)))) + f2) * signum;
    }

    public static long VqSO4Lt() {
        return FLGa5.ETXmI;
    }

    public static MLInfer_qojzka YjE2wtb2(String str) {
        str.getClass();
        File file = new File(str);
        long length = file.length();
        Integer num = null;
        if (1 > length || length >= 131073) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        Gs0LuPN gs0LuPN = new Gs0LuPN(GQ54eJClC.RB9Whqf(file));
        int i = 1;
        if (gs0LuPN.ul9uLJUM(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION) != 1) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        owCtUf l844Z = gs0LuPN.l844Z("bones");
        ArrayList arrayList = l844Z.f6rOkeW;
        if (arrayList.size() > 128) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Gs0LuPN ul9uLJUM = l844Z.ul9uLJUM(i3);
            owCtUf l844Z2 = ul9uLJUM.l844Z("head");
            if (l844Z2.f6rOkeW.size() != 3) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            String pCMOplmOO = ul9uLJUM.pCMOplmOO("key");
            String pCMOplmOO2 = ul9uLJUM.pCMOplmOO("name");
            String rj2oTU2 = ul9uLJUM.rj2oTU("parent", "");
            if (rj2oTU2.length() == 0) {
                rj2oTU2 = null;
            }
            arrayList2.add(new nQ7HfUn(pCMOplmOO, pCMOplmOO2, rj2oTU2, new H2ruV((float) l844Z2.whjgU(i2), (float) l844Z2.whjgU(i), (float) l844Z2.whjgU(2))));
            i3++;
            i = i;
            size = size;
            i2 = 0;
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            Integer valueOf = Integer.valueOf(Integer.parseInt(((nQ7HfUn) it.next()).f6rOkeW));
            loop1: while (true) {
                num = valueOf;
                while (it.hasNext()) {
                    valueOf = Integer.valueOf(Integer.parseInt(((nQ7HfUn) it.next()).f6rOkeW));
                    if (num.compareTo(valueOf) < 0) {
                        break;
                    }
                }
            }
        }
        return new MLInfer_qojzka(arrayList2, gs0LuPN.yzolvGg((num != null ? num.intValue() : -1) + 1, "nextKey"));
    }

    public static a2pIG8rM efpUr(String str) {
        ArrayList arrayList = new ArrayList(3);
        for (int i = 0; i < 3; i++) {
            String AAWjF6fH2 = x81uH1X.AAWjF6fH("color.", "rgb".charAt(i));
            if (FrFCZD.M2b6zB(str) || FrFCZD.EdgpIq(str, ':') || FrFCZD.M2b6zB(AAWjF6fH2) || FrFCZD.EdgpIq(AAWjF6fH2, ':')) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            arrayList.add("light:" + str + ":" + AAWjF6fH2);
        }
        return new a2pIG8rM(arrayList);
    }

    public static final void lfEweIeJ(ByteBuffer byteBuffer, MessageDigest messageDigest, int i) {
        if (byteBuffer.remaining() < 4) {
            messageDigest.update(byteBuffer.array(), 0, byteBuffer.position());
            byteBuffer.clear();
        }
        byteBuffer.putInt(i);
    }

    public static float nccOKIk2y(float f, float f2, int i) {
        float f3 = ((f / 60.0f) + i) % 6.0f;
        return 1.0f - (Math.max(TimelineKeyframeEngine.ezDzCv6, Math.min(f3, Math.min(4.0f - f3, 1.0f))) * (f2 * 1.0f));
    }

    public static long qLct9R1Ik() {
        return FLGa5.l844Z;
    }

    public static byte[] rDKpR1(oc864eBag oc864ebag, OeH2scV0n oeH2scV0n) {
        oc864ebag.getClass();
        oeH2scV0n.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        ByteBuffer order = ByteBuffer.allocate(12288).order(ByteOrder.LITTLE_ENDIAN);
        ArrayList arrayList = oc864ebag.f6rOkeW;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            bLo1z0 blo1z0 = (bLo1z0) obj;
            if (i % 4096 == 0) {
                oeH2scV0n.f6rOkeW();
            }
            H2ruV h2ruV = blo1z0.f6rOkeW;
            lfEweIeJ(order, messageDigest, Float.floatToIntBits(h2ruV.f6rOkeW));
            lfEweIeJ(order, messageDigest, Float.floatToIntBits(h2ruV.whjgU));
            lfEweIeJ(order, messageDigest, Float.floatToIntBits(h2ruV.ezDzCv6));
            i = i3;
        }
        int[] iArr = oc864ebag.whjgU;
        int length = iArr.length;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int i6 = iArr[i4];
            int i7 = i5 + 1;
            if (i5 % 12288 == 0) {
                oeH2scV0n.f6rOkeW();
            }
            lfEweIeJ(order, messageDigest, i6);
            i4++;
            i5 = i7;
        }
        messageDigest.update(order.array(), 0, order.position());
        byte[] digest = messageDigest.digest();
        digest.getClass();
        return digest;
    }

    public static List rGxYDgGQl(String str) {
        str.getClass();
        if (str.equals("kfPos*")) {
            return hdYbi.yzolvGg;
        }
        if (str.equals("kfRot*")) {
            return hdYbi.LyrUgTu;
        }
        return null;
    }

    public static List rj2oTU(String str) {
        str.getClass();
        List rGxYDgGQl = rGxYDgGQl(str);
        if (rGxYDgGQl == null) {
            ArrayList EdgpIq = ModelVideoImportPipeline.EdgpIq(str);
            return EdgpIq == null ? EffectDef_dw.IexGxNR(str) : EdgpIq;
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(rGxYDgGQl, 10));
        Iterator it = rGxYDgGQl.iterator();
        while (it.hasNext()) {
            arrayList.add(((hdYbi) it.next()).ADIKda);
        }
        return arrayList;
    }

    public static long u7AVZt5(float f, float f2) {
        int i = FLGa5.LyrUgTu;
        w6CpRf w6cprf = JUCKfGo.l844Z;
        if (TimelineKeyframeEngine.ezDzCv6 > f || f > 360.0f || TimelineKeyframeEngine.ezDzCv6 > f2 || f2 > 1.0f) {
            Wk35dzA.f6rOkeW("HSV (" + f + ", " + f2 + ", 1.0) must be in range (0..360, 0..1, 0..1)");
        }
        return Timeline_an1.f6rOkeW(nccOKIk2y(f, f2, 5), nccOKIk2y(f, f2, 3), nccOKIk2y(f, f2, 1), 1.0f, w6cprf);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String v1apS(String str) {
        String substring;
        int rinpGNjq6;
        String VqSO4Lt2;
        Object obj;
        str.getClass();
        if (str.startsWith("pin:") && (T2AXuk0.BeCsUfuE(str, ":pos.x", false) || T2AXuk0.BeCsUfuE(str, ":pos.y", false))) {
            String substring2 = (str.startsWith("pin:") && (rinpGNjq6 = FrFCZD.rinpGNjq6((substring = str.substring(4)), ':', 0, false, 6)) > 0) ? substring.substring(0, rinpGNjq6) : null;
            if (substring2 != null) {
                VqSO4Lt2 = H6OWkXZ5h.VqSO4Lt("pin:", substring2, ":pos");
                if (VqSO4Lt2 == null) {
                    return VqSO4Lt2;
                }
                String NrZbcH = FrFCZD.NrZbcH(str, '.', "");
                List EdgpIq = ModelVideoImportPipeline.EdgpIq(NrZbcH);
                if (EdgpIq == null) {
                    EdgpIq = iSrlW8ZYG.ADIKda;
                }
                if (!EdgpIq.contains(str)) {
                    NrZbcH = null;
                }
                if (NrZbcH != null) {
                    return NrZbcH;
                }
                OymPr oymPr = hdYbi.wG8XtF;
                oymPr.getClass();
                BKDHLJ bkdhlj = new BKDHLJ(oymPr);
                while (true) {
                    if (!bkdhlj.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = bkdhlj.next();
                    if (((hdYbi) obj).ADIKda.equals(str)) {
                        break;
                    }
                }
                hdYbi hdybi = (hdYbi) obj;
                if (hdybi == null) {
                    return null;
                }
                return O6GpiiET(hdybi);
            }
        }
        VqSO4Lt2 = null;
        if (VqSO4Lt2 == null) {
        }
    }

    public static Hgara wDcZsq(File file, oc864eBag oc864ebag, MLInfer_qojzka qojzkaVar, OeH2scV0n oeH2scV0n) {
        oc864ebag.getClass();
        List list = qojzkaVar.f6rOkeW;
        oeH2scV0n.getClass();
        long length = file.length();
        ArrayList arrayList = oc864ebag.f6rOkeW;
        if (length == (arrayList.size() * 20) + 80) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file), 8192));
                try {
                    if (dataInputStream.readInt() == 1262899799 && dataInputStream.readInt() == 1 && dataInputStream.readInt() == arrayList.size() && dataInputStream.readInt() == list.size()) {
                        byte[] bArr = new byte[32];
                        dataInputStream.readFully(bArr);
                        byte[] bArr2 = new byte[32];
                        dataInputStream.readFully(bArr2);
                        if (Arrays.equals(bArr, rDKpR1(oc864ebag, oeH2scV0n))) {
                            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                            byte[] bytes = qojzkaVar.f6rOkeW().getBytes(ePEtAg9.f6rOkeW);
                            bytes.getClass();
                            if (Arrays.equals(bArr2, messageDigest.digest(bytes))) {
                                Hgara hgara = new Hgara(new byte[arrayList.size() * 4], new float[arrayList.size() * 4]);
                                int f6rOkeW = hgara.f6rOkeW();
                                for (int i = 0; i < f6rOkeW; i++) {
                                    if (i % 4096 == 0) {
                                        oeH2scV0n.f6rOkeW();
                                    }
                                    for (int i2 = 0; i2 < 4; i2++) {
                                        int readUnsignedByte = dataInputStream.readUnsignedByte();
                                        if (readUnsignedByte >= list.size()) {
                                            dataInputStream.close();
                                            return null;
                                        }
                                        hgara.f6rOkeW[(i * 4) + i2] = (byte) readUnsignedByte;
                                    }
                                    float f = 0.0f;
                                    for (int i3 = 0; i3 < 4; i3++) {
                                        float readFloat = dataInputStream.readFloat();
                                        if (Math.abs(readFloat) <= Float.MAX_VALUE && readFloat >= TimelineKeyframeEngine.ezDzCv6 && readFloat <= 1.0f) {
                                            hgara.whjgU[(i * 4) + i3] = readFloat;
                                            f += readFloat;
                                        }
                                        dataInputStream.close();
                                        return null;
                                    }
                                    if (Math.abs(f - 1.0f) > 1.0E-4f) {
                                        dataInputStream.close();
                                        return null;
                                    }
                                }
                                dataInputStream.close();
                                return hgara;
                            }
                        }
                        dataInputStream.close();
                        return null;
                    }
                    dataInputStream.close();
                    return null;
                } finally {
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static a2pIG8rM wG8XtF(String str, boolean Ads_z) {
        str.getClass();
        String str2 = Ads_z ? "rgb" : "rgba";
        ArrayList arrayList = new ArrayList(str2.length());
        for (int i = 0; i < str2.length(); i++) {
            char charAt = str2.charAt(i);
            String str3 = (Ads_z ? "emissiveFactor" : "baseColorFactor") + "." + charAt;
            if (FrFCZD.M2b6zB(str) || FrFCZD.EdgpIq(str, ':') || FrFCZD.M2b6zB(str3) || FrFCZD.EdgpIq(str3, ':')) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            arrayList.add("mat:" + str + ":" + str3);
        }
        return new a2pIG8rM(arrayList);
    }

    public static long wZgCypW() {
        return FLGa5.whjgU;
    }

    public static hdYbi yzolvGg(PiPCnBQ piPCnBQ) {
        piPCnBQ.getClass();
        switch (R7E2hdCn.f6rOkeW[piPCnBQ.ordinal()]) {
            case 1:
                return hdYbi.wZgCypW;
            case 2:
                return hdYbi.K9OlLG;
            case 3:
                return hdYbi.VqSO4Lt;
            case 4:
                return hdYbi.O6GpiiET;
            case 5:
                return hdYbi.v1apS;
            case 6:
                return hdYbi.qLct9R1Ik;
            case 7:
                return hdYbi.rj2oTU;
            case 8:
                return hdYbi.rGxYDgGQl;
            case 9:
                return hdYbi.LjzdkTaiR;
            case 10:
                return hdYbi.kYyJL6z;
            case 11:
                return hdYbi.u7AVZt5;
            default:
                Analytics_hLre3N.ADIKda();
                return null;
        }
    }

    @Override // defpackage.qrBxFI
    public void AAWjF6fH(Object obj, String str) {
    }

    @Override // defpackage.cIa0MIvb
    public void ADIKda() {
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:(6:11|12|13|(1:15)|16|17)(2:20|21))(2:22|23))(6:30|31|32|33|(1:35)|28)|24|25|26))|41|6|7|(0)(0)|24|25|26|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0079, code lost:
    
        if (UI_r6 != r4) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r7v0, types: [oPISZ] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object ETXmI(oPISZ opisz, ZoQjxgQI zoQjxgQI) {
        I5G0Y i5g0y;
        int i;
        Net_H9416mMY h9416mMY;
        String str;
        if (zoQjxgQI instanceof I5G0Y) {
            i5g0y = (I5G0Y) zoQjxgQI;
            int i2 = i5g0y.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                i5g0y.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = i5g0y.AAWjF6fH;
                i = i5g0y.ETXmI;
                String str2 = "";
                cHVQD chvqd = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Net_H9416mMY h9416mMY2 = (Net_H9416mMY) opisz;
                    w42 ul9uLJUM = h9416mMY2.ul9uLJUM();
                    try {
                        ul9uLJUM.getClass();
                        i5g0y.ADIKda = h9416mMY2;
                        i5g0y.ETXmI = 1;
                        Object AAWjF6fH2 = PoseTrack_WFQv2VwP.AAWjF6fH(ul9uLJUM, i5g0y);
                        if (AAWjF6fH2 != chvqd) {
                            opisz = h9416mMY2;
                            obj = AAWjF6fH2;
                        }
                    } catch (Exception unused) {
                        opisz = h9416mMY2;
                        h9416mMY = opisz;
                        str = "";
                        w42 ezDzCv6 = h9416mMY.ezDzCv6();
                        ezDzCv6.getClass();
                        i5g0y.ADIKda = str;
                        i5g0y.ETXmI = 2;
                        obj = PoseTrack_WFQv2VwP.AAWjF6fH(ezDzCv6, i5g0y);
                        opisz = str;
                    }
                    return chvqd;
                }
                if (i != 1) {
                    if (i != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    String str3 = (String) i5g0y.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    opisz = str3;
                    String str4 = (String) obj;
                    if (str4 != null) {
                        str2 = str4;
                    }
                    return new Olqqe(str2, opisz);
                }
                oPISZ opisz2 = (oPISZ) i5g0y.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj);
                opisz = opisz2;
                String str5 = ((UHTL4) obj).f6rOkeW;
                str5.getClass();
                Net_H9416mMY h9416mMY3 = opisz;
                str = str5;
                h9416mMY = h9416mMY3;
                w42 ezDzCv62 = h9416mMY.ezDzCv6();
                ezDzCv62.getClass();
                i5g0y.ADIKda = str;
                i5g0y.ETXmI = 2;
                obj = PoseTrack_WFQv2VwP.AAWjF6fH(ezDzCv62, i5g0y);
                opisz = str;
            }
        }
        i5g0y = new I5G0Y(this, zoQjxgQI);
        Object obj2 = i5g0y.AAWjF6fH;
        i = i5g0y.ETXmI;
        String str22 = "";
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
        String str52 = ((UHTL4) obj2).f6rOkeW;
        str52.getClass();
        Net_H9416mMY h9416mMY32 = opisz;
        str = str52;
        h9416mMY = h9416mMY32;
        w42 ezDzCv622 = h9416mMY.ezDzCv6();
        ezDzCv622.getClass();
        i5g0y.ADIKda = str;
        i5g0y.ETXmI = 2;
        obj2 = PoseTrack_WFQv2VwP.AAWjF6fH(ezDzCv622, i5g0y);
        opisz = str;
    }

    @Override // defpackage.qrBxFI
    public void HFMOOd6dn(int i) {
    }

    public zCcrOzCJ3 JDp16(PoseTrack_gUo9vfan guo9vfan, oc864eBag oc864ebag, OeH2scV0n oeH2scV0n) {
        guo9vfan.getClass();
        oeH2scV0n.getClass();
        String str = guo9vfan.O6GpiiET;
        if (str == null) {
            Analytics_hLre3N.wZgCypW("Required value was null.");
            return null;
        }
        MLInfer_qojzka YjE2wtb2 = YjE2wtb2(str);
        Hgara j8bBm6Bc = j8bBm6Bc(str, oc864ebag, YjE2wtb2, oeH2scV0n);
        ArrayList arrayList = oc864ebag.f6rOkeW;
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            bLo1z0 blo1z0 = (bLo1z0) obj;
            if (i % 4096 == 0) {
                oeH2scV0n.f6rOkeW();
            }
            arrayList2.add(bLo1z0.f6rOkeW(blo1z0, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, j8bBm6Bc.whjgU(i), null, 12287));
            i = i3;
        }
        return new zCcrOzCJ3(new oc864eBag(arrayList2, oc864ebag.whjgU, oc864ebag.ezDzCv6), YjE2wtb2.ezDzCv6(), null);
    }

    public Signature[] K9OlLG(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // defpackage.XGjaVQZv
    public w6bMYA UgSSdblux(ss89Nh ss89nh) {
        return new SNmDGsX((Context) ss89nh.yzolvGg, (String) ss89nh.AAWjF6fH, (WorkMgr_w0) ss89nh.LyrUgTu, ss89nh.QVd7WzeM, ss89nh.ETXmI);
    }

    @Override // defpackage.qrBxFI
    public void ezDzCv6(String str, Object obj) {
    }

    @Override // defpackage.LZfHUBot
    public byte[] f6rOkeW(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    public synchronized Hgara j8bBm6Bc(String str, oc864eBag oc864ebag, MLInfer_qojzka qojzkaVar, OeH2scV0n oeH2scV0n) {
        Hgara wDcZsq;
        str.getClass();
        oeH2scV0n.getClass();
        File file = new File(EffectDef_b22.ABtCvv(str));
        wDcZsq = wDcZsq(file, oc864ebag, qojzkaVar, oeH2scV0n);
        if (wDcZsq == null) {
            wDcZsq = ss1.pCMOplmOO(oc864ebag, qojzkaVar, oeH2scV0n, null, null, 52);
            try {
                Nz1TwXGk(file, oc864ebag, qojzkaVar, wDcZsq, oeH2scV0n);
            } catch (IOException unused) {
            }
        }
        return wDcZsq;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        r5 = r7.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007c, code lost:
    
        if (r5 <= r2.length()) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007f, code lost:
    
        r4 = java.util.Arrays.copyOf(r4, r5);
        r2.readFully(r4, 20, r5 - 20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008b, code lost:
    
        if (defpackage.EffectDef_lr.rGxYDgGQl(r4) == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008d, code lost:
    
        r1 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean kYyJL6z(PoseTrack_gUo9vfan guo9vfan) {
        int WfEYtijf;
        guo9vfan.getClass();
        boolean Ads_z = false;
        if (!EffectDef_kpF3wsvz.efpUr(guo9vfan.ezDzCv6, "glb")) {
            return false;
        }
        PoseTrack_enhMgvW enhmgvw = PoseTrack_enhMgvW.f6rOkeW;
        iE1Yf3yp UgSSdblux = PoseTrack_enhMgvW.UgSSdblux(guo9vfan.whjgU);
        LinkedHashMap linkedHashMap = PoseLandmarkData.O6GpiiET;
        Boolean bool = (Boolean) linkedHashMap.get(UgSSdblux);
        if (bool != null) {
            return bool.booleanValue();
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(UgSSdblux.f6rOkeW, "r");
        try {
            if (randomAccessFile.length() >= 20) {
                byte[] bArr = new byte[20];
                randomAccessFile.readFully(bArr);
                Integer num = null;
                if (EffectDef_s4.WfEYtijf(0, bArr) == 1179937895 && EffectDef_s4.WfEYtijf(16, bArr) == 1313821514 && (WfEYtijf = EffectDef_s4.WfEYtijf(12, bArr)) > 0 && WfEYtijf <= 67108864) {
                    num = Integer.valueOf(WfEYtijf + 20);
                }
            }
            randomAccessFile.close();
            linkedHashMap.put(UgSSdblux, Boolean.valueOf(Ads_z));
            while (true) {
                LinkedHashMap linkedHashMap2 = PoseLandmarkData.O6GpiiET;
                if (linkedHashMap2.size() <= 8) {
                    return Ads_z;
                }
                Set keySet = linkedHashMap2.keySet();
                keySet.getClass();
                linkedHashMap2.remove(BVWVeKmIb.vMWSEP5G(keySet));
            }
        } finally {
        }
    }

    @Override // defpackage.cIa0MIvb
    public void l844Z(BemFWjc bemFWjc) {
        bemFWjc.getClass();
        int i = bemFWjc.f6rOkeW;
        Skjdi skjdi = null;
        if (i == 0) {
            EffectDef_kpF3wsvz.udFZ2CUi(BillingSubscriptionManager.whjgU, null, null, new dsWbGlE(2, skjdi, 0), 3);
            return;
        }
        bW8tfPp bw8tfpp = BillingSubscriptionManager.ul9uLJUM;
        bw8tfpp.getClass();
        bw8tfpp.AAWjF6fH(null, IR1o9YFUW.QVd7WzeM);
        bW8tfPp bw8tfpp2 = nz7Qygf.f6rOkeW;
        nz7Qygf.whjgU();
    }

    @Override // defpackage.qrBxFI
    public void pCMOplmOO(String str) {
    }

    public String toString() {
        switch (this.ADIKda) {
            case 15:
                return "CompositionErrorContext";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.pb3dsSK
    public long ul9uLJUM(long j, long j2) {
        float l844Z = EffectDef_uz.l844Z(j, j2);
        long floatToRawIntBits = (Float.floatToRawIntBits(l844Z) << 32) | (Float.floatToRawIntBits(l844Z) & 4294967295L);
        int i = DYAS1.f6rOkeW;
        return floatToRawIntBits;
    }

    @Override // defpackage.qrBxFI
    public qrBxFI whjgU(IOException iOException) {
        return this;
    }
}
