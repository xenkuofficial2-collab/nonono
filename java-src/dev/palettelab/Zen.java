package dev.palettelab;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.Gravity;
import android.widget.SeekBar;
import android.widget.TextView;

/**
 * Shared look for Palette Lab and the Tools sheet: sumi (ink) ground, kinari (undyed paper) text,
 * one shu (vermilion) accent, hairline borders, small corners, serif titles, kanji labels.
 */
public final class Zen {
    private Zen() { }

    public static final int SUMI = 0xFF141413;    // ink ground
    public static final int SUMI2 = 0xFF1C1B19;   // raised paper-dark
    public static final int SUMI3 = 0xFF292724;   // pressed / fields
    public static final int LINE = 0xFF3B3833;    // hairline
    public static final int KINARI = 0xFFEFE9DC;  // text
    public static final int NEZUMI = 0xFF8E897E;  // quiet grey
    public static final int SHU = 0xFFD8432A;     // vermilion
    public static final int ON_SHU = 0xFFFBF5EA;

    public static final Typeface SERIF = Typeface.create("serif", Typeface.NORMAL);
    public static final Typeface SERIF_BOLD = Typeface.create("serif", Typeface.BOLD);
    public static final Typeface SANS = Typeface.create("sans-serif", Typeface.NORMAL);
    public static final Typeface MEDIUM = Typeface.create("sans-serif-medium", Typeface.NORMAL);
    public static final Typeface LIGHT = Typeface.create("sans-serif-light", Typeface.NORMAL);

    public static float d(Context c) { return c.getResources().getDisplayMetrics().density; }
    public static int dp(Context c, float v) { return Math.round(v * d(c)); }

    public static GradientDrawable box(Context c, int fill, float radiusDp, int stroke, float strokeDp) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(fill);
        g.setCornerRadius(radiusDp * d(c));
        if (strokeDp > 0) g.setStroke(Math.max(1, Math.round(strokeDp * d(c))), stroke);
        return g;
    }

    public static TextView text(Context c, String s, float sp, int color, Typeface tf) {
        TextView t = new TextView(c);
        t.setText(s);
        t.setTextSize(sp);
        t.setTextColor(color);
        t.setTypeface(tf);
        t.setIncludeFontPadding(false);
        return t;
    }

    /** Small spaced capitals: section kickers. */
    public static TextView kicker(Context c, String s, int color) {
        TextView t = text(c, s, 10, color, MEDIUM);
        t.setLetterSpacing(0.18f);
        return t;
    }

    /** Hanko: the small red seal. */
    public static TextView hanko(Context c, String glyph, float sizeDp) {
        TextView t = text(c, glyph, sizeDp * 0.5f, ON_SHU, SERIF_BOLD);
        t.setGravity(Gravity.CENTER);
        t.setBackground(box(c, SHU, 3, 0, 0));
        t.setWidth(dp(c, sizeDp));
        t.setHeight(dp(c, sizeDp));
        return t;
    }

    public static void styleButton(Context c, TextView v, boolean primary) {
        v.setGravity(Gravity.CENTER);
        v.setTypeface(MEDIUM);
        v.setTextSize(13);
        v.setIncludeFontPadding(false);
        v.setPadding(dp(c, 14), dp(c, 10), dp(c, 14), dp(c, 10));
        v.setMinHeight(dp(c, 40));
        if (primary) {
            v.setTextColor(ON_SHU);
            v.setBackground(box(c, SHU, 3, 0, 0));
        } else {
            v.setTextColor(KINARI);
            v.setBackground(box(c, 0x00000000, 3, LINE, 1));
        }
    }

    public static TextView button(Context c, String s, boolean primary) {
        TextView v = new TextView(c);
        v.setText(s);
        styleButton(c, v, primary);
        return v;
    }

    /** Filter tag: hairline box, filled ink when selected. */
    public static void styleTag(Context c, TextView v, boolean on) {
        v.setGravity(Gravity.CENTER);
        v.setTextSize(12);
        v.setIncludeFontPadding(false);
        v.setTypeface(on ? MEDIUM : SANS);
        v.setPadding(dp(c, 12), dp(c, 8), dp(c, 12), dp(c, 8));
        v.setTextColor(on ? ON_SHU : NEZUMI);
        v.setBackground(on ? box(c, SHU, 3, 0, 0) : box(c, 0x00000000, 3, LINE, 1));
    }

    public static TextView tag(Context c, String s, boolean on) {
        TextView v = new TextView(c);
        v.setText(s);
        styleTag(c, v, on);
        return v;
    }

    /** Thin line slider with a round paper thumb. track==null gives a plain hairline with a vermilion fill. */
    public static void styleSeek(Context c, SeekBar s, int[] trackColors) {
        GradientDrawable bg;
        if (trackColors != null) {
            bg = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, trackColors);
            bg.setCornerRadius(2 * d(c));
        } else {
            bg = box(c, LINE, 2, 0, 0);
        }
        bg.setSize(1, dp(c, 4));
        Drawable layer1;
        if (trackColors != null) {
            GradientDrawable clear = box(c, 0x00000000, 2, 0, 0);
            clear.setSize(1, dp(c, 4));
            layer1 = clear;
        } else {
            GradientDrawable fill = box(c, SHU, 2, 0, 0);
            fill.setSize(1, dp(c, 4));
            layer1 = new ClipDrawable(fill, Gravity.LEFT, ClipDrawable.HORIZONTAL);
        }
        LayerDrawable ld = new LayerDrawable(new Drawable[]{bg, layer1});
        ld.setId(0, android.R.id.background);
        ld.setId(1, android.R.id.progress);
        s.setProgressDrawable(ld);
        GradientDrawable thumb = new GradientDrawable();
        thumb.setShape(GradientDrawable.OVAL);
        thumb.setColor(KINARI);
        thumb.setStroke(dp(c, 2), SUMI);
        thumb.setSize(dp(c, 20), dp(c, 20));
        s.setThumb(thumb);
        s.setThumbOffset(0);
        s.setPadding(dp(c, 10), 0, dp(c, 10), 0);
        s.setSplitTrack(false);
    }
}
