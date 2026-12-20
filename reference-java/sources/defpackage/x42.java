package defpackage;

/* loaded from: classes2.dex */
public final class x42 extends Exception {
    public final MediaCodec_u42 AAWjF6fH;
    public final String ADIKda;
    public final String QVd7WzeM;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x42(i42 i42Var, b52 b52Var, int i) {
        this(r5, b52Var, r7, null, H6OWkXZ5h.wZgCypW("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_neg_", r11, new StringBuilder(String.valueOf(r11).length() + 60)));
        String i42Var2 = i42Var.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 25 + i42Var2.length());
        sb.append("Decoder init failed: [");
        sb.append(i);
        sb.append("], ");
        sb.append(i42Var2);
        String sb2 = sb.toString();
        String str = i42Var.wZgCypW;
        int abs = Math.abs(i);
    }

    public x42(String str, Throwable th, String str2, MediaCodec_u42 u42Var, String str3) {
        super(str, th);
        this.ADIKda = str2;
        this.AAWjF6fH = u42Var;
        this.QVd7WzeM = str3;
    }
}
