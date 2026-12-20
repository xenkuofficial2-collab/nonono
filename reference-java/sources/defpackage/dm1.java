package defpackage;

import java.Ads_io.Writer;
import java.util.Objects;

/* loaded from: classes.dex */
public final class dm1 extends Writer {
    public final cm1 AAWjF6fH = new cm1();
    public final StringBuilder ADIKda;

    public dm1(StringBuilder sb) {
        this.ADIKda = sb;
    }

    @Override // java.Ads_io.Writer, java.lang.Appendable
    public final Writer append(CharSequence charSequence) {
        this.ADIKda.append(charSequence);
        return this;
    }

    @Override // java.Ads_io.Writer, java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.Ads_io.Writer, java.Ads_io.Flushable
    public final void flush() {
    }

    @Override // java.Ads_io.Writer
    public final void write(char[] cArr, int i, int i2) {
        cm1 cm1Var = this.AAWjF6fH;
        cm1Var.ADIKda = cArr;
        cm1Var.AAWjF6fH = null;
        this.ADIKda.append((CharSequence) cm1Var, i, i2 + i);
    }

    @Override // java.Ads_io.Writer, java.lang.Appendable
    public final /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence) {
        append(charSequence);
        return this;
    }

    @Override // java.Ads_io.Writer, java.lang.Appendable
    public final Writer append(CharSequence charSequence, int i, int i2) {
        this.ADIKda.append(charSequence, i, i2);
        return this;
    }

    @Override // java.Ads_io.Writer, java.lang.Appendable
    public final /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence, int i, int i2) {
        append(charSequence, i, i2);
        return this;
    }

    @Override // java.Ads_io.Writer
    public final void write(int i) {
        this.ADIKda.append((char) i);
    }

    @Override // java.Ads_io.Writer
    public final void write(String str, int i, int i2) {
        Objects.requireNonNull(str);
        this.ADIKda.append((CharSequence) str, i, i2 + i);
    }
}
