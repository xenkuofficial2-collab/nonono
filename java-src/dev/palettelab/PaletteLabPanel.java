package dev.palettelab;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/** Palette Lab: detect the shapes and colours in the editor, then explore palettes built around them. */
public class PaletteLabPanel extends ContextThemeWrapper implements PickerActivity.Callback {
    private final Activity host;
    private View rootView;
    public PaletteLabPanel(Activity host) { super(host, android.R.style.Theme_Material); this.host = host; }
    public Activity host() { return host; }

    private static final int REQ_SAVE = 1, REQ_PHOTO = 2, REQ_IMPORT = 3;
    private static final int P_DETECT = 0, P_DISCOVER = 1, P_EDITOR = 2, P_SAVED = 3;
    private static final int BG = Zen.SUMI, SURF = Zen.SUMI2, FIELD = Zen.SUMI3, TXT = Zen.KINARI, DIM = Zen.NEZUMI, LINE = Zen.LINE, SHU = Zen.SHU;
    private static final int MAX_SAVED = 200;
    private static final Charset UTF8 = Charset.forName("UTF-8");

    private final Handler ui = new Handler();
    private SharedPreferences prefs;
    private Runnable scanner, areaRequester;

    // state
    private String base = "#e53935";
    private List<PaletteCore.Palette> all = new ArrayList<PaletteCore.Palette>();
    private String mood = "All";
    private int size = 0, shown = 40, sel = 0, pv = 0;
    private List<String> cur = new ArrayList<String>(Arrays.asList("#e53935", "#fb8c00", "#fdd835", "#43a047", "#1e88e5"));
    private List<List<String>> saved = new ArrayList<List<String>>();
    private int genSeq = 0;
    private boolean packReady = false, setting = false;
    private final Map<String, List<PaletteCore.Palette>> cache = new LinkedHashMap<String, List<PaletteCore.Palette>>() {
        @Override protected boolean removeEldestEntry(Map.Entry<String, List<PaletteCore.Palette>> e) { return size() > 6; }
    };

    // scan state
    private Bitmap scanBmp;
    private Detector.Result scanRes;
    private int selRegion = -1;
    private int scanSeq = 0;

    // views
    private FrameLayout content;
    private View[] pages = new View[4];
    private LinearLayout[] tabs = new LinearLayout[4];
    private View[] tabMark = new View[4];
    private TextView[] tabKanji = new TextView[4], tabName = new TextView[4];
    private View baseSwatch, pickSwatch;
    private TextView pickHex, scanStatus, mapEmpty, shapesHint, useAsPalette;
    private EditText hexField;
    private ShapeMapView map;
    private LinearLayout shapeRow;
    private StripView shareBar;
    private LinearLayout moodRow, sizeRow;
    private TextView countText, moreBtn;
    private ListView discoverList, savedList;
    private RowAdapter discoverAdapter, savedAdapter;
    private LinearLayout swatchRow;
    private EditText editHex;
    private SeekBar sbL, sbC, sbH;
    private TextView starBtn, pvName;
    private PreviewView preview;
    private int page = 0;
    private byte[] pendingBytes;

    private float dp(float v) { return v * getResources().getDisplayMetrics().density; }
    private int dpi(float v) { return (int) (dp(v) + .5f); }

    // ================= entry points used by the dock =================

    public void setScanner(Runnable r) { scanner = r; }
    public void setAreaRequester(Runnable r) { areaRequester = r; }

    /** The canvas area you drew last time (fractions of the editor window), or null. */
    public float[] savedCrop() {
        String v = prefs == null ? null : prefs.getString("crop", null);
        if (v == null) return null;
        try {
            String[] p = v.split(",");
            float[] f = new float[4];
            for (int i = 0; i < 4; i++) f[i] = Float.parseFloat(p[i]);
            if (f[2] - f[0] < 0.05f || f[3] - f[1] < 0.05f) return null;
            return f;
        } catch (Throwable t) { return null; }
    }

    /** The preview could not be located (or you asked to set the area): draw a box around your canvas. */
    public void useFullFrame(final Bitmap full) {
        if (full == null) { scanStatus.setText("Could not read the editor. Try Photo instead."); return; }
        ++scanSeq;
        scanBmp = full;
        scanRes = null;
        selRegion = -1;
        mapEmpty.setVisibility(View.GONE);
        shapeRow.removeAllViews();
        shareBar.setColors(null, null);
        useAsPalette.setVisibility(View.GONE);
        shapesHint.setText("");
        scanStatus.setText("Drag a box around your canvas, then lift your finger. It is remembered.");
        map.setScan(full, null);
        map.setCropMode(true, new ShapeMapView.CropListener() {
            public void onCrop(int x0, int y0, int x1, int y1) {
                int W = full.getWidth(), H = full.getHeight();
                prefs.edit().putString("crop", (x0 / (float) W) + "," + (y0 / (float) H) + "," + (x1 / (float) W) + "," + (y1 / (float) H)).apply();
                map.setCropMode(false, null);
                try { useScan(Bitmap.createBitmap(full, x0, y0, Math.max(1, Math.min(W - x0, x1 - x0)), Math.max(1, Math.min(H - y0, y1 - y0))), "Editor (your area)"); }
                catch (Throwable t) { scanStatus.setText("That box did not work. Try again."); }
            }
        });
        showPage(P_DETECT);
    }

    public void scanStarted() {
        if (scanStatus != null) scanStatus.setText("Scanning the editor\u2026");
    }

    /** Receives the editor preview (or a photo). Detection runs off the UI thread. */
    public void useScan(final Bitmap b, final String label) {
        if (b == null) {
            if (scanStatus != null) scanStatus.setText("Could not read the editor. Try Photo instead.");
            return;
        }
        final int seq = ++scanSeq;
        new Thread(new Runnable() {
            public void run() {
                int w = b.getWidth(), h = b.getHeight();
                int[] px = new int[w * h];
                b.getPixels(px, 0, w, 0, 0, w, h);
                final Detector.Result r = Detector.run(px, w, h);
                Bitmap crop = b;
                if (r.cropW < w || r.cropH < h) {
                    try {
                        int x = Math.max(0, Math.min(w - 1, r.cropX)), y = Math.max(0, Math.min(h - 1, r.cropY));
                        crop = Bitmap.createBitmap(b, x, y, Math.max(1, Math.min(w - x, r.cropW)), Math.max(1, Math.min(h - y, r.cropH)));
                    } catch (Throwable t) { crop = b; }
                }
                final Bitmap shown = crop;
                ui.post(new Runnable() { public void run() { if (seq == scanSeq) applyScan(shown, r, label); } });
            }
        }).start();
    }

    /** Returns true if it consumed Back. */
    public boolean handleBack() {
        if (page == P_EDITOR || page == P_SAVED) { showPage(P_DISCOVER); return true; }
        if (page == P_DISCOVER) { showPage(P_DETECT); return true; }
        return false;
    }

    public View create() {
        prefs = getSharedPreferences("palettelab", MODE_PRIVATE);
        loadSaved();
        String sb = prefs.getString("base", null);
        if (sb != null && PaletteCore.validHex(sb)) base = sb;
        buildUi();
        applyBaseVisuals();
        showPage(P_DETECT);
        new Thread(new Runnable() {
            public void run() {
                try {
                    InputStream in = getAssets().open("palettes_pack.txt");
                    ByteArrayOutputStream bo = new ByteArrayOutputStream();
                    byte[] buf = new byte[16384]; int r;
                    while ((r = in.read(buf)) > 0) bo.write(buf, 0, r);
                    in.close();
                    PaletteCore.loadPack(new String(bo.toByteArray(), UTF8));
                } catch (Throwable t) { /* generated palettes still work without the pack */ }
                ui.post(new Runnable() { public void run() { packReady = true; requestGen(true, 0); } });
            }
        }).start();
        return rootView;
    }

    // ================= small builders =================

    private LinearLayout.LayoutParams lp(int w, int h, float weight, int l, int t, int r, int b) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(w, h, weight);
        p.setMargins(dpi(l), dpi(t), dpi(r), dpi(b));
        return p;
    }

    private TextView label(String t, int color, float sp) {
        return Zen.text(this, t, sp, color, Zen.SANS);
    }

    /** Section heading: kanji + spaced caps on the left, hairline running out to the right. */
    private View heading(String kanji, String english) {
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER_VERTICAL);
        TextView k = Zen.text(this, kanji, 13, SHU, Zen.SERIF_BOLD);
        row.addView(k);
        TextView e = Zen.kicker(this, english, DIM);
        e.setPadding(dpi(8), 0, dpi(10), 0);
        row.addView(e);
        View rule = new View(this);
        rule.setBackgroundColor(LINE);
        row.addView(rule, new LinearLayout.LayoutParams(0, Math.max(1, dpi(1) / 2 + 1), 1));
        return row;
    }

    private TextView title(String t) { return Zen.text(this, t, 24, TXT, Zen.SERIF); }

    private EditText hexInput(float sp) {
        EditText e = new EditText(this);
        e.setSingleLine(true);
        e.setTextColor(TXT);
        e.setTextSize(sp);
        e.setTypeface(Typeface.MONOSPACE);
        e.setHintTextColor(DIM);
        e.setBackground(Zen.box(this, SURF, 3, LINE, 1));
        e.setPadding(dpi(12), dpi(6), dpi(12), dpi(6));
        e.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS | InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS);
        return e;
    }

    private SeekBar seek(int max, int[] track) {
        SeekBar s = new SeekBar(this);
        s.setMax(max);
        Zen.styleSeek(this, s, track);
        return s;
    }

    private TextView btn(String t, boolean primary, View.OnClickListener l) {
        TextView v = Zen.button(this, t, primary);
        v.setOnClickListener(l);
        return v;
    }

    // ================= UI construction =================

    private void buildUi() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);
        content = new FrameLayout(this);
        root.addView(content, new LinearLayout.LayoutParams(-1, 0, 1));

        View rule = new View(this);
        rule.setBackgroundColor(LINE);
        root.addView(rule, new LinearLayout.LayoutParams(-1, Math.max(1, dpi(1) / 2 + 1)));

        // bottom navigation: kanji over the English name, a vermilion mark on the active one
        LinearLayout bar = new LinearLayout(this);
        bar.setBackgroundColor(SURF);
        String[] kanji = {"\u691C\u51FA", "\u63A2\u3059", "\u7DE8\u96C6", "\u4FDD\u5B58"};
        String[] names = {"DETECT", "DISCOVER", "EDITOR", "SAVED"};
        for (int i = 0; i < 4; i++) {
            final int idx = i;
            LinearLayout t = new LinearLayout(this);
            t.setOrientation(LinearLayout.VERTICAL);
            t.setGravity(Gravity.CENTER_HORIZONTAL);
            View mark = new View(this);
            t.addView(mark, new LinearLayout.LayoutParams(dpi(22), dpi(2)));
            TextView k = Zen.text(this, kanji[i], 15, DIM, Zen.SERIF_BOLD);
            k.setPadding(0, dpi(7), 0, dpi(3));
            t.addView(k);
            TextView n = Zen.kicker(this, names[i], DIM);
            n.setTextSize(8);
            n.setPadding(0, 0, 0, dpi(8));
            t.addView(n);
            t.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { showPage(idx); } });
            tabs[i] = t; tabMark[i] = mark; tabKanji[i] = k; tabName[i] = n;
            bar.addView(t, new LinearLayout.LayoutParams(0, -2, 1));
        }
        root.addView(bar, new LinearLayout.LayoutParams(-1, -2));

        pages[P_DETECT] = buildDetect();
        pages[P_DISCOVER] = buildDiscover();
        pages[P_EDITOR] = buildEditor();
        pages[P_SAVED] = buildSaved();
        for (View p : pages) content.addView(p, new FrameLayout.LayoutParams(-1, -1));
        rootView = root;
    }

    // ---------------- Detect ----------------
    private View buildDetect() {
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setBackgroundColor(BG);

        ScrollView sv = new ScrollView(this);
        sv.setVerticalScrollBarEnabled(false);
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setPadding(dpi(16), dpi(12), dpi(16), dpi(14));
        sv.addView(c);

        c.addView(title("Detect"));
        scanStatus = label("Reading your editor\u2026", DIM, 12);
        c.addView(scanStatus, lp(-2, -2, 0, 0, 3, 0, 10));

        LinearLayout acts = new LinearLayout(this);
        acts.addView(btn("\u30B9\u30AD\u30E3\u30F3  Scan editor", true, new View.OnClickListener() {
            public void onClick(View v) { if (scanner != null) scanner.run(); }
        }), lp(0, -2, 1, 0, 0, 8, 0));
        acts.addView(btn("Photo", false, new View.OnClickListener() {
            public void onClick(View v) {
                Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                i.addCategory(Intent.CATEGORY_OPENABLE); i.setType("image/*");
                PickerActivity.launch(host, i, REQ_PHOTO, PaletteLabPanel.this);
            }
        }), lp(dpi(84), -2, 0, 0, 0, 8, 0));
        acts.addView(btn("Area", false, new View.OnClickListener() {
            public void onClick(View v) { if (areaRequester != null) areaRequester.run(); }
        }), lp(dpi(72), -2, 0, 0, 0, 0, 0));
        c.addView(acts);

        FrameLayout mapBox = new FrameLayout(this);
        mapBox.setBackground(Zen.box(this, SURF, 3, LINE, 1));
        mapBox.setPadding(dpi(1), dpi(1), dpi(1), dpi(1));
        map = new ShapeMapView(this);
        map.setListener(new ShapeMapView.Listener() {
            public void onPick(int x, int y, int region) { pickAt(x, y, region); }
        });
        mapBox.addView(map, new FrameLayout.LayoutParams(-1, -2));
        mapEmpty = label("Nothing scanned yet.\nTap Scan editor, or choose a Photo.", DIM, 13);
        mapEmpty.setGravity(Gravity.CENTER);
        mapEmpty.setLineSpacing(0, 1.3f);
        mapBox.addView(mapEmpty, new FrameLayout.LayoutParams(-1, dpi(120)));
        c.addView(mapBox, lp(-1, -2, 0, 0, 12, 0, 0));
        c.addView(label("Tap the picture to pick any pixel. Numbered boxes are the shapes found. Area redraws the canvas box.", DIM, 11), lp(-2, -2, 0, 2, 6, 0, 0));

        c.addView(heading("\u5F62", "SHAPES"), lp(-1, -2, 0, 0, 18, 0, 10));
        HorizontalScrollView hs = new HorizontalScrollView(this);
        hs.setHorizontalScrollBarEnabled(false);
        shapeRow = new LinearLayout(this);
        hs.addView(shapeRow);
        c.addView(hs);
        shapesHint = label("", DIM, 12);
        c.addView(shapesHint, lp(-2, -2, 0, 0, 6, 0, 0));

        c.addView(heading("\u8272", "COLOUR SHARE"), lp(-1, -2, 0, 0, 18, 0, 10));
        shareBar = new StripView(this);
        shareBar.setOnTouchListener(new View.OnTouchListener() {
            public boolean onTouch(View v, MotionEvent e) {
                if (e.getAction() == MotionEvent.ACTION_UP) pickSwatchAt(e.getX() / Math.max(1f, v.getWidth()));
                return true;
            }
        });
        c.addView(shareBar, lp(-1, dpi(26), 0, 0, 0, 0, 0));
        useAsPalette = btn("Use these colours as a palette", false, new View.OnClickListener() {
            public void onClick(View v) { useSwatchesAsPalette(); }
        });
        c.addView(useAsPalette, lp(-1, -2, 0, 0, 10, 0, 0));

        page.addView(sv, new LinearLayout.LayoutParams(-1, 0, 1));

        // sticky bar: the colour you have picked and the way on to palettes
        View rule = new View(this);
        rule.setBackgroundColor(LINE);
        page.addView(rule, new LinearLayout.LayoutParams(-1, Math.max(1, dpi(1) / 2 + 1)));
        LinearLayout foot = new LinearLayout(this);
        foot.setGravity(Gravity.CENTER_VERTICAL);
        foot.setBackgroundColor(SURF);
        foot.setPadding(dpi(16), dpi(8), dpi(16), dpi(8));
        pickSwatch = new View(this);
        foot.addView(pickSwatch, lp(dpi(34), dpi(34), 0, 0, 0, 10, 0));
        LinearLayout ft = new LinearLayout(this);
        ft.setOrientation(LinearLayout.VERTICAL);
        ft.addView(Zen.kicker(this, "BASE COLOUR", DIM));
        pickHex = Zen.text(this, "", 15, TXT, Typeface.MONOSPACE);
        pickHex.setPadding(0, dpi(2), 0, 0);
        ft.addView(pickHex);
        foot.addView(ft, new LinearLayout.LayoutParams(0, -2, 1));
        foot.addView(btn("Find palettes  \u25B8", true, new View.OnClickListener() {
            public void onClick(View v) { showPage(P_DISCOVER); }
        }));
        page.addView(foot, new LinearLayout.LayoutParams(-1, -2));
        return page;
    }

    // ---------------- Discover ----------------
    private View buildDiscover() {
        LinearLayout h = new LinearLayout(this);
        h.setOrientation(LinearLayout.VERTICAL);
        h.setPadding(dpi(16), dpi(12), dpi(16), dpi(4));
        h.addView(title("Discover"));
        h.addView(label("Every palette below contains your exact colour.", DIM, 12), lp(-2, -2, 0, 0, 3, 0, 12));

        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER_VERTICAL);
        baseSwatch = new View(this);
        row.addView(baseSwatch, lp(dpi(44), dpi(44), 0, 0, 0, 10, 0));
        hexField = hexInput(17);
        hexField.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            public void onTextChanged(CharSequence s, int a, int b, int c) {}
            public void afterTextChanged(Editable e) {
                if (setting) return;
                String v = e.toString().trim();
                if (v.startsWith("#")) v = v.substring(1);
                if (v.length() == 6 || v.length() == 3) {
                    if (v.length() == 3) { StringBuilder sb = new StringBuilder(); for (char ch : v.toCharArray()) sb.append(ch).append(ch); v = sb.toString(); }
                    if (PaletteCore.validHex("#" + v)) setBase("#" + v, false);
                }
            }
        });
        row.addView(hexField, new LinearLayout.LayoutParams(0, dpi(44), 1));
        h.addView(row);

        final SeekBar hue = seek(360, new int[]{0xFFFF3B30, 0xFFFFCC00, 0xFF34C759, 0xFF00C7BE, 0xFF007AFF, 0xFFAF52DE, 0xFFFF2D55});
        final SeekBar sat = seek(100, null), val = seek(100, null);
        SeekBar.OnSeekBarChangeListener ql = new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
            public void onProgressChanged(SeekBar s, int p, boolean user) {
                if (!user) return;
                int c = Color.HSVToColor(new float[]{hue.getProgress(), sat.getProgress() / 100f, val.getProgress() / 100f});
                setBase(String.format("#%06x", c & 0xFFFFFF), true);
            }
        };
        hue.setOnSeekBarChangeListener(ql); sat.setOnSeekBarChangeListener(ql); val.setOnSeekBarChangeListener(ql);
        sat.setProgress(75); val.setProgress(90);
        h.addView(sliderRow("HUE", hue), lp(-1, -2, 0, 0, 10, 0, 0));
        h.addView(sliderRow("SAT", sat), lp(-1, -2, 0, 0, 0, 0, 0));
        h.addView(sliderRow("VAL", val), lp(-1, -2, 0, 0, 0, 0, 0));

        HorizontalScrollView ms = new HorizontalScrollView(this);
        ms.setHorizontalScrollBarEnabled(false);
        moodRow = new LinearLayout(this);
        ms.addView(moodRow);
        h.addView(ms, lp(-1, -2, 0, 0, 14, 0, 0));
        sizeRow = new LinearLayout(this);
        h.addView(sizeRow, lp(-1, -2, 0, 0, 6, 0, 0));
        countText = label("", DIM, 11);
        h.addView(countText, lp(-2, -2, 0, 0, 12, 0, 8));

        discoverList = new ListView(this);
        discoverList.setDivider(null);
        discoverList.setBackgroundColor(BG);
        discoverList.setVerticalScrollBarEnabled(false);
        discoverList.addHeaderView(h, null, false);
        moreBtn = btn("Show more", false, new View.OnClickListener() { public void onClick(View v) { shown += 60; refreshDiscover(); } });
        FrameLayout foot = new FrameLayout(this);
        foot.setPadding(dpi(16), dpi(8), dpi(16), dpi(16));
        foot.addView(moreBtn);
        discoverList.addFooterView(foot, null, false);
        discoverAdapter = new RowAdapter();
        discoverList.setAdapter(discoverAdapter);
        discoverList.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() {
            public void onItemClick(android.widget.AdapterView<?> p, View v, int pos, long id) {
                int i = pos - discoverList.getHeaderViewsCount();
                if (i >= 0 && i < discoverAdapter.rows.size()) { openInEditor(Arrays.asList(discoverAdapter.rows.get(i).cols)); }
            }
        });
        drawChips();
        return discoverList;
    }

    private View sliderRow(String name, SeekBar s) {
        LinearLayout r = new LinearLayout(this);
        r.setGravity(Gravity.CENTER_VERTICAL);
        TextView k = Zen.kicker(this, name, DIM);
        k.setTextSize(9);
        r.addView(k, new LinearLayout.LayoutParams(dpi(30), -2));
        r.addView(s, new LinearLayout.LayoutParams(0, dpi(30), 1));
        return r;
    }

    // ---------------- Editor ----------------
    private View buildEditor() {
        ScrollView sv = new ScrollView(this);
        sv.setBackgroundColor(BG);
        sv.setVerticalScrollBarEnabled(false);
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setPadding(dpi(16), dpi(12), dpi(16), dpi(24));
        sv.addView(c);
        c.addView(title("Editor"));
        swatchRow = new LinearLayout(this);
        c.addView(swatchRow, lp(-1, dpi(76), 0, 0, 12, 0, 10));

        LinearLayout acts = new LinearLayout(this);
        acts.addView(btn("\u25C0", false, new View.OnClickListener() {
            public void onClick(View v) { if (sel > 0) { String t = cur.get(sel - 1); cur.set(sel - 1, cur.get(sel)); cur.set(sel, t); sel--; drawEditor(); } }
        }), lp(dpi(52), -2, 0, 0, 0, 8, 0));
        acts.addView(btn("\u25B6", false, new View.OnClickListener() {
            public void onClick(View v) { if (sel < cur.size() - 1) { String t = cur.get(sel + 1); cur.set(sel + 1, cur.get(sel)); cur.set(sel, t); sel++; drawEditor(); } }
        }), lp(dpi(52), -2, 0, 0, 0, 8, 0));
        starBtn = btn("\u2606 Save", false, new View.OnClickListener() { public void onClick(View v) { toggleSaved(); } });
        acts.addView(starBtn, lp(0, -2, 1, 0, 0, 0, 0));
        c.addView(acts);

        editHex = hexInput(16);
        editHex.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int d) {}
            public void onTextChanged(CharSequence s, int a, int b, int d) {}
            public void afterTextChanged(Editable e) {
                if (setting) return;
                String v = e.toString().trim();
                if (PaletteCore.validHex(v)) { cur.set(sel, v.toLowerCase()); drawEditorLight(); }
            }
        });
        c.addView(editHex, lp(-1, dpi(44), 0, 0, 12, 0, 4));
        sbL = seek(1000, null); sbC = seek(1000, null); sbH = seek(1000, null);
        c.addView(sliderRow("LIGHT", sbL));
        c.addView(sliderRow("CHROMA", sbC));
        c.addView(sliderRow("HUE", sbH));
        SeekBar.OnSeekBarChangeListener l = new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
            public void onProgressChanged(SeekBar s, int p, boolean user) {
                if (!user) return;
                double L = .05 + .93 * sbL.getProgress() / 1000.0, C = .37 * sbC.getProgress() / 1000.0, H = 360.0 * sbH.getProgress() / 1000.0;
                cur.set(sel, PaletteCore.r2h(PaletteCore.l2r(L, C, H)));
                drawEditorLight();
            }
        };
        sbL.setOnSeekBarChangeListener(l); sbC.setOnSeekBarChangeListener(l); sbH.setOnSeekBarChangeListener(l);

        c.addView(heading("\u898B\u672C", "PREVIEW"), lp(-1, -2, 0, 0, 18, 0, 10));
        preview = new PreviewView(this);
        c.addView(preview, lp(-1, dpi(170), 0, 0, 0, 0, 0));
        LinearLayout pr = new LinearLayout(this);
        pr.setGravity(Gravity.CENTER_VERTICAL);
        pr.addView(btn("\u25C0", false, new View.OnClickListener() { public void onClick(View v) { pv = (pv + PreviewView.COUNT - 1) % PreviewView.COUNT; drawEditorLight(); } }), lp(dpi(52), -2, 0, 0, 0, 8, 0));
        pvName = label("", DIM, 12); pvName.setGravity(Gravity.CENTER);
        pr.addView(pvName, new LinearLayout.LayoutParams(0, -2, 1));
        pr.addView(btn("\u25B6", false, new View.OnClickListener() { public void onClick(View v) { pv = (pv + 1) % PreviewView.COUNT; drawEditorLight(); } }), lp(dpi(52), -2, 0, 8, 0, 0, 0));
        c.addView(pr, lp(-1, -2, 0, 0, 8, 0, 0));

        c.addView(heading("\u66F8\u51FA", "EXPORT"), lp(-1, -2, 0, 0, 18, 0, 10));
        LinearLayout e1 = new LinearLayout(this), e2 = new LinearLayout(this);
        e1.addView(btn("HEX", false, new View.OnClickListener() { public void onClick(View v) { copy(PaletteCore.exportHex(cur)); } }), lp(0, -2, 1, 0, 0, 6, 0));
        e1.addView(btn("CSS", false, new View.OnClickListener() { public void onClick(View v) { copy(PaletteCore.exportCss(cur)); } }), lp(0, -2, 1, 0, 0, 6, 0));
        e1.addView(btn("After Effects", false, new View.OnClickListener() { public void onClick(View v) { copy(PaletteCore.exportAeScript(cur)); } }), lp(0, -2, 1.5f, 0, 0, 0, 0));
        e2.addView(btn("Save .ase", false, new View.OnClickListener() { public void onClick(View v) { saveFile("application/octet-stream", "palette.ase", PaletteCore.exportAse(cur)); } }), lp(0, -2, 1, 0, 0, 6, 0));
        e2.addView(btn("Save PNG", false, new View.OnClickListener() { public void onClick(View v) { saveFile("image/png", "palette.png", pngBytes()); } }), lp(0, -2, 1, 0, 0, 0, 0));
        c.addView(e1, lp(-1, -2, 0, 0, 0, 0, 6));
        c.addView(e2);
        return sv;
    }

    // ---------------- Saved ----------------
    private View buildSaved() {
        LinearLayout h = new LinearLayout(this);
        h.setOrientation(LinearLayout.VERTICAL);
        h.setPadding(dpi(16), dpi(12), dpi(16), dpi(8));
        h.addView(title("Saved"));
        h.addView(label("Tap to open. Long-press to delete. Up to " + MAX_SAVED + ".", DIM, 12), lp(-2, -2, 0, 0, 3, 0, 12));
        LinearLayout r = new LinearLayout(this);
        r.addView(btn("Export JSON", false, new View.OnClickListener() {
            public void onClick(View v) { saveFile("application/json", "saved-palettes.json", savedJson().getBytes(UTF8)); }
        }), lp(0, -2, 1, 0, 0, 6, 0));
        r.addView(btn("Import JSON", false, new View.OnClickListener() {
            public void onClick(View v) {
                Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                i.addCategory(Intent.CATEGORY_OPENABLE); i.setType("*/*");
                PickerActivity.launch(host, i, REQ_IMPORT, PaletteLabPanel.this);
            }
        }), lp(0, -2, 1, 0, 0, 6, 0));
        r.addView(btn("About", false, new View.OnClickListener() { public void onClick(View v) { showAbout(); } }), lp(0, -2, 1, 0, 0, 0, 0));
        h.addView(r);
        savedList = new ListView(this);
        savedList.setDivider(null);
        savedList.setBackgroundColor(BG);
        savedList.setVerticalScrollBarEnabled(false);
        savedList.addHeaderView(h, null, false);
        savedAdapter = new RowAdapter();
        savedList.setAdapter(savedAdapter);
        savedList.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() {
            public void onItemClick(android.widget.AdapterView<?> p, View v, int pos, long id) {
                int i = pos - savedList.getHeaderViewsCount();
                if (i >= 0 && i < saved.size()) openInEditor(saved.get(i));
            }
        });
        savedList.setOnItemLongClickListener(new android.widget.AdapterView.OnItemLongClickListener() {
            public boolean onItemLongClick(android.widget.AdapterView<?> p, View v, int pos, long id) {
                final int i = pos - savedList.getHeaderViewsCount();
                if (i < 0 || i >= saved.size()) return true;
                new AlertDialog.Builder(PaletteLabPanel.this).setMessage("Delete this palette?")
                    .setNegativeButton("Cancel", null)
                    .setPositiveButton("Delete", new android.content.DialogInterface.OnClickListener() {
                        public void onClick(android.content.DialogInterface d, int w) { saved.remove(i); persistSaved(); refreshSaved(); drawEditorLight(); }
                    }).show();
                return true;
            }
        });
        return savedList;
    }

    // ================= pages / state =================
    private void showPage(int i) {
        page = i;
        for (int k = 0; k < 4; k++) {
            boolean on = k == i;
            pages[k].setVisibility(on ? View.VISIBLE : View.GONE);
            tabKanji[k].setTextColor(on ? TXT : DIM);
            tabName[k].setTextColor(on ? TXT : DIM);
            tabMark[k].setBackgroundColor(on ? SHU : 0);
        }
        if (i == P_EDITOR) drawEditor();
        if (i == P_SAVED) refreshSaved();
    }

    private void openInEditor(List<String> cols) {
        cur = new ArrayList<String>(cols);
        sel = 0;
        showPage(P_EDITOR);
    }

    private void swatchBg(View v, int color) {
        if (v != null) v.setBackground(Zen.box(this, color, 3, LINE, 1));
    }

    private void applyBaseVisuals() {
        int c;
        try { c = Color.parseColor(base); } catch (Exception e) { c = 0xFFE53935; }
        swatchBg(baseSwatch, c);
        swatchBg(pickSwatch, c);
        if (pickHex != null) pickHex.setText(base.toUpperCase());
        if (hexField != null && !hexField.hasFocus()) { setting = true; hexField.setText(base.toUpperCase()); setting = false; }
        drawChips();
    }

    /** Typing and sliding stay responsive: palette generation is debounced and runs off the UI thread. */
    private void setBase(String h, boolean fromSlider) {
        if (!PaletteCore.validHex(h)) return;
        String nb = h.toLowerCase();
        if (nb.equals(base) && !all.isEmpty()) return;
        base = nb;
        prefs.edit().putString("base", base).apply();
        applyBaseVisuals();
        requestGen(true, 120);
    }

    private void requestGen(final boolean resetCurrent, long delayMs) {
        if (!packReady) return;
        final int seq = ++genSeq;
        final String b = base;
        ui.postDelayed(new Runnable() {
            public void run() {
                if (seq != genSeq) return;
                List<PaletteCore.Palette> hit = cache.get(b);
                if (hit != null) { applyGen(hit, resetCurrent); return; }
                new Thread(new Runnable() {
                    public void run() {
                        final List<PaletteCore.Palette> res = PaletteCore.gen(b);
                        ui.post(new Runnable() {
                            public void run() {
                                cache.put(b, res);
                                if (seq == genSeq) applyGen(res, resetCurrent);
                            }
                        });
                    }
                }).start();
            }
        }, delayMs);
    }

    private void applyGen(List<PaletteCore.Palette> res, boolean resetCurrent) {
        all = res;
        shown = 40;
        if (resetCurrent && !res.isEmpty()) { cur = new ArrayList<String>(Arrays.asList(res.get(0).cols)); sel = 0; }
        refreshDiscover();
        if (page == P_EDITOR) drawEditor();
    }

    private List<PaletteCore.Palette> filtered() {
        List<PaletteCore.Palette> out = new ArrayList<PaletteCore.Palette>();
        for (PaletteCore.Palette p : all) {
            if (size != 0 && p.n != size) continue;
            if (mood.equals("All") || (mood.equals("Easy to read") ? p.readable : p.mood.equals(mood))) out.add(p);
        }
        return out;
    }

    private void refreshDiscover() {
        List<PaletteCore.Palette> f = filtered();
        countText.setText(f.size() + " palettes, closest to your colour first");
        List<Row> rows = new ArrayList<Row>();
        for (int i = 0; i < Math.min(shown, f.size()); i++) rows.add(new Row(f.get(i).name, f.get(i).cols));
        discoverAdapter.rows = rows;
        discoverAdapter.notifyDataSetChanged();
        moreBtn.setVisibility(f.size() > shown ? View.VISIBLE : View.GONE);
    }

    private void drawChips() {
        if (moodRow == null) return;
        moodRow.removeAllViews(); sizeRow.removeAllViews();
        for (final String m : PaletteCore.MOODS) {
            moodRow.addView(Zen.tag(this, m, m.equals(mood)), lp(-2, -2, 0, 0, 0, 6, 0));
            final View added = moodRow.getChildAt(moodRow.getChildCount() - 1);
            added.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) { mood = m; shown = 40; drawChips(); refreshDiscover(); }
            });
        }
        int[] sizes = {0, 4, 5, 6};
        for (final int s : sizes) {
            TextView t = Zen.tag(this, s == 0 ? "Any size" : s + " colours", s == size);
            t.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) { size = s; shown = 40; drawChips(); refreshDiscover(); }
            });
            sizeRow.addView(t, lp(-2, -2, 0, 0, 0, 6, 0));
        }
    }

    // ================= scan results =================
    private static String hex6(int rgb) { return String.format("#%06x", rgb & 0xFFFFFF); }

    private void applyScan(Bitmap b, Detector.Result r, String label) {
        scanBmp = b;
        scanRes = r;
        selRegion = -1;
        map.setCropMode(false, null);
        map.setScan(b, r);
        mapEmpty.setVisibility(View.GONE);
        scanStatus.setText(label + "  \u00b7  " + r.regions.size() + (r.regions.size() == 1 ? " shape" : " shapes") + " found");

        shapeRow.removeAllViews();
        for (int i = 0; i < r.regions.size(); i++) shapeRow.addView(shapeCard(i, r.regions.get(i)));
        shapesHint.setText(r.regions.isEmpty() ? "No clear shapes. This looks like one flat colour or a very busy picture." : "Tap a shape to use its colour.");

        String[] cols = new String[r.swatches.size()];
        float[] w = new float[cols.length];
        for (int i = 0; i < cols.length; i++) { cols[i] = hex6(r.swatches.get(i).color); w[i] = r.swatches.get(i).share; }
        shareBar.setColors(cols, w);
        useAsPalette.setVisibility(cols.length >= 2 ? View.VISIBLE : View.GONE);
        showPage(P_DETECT);
    }

    private View shapeCard(final int idx, Detector.Region r) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setTag(idx);
        boolean on = idx == selRegion;
        card.setBackground(Zen.box(this, SURF, 3, on ? SHU : LINE, on ? 2 : 1));
        card.setPadding(dpi(5), dpi(5), dpi(5), dpi(6));
        View sw = new View(this);
        sw.setBackground(Zen.box(this, 0xFF000000 | r.color, 2, 0, 0));
        card.addView(sw, new LinearLayout.LayoutParams(dpi(68), dpi(38)));
        TextView t1 = Zen.text(this, String.format("%02d  %s", r.id, r.flat ? "solid" : "mixed"), 10, TXT, Zen.MEDIUM);
        t1.setPadding(0, dpi(5), 0, 0);
        card.addView(t1);
        TextView t2 = Zen.text(this, hex6(r.color).toUpperCase() + "  " + Math.max(1, Math.round(r.area * 100)) + "%", 9, DIM, Typeface.MONOSPACE);
        t2.setPadding(0, dpi(2), 0, 0);
        card.addView(t2);
        card.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { selectRegion(idx); } });
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-2, -2);
        p.rightMargin = dpi(8);
        card.setLayoutParams(p);
        return card;
    }

    private void markCards() {
        for (int i = 0; i < shapeRow.getChildCount(); i++) {
            View c = shapeRow.getChildAt(i);
            boolean on = i == selRegion;
            c.setBackground(Zen.box(this, SURF, 3, on ? SHU : LINE, on ? 2 : 1));
        }
    }

    private void selectRegion(int idx) {
        if (scanRes == null || idx < 0 || idx >= scanRes.regions.size()) return;
        selRegion = idx;
        int color = scanRes.regions.get(idx).color;
        map.setSelected(idx);
        map.setPicked(-1, -1, color);
        markCards();
        setBase(hex6(color), false);
    }

    /** Tap on the picture: eyedropper (5x5 average, like the web version), and highlight the shape under it. */
    private void pickAt(int x, int y, int region) {
        if (scanBmp == null) return;
        int x0 = Math.max(0, Math.min(scanBmp.getWidth() - 5, x - 2)), y0 = Math.max(0, Math.min(scanBmp.getHeight() - 5, y - 2));
        int bw = Math.min(5, scanBmp.getWidth()), bh = Math.min(5, scanBmp.getHeight());
        int[] px = new int[bw * bh];
        scanBmp.getPixels(px, 0, bw, x0, y0, bw, bh);
        int r = 0, g = 0, b = 0;
        for (int c : px) { r += Color.red(c); g += Color.green(c); b += Color.blue(c); }
        int n = px.length;
        int color = (Math.round(r / (float) n) << 16) | (Math.round(g / (float) n) << 8) | Math.round(b / (float) n);
        selRegion = region;
        map.setSelected(region);
        map.setPicked(x, y, color);
        markCards();
        setBase(hex6(color), false);
    }

    private void pickSwatchAt(float frac) {
        if (scanRes == null || scanRes.swatches.isEmpty()) return;
        float acc = 0, total = 0;
        for (Detector.Swatch s : scanRes.swatches) total += s.share;
        for (Detector.Swatch s : scanRes.swatches) {
            acc += s.share / total;
            if (frac <= acc) { map.setPicked(-1, -1, s.color); setBase(hex6(s.color), false); return; }
        }
    }

    private void useSwatchesAsPalette() {
        if (scanRes == null || scanRes.swatches.isEmpty()) return;
        List<String> cols = new ArrayList<String>();
        for (Detector.Swatch s : scanRes.swatches) { if (cols.size() < 6) cols.add(hex6(s.color)); }
        openInEditor(cols);
    }

    // ================= editor page =================
    private void drawEditor() {
        if (sel >= cur.size()) sel = cur.size() - 1;
        swatchRow.removeAllViews();
        for (int i = 0; i < cur.size(); i++) {
            final int idx = i;
            TextView t = new TextView(this);
            String hex = cur.get(i);
            t.setText(String.valueOf(i + 1));
            t.setGravity(Gravity.CENTER);
            t.setTextSize(13);
            t.setTypeface(Zen.SERIF);
            t.setTextColor(PaletteCore.inkIsBlack(hex) ? Color.BLACK : Color.WHITE);
            t.setBackground(swatchDrawable(hex, i == sel));
            t.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { sel = idx; drawEditor(); } });
            swatchRow.addView(t, lp(0, -1, 1, 2, 0, 2, 0));
        }
        syncControls();
        drawEditorLight();
    }

    private GradientDrawable swatchDrawable(String hex, boolean on) {
        GradientDrawable g = Zen.box(this, Color.parseColor(hex), 3, on ? TXT : LINE, on ? 2.5f : 1);
        return g;
    }

    private void syncControls() {
        double[] lch = PaletteCore.r2l(PaletteCore.h2r(cur.get(sel)));
        setting = true;
        sbL.setProgress((int) Math.round(Math.max(0, Math.min(1, (lch[0] - .05) / .93)) * 1000));
        sbC.setProgress((int) Math.round(Math.max(0, Math.min(1, lch[1] / .37)) * 1000));
        sbH.setProgress((int) Math.round(lch[2] / 360.0 * 1000));
        editHex.setText(cur.get(sel).toUpperCase());
        setting = false;
    }

    /** Cheap refresh used while dragging a slider: only the swatch, preview and labels change. */
    private void drawEditorLight() {
        if (swatchRow == null) return;
        if (sel < swatchRow.getChildCount()) {
            TextView t = (TextView) swatchRow.getChildAt(sel);
            t.setBackground(swatchDrawable(cur.get(sel), true));
            t.setTextColor(PaletteCore.inkIsBlack(cur.get(sel)) ? Color.BLACK : Color.WHITE);
        }
        if (!editHex.hasFocus()) { setting = true; editHex.setText(cur.get(sel).toUpperCase()); setting = false; }
        preview.set(cur, pv);
        pvName.setText(PreviewView.NAMES[pv]);
        starBtn.setText(isSaved() ? "\u2605 Saved" : "\u2606 Save");
    }

    private boolean isSaved() {
        for (List<String> s : saved) if (s.equals(cur)) return true;
        return false;
    }

    private void toggleSaved() {
        for (int i = 0; i < saved.size(); i++) if (saved.get(i).equals(cur)) { saved.remove(i); persistSaved(); drawEditorLight(); return; }
        saved.add(0, new ArrayList<String>(cur));
        while (saved.size() > MAX_SAVED) saved.remove(saved.size() - 1);
        persistSaved();
        drawEditorLight();
    }

    private void refreshSaved() {
        List<Row> rows = new ArrayList<Row>();
        for (List<String> s : saved) rows.add(new Row(s.size() + " colours", s.toArray(new String[0])));
        savedAdapter.rows = rows;
        savedAdapter.notifyDataSetChanged();
    }

    // ================= persistence =================
    private String savedJson() {
        JSONArray a = new JSONArray();
        for (List<String> s : saved) { JSONArray b = new JSONArray(); for (String h : s) b.put(h); a.put(b); }
        return a.toString();
    }

    private void persistSaved() { prefs.edit().putString("saved", savedJson()).apply(); }

    private void loadSaved() {
        saved.clear();
        mergeSaved(prefs.getString("saved", "[]"), false);
    }

    /** Import validates every entry: array of arrays of #rrggbb strings. */
    private boolean mergeSaved(String json, boolean prepend) {
        try {
            JSONArray a = new JSONArray(json);
            List<List<String>> in = new ArrayList<List<String>>();
            for (int i = 0; i < a.length(); i++) {
                JSONArray b = a.optJSONArray(i);
                if (b == null || b.length() == 0) continue;
                List<String> one = new ArrayList<String>();
                boolean ok = true;
                for (int j = 0; j < b.length(); j++) {
                    String h = b.optString(j, "");
                    if (!PaletteCore.validHex(h)) { ok = false; break; }
                    one.add(h.toLowerCase());
                }
                if (ok) in.add(one);
            }
            if (prepend) { in.addAll(saved); saved = in; } else saved.addAll(in);
            while (saved.size() > MAX_SAVED) saved.remove(saved.size() - 1);
            return true;
        } catch (Exception e) { return false; }
    }

    // ================= files / clipboard / photo =================
    private void copy(String text) {
        ClipboardManager cm = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        cm.setPrimaryClip(ClipData.newPlainText("palette", text));
        Toast.makeText(this, "Copied", Toast.LENGTH_SHORT).show();
    }

    private void saveFile(String mime, String name, byte[] data) {
        pendingBytes = data;
        Intent i = new Intent(Intent.ACTION_CREATE_DOCUMENT);
        i.addCategory(Intent.CATEGORY_OPENABLE); i.setType(mime); i.putExtra(Intent.EXTRA_TITLE, name);
        PickerActivity.launch(host, i, REQ_SAVE, PaletteLabPanel.this);
    }

    private byte[] pngBytes() {
        int n = cur.size();
        Bitmap bm = Bitmap.createBitmap(n * 240, 240, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(bm);
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        p.setTextSize(22); p.setTypeface(Typeface.DEFAULT_BOLD);
        for (int i = 0; i < n; i++) {
            String hex = cur.get(i);
            p.setColor(Color.parseColor(hex));
            c.drawRect(i * 240, 0, i * 240 + 240, 240, p);
            p.setColor(PaletteCore.inkIsBlack(hex) ? Color.BLACK : Color.WHITE);
            c.drawText(hex.toUpperCase(), i * 240 + 16, 222, p);
        }
        ByteArrayOutputStream bo = new ByteArrayOutputStream();
        bm.compress(Bitmap.CompressFormat.PNG, 100, bo);
        return bo.toByteArray();
    }

    public void onResult(int req, int res, Intent data) {
        if (res != Activity.RESULT_OK || data == null || data.getData() == null) return;
        Uri u = data.getData();
        try {
            if (req == REQ_SAVE && pendingBytes != null) {
                OutputStream o = getContentResolver().openOutputStream(u);
                o.write(pendingBytes); o.close(); pendingBytes = null;
                Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show();
            } else if (req == REQ_PHOTO) {
                loadPhoto(u);
            } else if (req == REQ_IMPORT) {
                InputStream in = getContentResolver().openInputStream(u);
                ByteArrayOutputStream bo = new ByteArrayOutputStream();
                byte[] buf = new byte[8192]; int r;
                while ((r = in.read(buf)) > 0) bo.write(buf, 0, r);
                in.close();
                boolean ok = mergeSaved(new String(bo.toByteArray(), UTF8), true);
                if (ok) { persistSaved(); refreshSaved(); }
                Toast.makeText(this, ok ? "Imported" : "Not a valid file", Toast.LENGTH_SHORT).show();
            }
        } catch (Throwable t) {
            Toast.makeText(this, "That didn't work: " + t.getClass().getSimpleName(), Toast.LENGTH_LONG).show();
        }
    }

    private void loadPhoto(Uri u) throws Exception {
        BitmapFactory.Options o = new BitmapFactory.Options();
        o.inJustDecodeBounds = true;
        InputStream in = getContentResolver().openInputStream(u);
        BitmapFactory.decodeStream(in, null, o); in.close();
        int s = 1;
        while (o.outWidth / s > 1200 || o.outHeight / s > 1200) s *= 2;
        o = new BitmapFactory.Options(); o.inSampleSize = s;
        in = getContentResolver().openInputStream(u);
        Bitmap bmp = BitmapFactory.decodeStream(in, null, o); in.close();
        if (bmp == null) throw new Exception("decode");
        showPage(P_DETECT);
        useScan(bmp, "Photo");
    }

    private void showAbout() {
        String t = "Palette Lab detects the shapes and colours in your editor preview, then builds palettes from one colour using OKLCH colour math.\n\n"
            + "Published palettes included:\n"
            + "\u2022 Wada Sanzo colour combinations, via mattdesl/dictionary-of-colour-combinations (MIT)\n"
            + "\u2022 MetBrewer (CC0)\n"
            + "\u2022 ColorBrewer (Apache-2.0)\n"
            + "\u2022 brand-colors (MIT)\n"
            + "\u2022 Tinted Theming schemes (MIT)\n\n"
            + "Brand colors belong to their owners; no company is affiliated.";
        new AlertDialog.Builder(this).setTitle("About & credits").setMessage(t).setPositiveButton("OK", null).show();
    }

    // ================= list rows =================
    private static class Row {
        final String name; final String[] cols;
        Row(String n, String[] c) { name = n; cols = c; }
    }

    private class RowAdapter extends BaseAdapter {
        List<Row> rows = new ArrayList<Row>();
        public int getCount() { return rows.size(); }
        public Object getItem(int i) { return rows.get(i); }
        public long getItemId(int i) { return i; }
        public View getView(int i, View v, ViewGroup parent) {
            LinearLayout box; StripView sv; TextView tv;
            if (v == null) {
                box = new LinearLayout(PaletteLabPanel.this);
                box.setOrientation(LinearLayout.VERTICAL);
                box.setPadding(dpi(16), dpi(6), dpi(16), dpi(6));
                sv = new StripView(PaletteLabPanel.this);
                box.addView(sv, new LinearLayout.LayoutParams(-1, dpi(46)));
                tv = Zen.text(PaletteLabPanel.this, "", 10, DIM, Zen.SANS);
                box.addView(tv, lp(-2, -2, 0, 1, 4, 0, 0));
                box.setTag(new Object[]{sv, tv});
            } else {
                box = (LinearLayout) v;
            }
            Object[] tag = (Object[]) box.getTag();
            sv = (StripView) tag[0]; tv = (TextView) tag[1];
            Row r = rows.get(i);
            sv.setColors(r.cols);
            tv.setText(r.name);
            return box;
        }
    }
}
