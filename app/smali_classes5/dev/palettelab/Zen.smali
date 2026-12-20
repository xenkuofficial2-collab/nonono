.class public final Ldev/palettelab/Zen;
.super Ljava/lang/Object;
.source "Zen.java"


# static fields
.field public static final KINARI:I = -0x101624

.field public static final LIGHT:Landroid/graphics/Typeface;

.field public static final LINE:I = -0xc4c7cd

.field public static final MEDIUM:Landroid/graphics/Typeface;

.field public static final NEZUMI:I = -0x717682

.field public static final ON_SHU:I = -0x40a16

.field public static final SANS:Landroid/graphics/Typeface;

.field public static final SERIF:Landroid/graphics/Typeface;

.field public static final SERIF_BOLD:Landroid/graphics/Typeface;

.field public static final SHU:I = -0x27bcd6

.field public static final SUMI:I = -0xebebed

.field public static final SUMI2:I = -0xe3e4e7

.field public static final SUMI3:I = -0xd6d8dc


# direct methods
.method static constructor <clinit>()V
    .registers 3

    .prologue
    const/4 v2, 0x0

    .line 29
    const-string v0, "serif"

    invoke-static {v0, v2}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v0

    sput-object v0, Ldev/palettelab/Zen;->SERIF:Landroid/graphics/Typeface;

    .line 30
    const-string v0, "serif"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v0

    sput-object v0, Ldev/palettelab/Zen;->SERIF_BOLD:Landroid/graphics/Typeface;

    .line 31
    const-string v0, "sans-serif"

    invoke-static {v0, v2}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v0

    sput-object v0, Ldev/palettelab/Zen;->SANS:Landroid/graphics/Typeface;

    .line 32
    const-string v0, "sans-serif-medium"

    invoke-static {v0, v2}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v0

    sput-object v0, Ldev/palettelab/Zen;->MEDIUM:Landroid/graphics/Typeface;

    .line 33
    const-string v0, "sans-serif-light"

    invoke-static {v0, v2}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v0

    sput-object v0, Ldev/palettelab/Zen;->LIGHT:Landroid/graphics/Typeface;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .prologue
    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;
    .registers 8

    .prologue
    .line 39
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 40
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 41
    invoke-static {p0}, Ldev/palettelab/Zen;->d(Landroid/content/Context;)F

    move-result v1

    mul-float/2addr v1, p2

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 42
    const/4 v1, 0x0

    cmpl-float v1, p4, v1

    if-lez v1, :cond_26

    const/4 v1, 0x1

    invoke-static {p0}, Ldev/palettelab/Zen;->d(Landroid/content/Context;)F

    move-result v2

    mul-float/2addr v2, p4

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-virtual {v0, v1, p3}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 43
    :cond_26
    return-object v0
.end method

.method public static button(Landroid/content/Context;Ljava/lang/String;Z)Landroid/widget/TextView;
    .registers 4

    .prologue
    .line 90
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 91
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 92
    invoke-static {p0, v0, p2}, Ldev/palettelab/Zen;->styleButton(Landroid/content/Context;Landroid/widget/TextView;Z)V

    .line 93
    return-object v0
.end method

.method public static d(Landroid/content/Context;)F
    .registers 2

    .prologue
    .line 35
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    return v0
.end method

.method public static dp(Landroid/content/Context;F)I
    .registers 3

    .prologue
    .line 36
    invoke-static {p0}, Ldev/palettelab/Zen;->d(Landroid/content/Context;)F

    move-result v0

    mul-float/2addr v0, p1

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    return v0
.end method

.method public static hanko(Landroid/content/Context;Ljava/lang/String;F)Landroid/widget/TextView;
    .registers 8

    .prologue
    .line 65
    const/high16 v0, 0x3f000000    # 0.5f

    mul-float/2addr v0, p2

    const v1, -0x40a16

    sget-object v2, Ldev/palettelab/Zen;->SERIF_BOLD:Landroid/graphics/Typeface;

    invoke-static {p0, p1, v0, v1, v2}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v0

    .line 66
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 67
    const v1, -0x27bcd6

    const/high16 v2, 0x40400000    # 3.0f

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static {p0, v1, v2, v3, v4}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 68
    invoke-static {p0, p2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setWidth(I)V

    .line 69
    invoke-static {p0, p2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setHeight(I)V

    .line 70
    return-object v0
.end method

.method public static kicker(Landroid/content/Context;Ljava/lang/String;I)Landroid/widget/TextView;
    .registers 5

    .prologue
    .line 58
    const/high16 v0, 0x41200000    # 10.0f

    sget-object v1, Ldev/palettelab/Zen;->MEDIUM:Landroid/graphics/Typeface;

    invoke-static {p0, p1, v0, p2, v1}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v0

    .line 59
    const v1, 0x3e3851ec    # 0.18f

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 60
    return-object v0
.end method

.method public static styleButton(Landroid/content/Context;Landroid/widget/TextView;Z)V
    .registers 9

    .prologue
    const/high16 v2, 0x41600000    # 14.0f

    const/high16 v3, 0x41200000    # 10.0f

    const/high16 v5, 0x40400000    # 3.0f

    const/4 v4, 0x0

    .line 74
    const/16 v0, 0x11

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setGravity(I)V

    .line 75
    sget-object v0, Ldev/palettelab/Zen;->MEDIUM:Landroid/graphics/Typeface;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 76
    const/high16 v0, 0x41500000    # 13.0f

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 77
    invoke-virtual {p1, v4}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 78
    invoke-static {p0, v2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v0

    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v1

    invoke-static {p0, v2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 79
    const/high16 v0, 0x42200000    # 40.0f

    invoke-static {p0, v0}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setMinHeight(I)V

    .line 80
    if-eqz p2, :cond_49

    .line 81
    const v0, -0x40a16

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 82
    const v0, -0x27bcd6

    const/4 v1, 0x0

    invoke-static {p0, v0, v5, v4, v1}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 87
    :goto_48
    return-void

    .line 84
    :cond_49
    const v0, -0x101624

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 85
    const v0, -0xc4c7cd

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {p0, v4, v5, v0, v1}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    goto :goto_48
.end method

.method public static styleSeek(Landroid/content/Context;Landroid/widget/SeekBar;[I)V
    .registers 10

    .prologue
    const/high16 v3, 0x40800000    # 4.0f

    const/4 v2, 0x0

    const/high16 v6, 0x40000000    # 2.0f

    const/4 v5, 0x1

    const/4 v4, 0x0

    .line 117
    if-eqz p2, :cond_86

    .line 118
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    sget-object v1, Landroid/graphics/drawable/GradientDrawable$Orientation;->LEFT_RIGHT:Landroid/graphics/drawable/GradientDrawable$Orientation;

    invoke-direct {v0, v1, p2}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    .line 119
    invoke-static {p0}, Ldev/palettelab/Zen;->d(Landroid/content/Context;)F

    move-result v1

    mul-float/2addr v1, v6

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 123
    :goto_18
    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v1

    invoke-virtual {v0, v5, v1}, Landroid/graphics/drawable/GradientDrawable;->setSize(II)V

    .line 125
    if-eqz p2, :cond_8e

    .line 126
    invoke-static {p0, v4, v6, v4, v2}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    .line 127
    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-virtual {v1, v5, v2}, Landroid/graphics/drawable/GradientDrawable;->setSize(II)V

    .line 134
    :goto_2c
    new-instance v2, Landroid/graphics/drawable/LayerDrawable;

    const/4 v3, 0x2

    new-array v3, v3, [Landroid/graphics/drawable/Drawable;

    aput-object v0, v3, v4

    aput-object v1, v3, v5

    invoke-direct {v2, v3}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 135
    const/high16 v0, 0x1020000

    invoke-virtual {v2, v4, v0}, Landroid/graphics/drawable/LayerDrawable;->setId(II)V

    .line 136
    const v0, 0x102000d

    invoke-virtual {v2, v5, v0}, Landroid/graphics/drawable/LayerDrawable;->setId(II)V

    .line 137
    invoke-virtual {p1, v2}, Landroid/widget/SeekBar;->setProgressDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 138
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 139
    invoke-virtual {v0, v5}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    .line 140
    const v1, -0x101624

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 141
    invoke-static {p0, v6}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v1

    const v2, -0xebebed

    invoke-virtual {v0, v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 142
    const/high16 v1, 0x41a00000    # 20.0f

    invoke-static {p0, v1}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v1

    const/high16 v2, 0x41a00000    # 20.0f

    invoke-static {p0, v2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-virtual {v0, v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setSize(II)V

    .line 143
    invoke-virtual {p1, v0}, Landroid/widget/SeekBar;->setThumb(Landroid/graphics/drawable/Drawable;)V

    .line 144
    invoke-virtual {p1, v4}, Landroid/widget/SeekBar;->setThumbOffset(I)V

    .line 145
    const/high16 v0, 0x41200000    # 10.0f

    invoke-static {p0, v0}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v0

    const/high16 v1, 0x41200000    # 10.0f

    invoke-static {p0, v1}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v1

    invoke-virtual {p1, v0, v4, v1, v4}, Landroid/widget/SeekBar;->setPadding(IIII)V

    .line 146
    invoke-virtual {p1, v4}, Landroid/widget/SeekBar;->setSplitTrack(Z)V

    .line 147
    return-void

    .line 121
    :cond_86
    const v0, -0xc4c7cd

    invoke-static {p0, v0, v6, v4, v2}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    goto :goto_18

    .line 130
    :cond_8e
    const v1, -0x27bcd6

    invoke-static {p0, v1, v6, v4, v2}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    .line 131
    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v1

    invoke-virtual {v2, v5, v1}, Landroid/graphics/drawable/GradientDrawable;->setSize(II)V

    .line 132
    new-instance v1, Landroid/graphics/drawable/ClipDrawable;

    const/4 v3, 0x3

    invoke-direct {v1, v2, v3, v5}, Landroid/graphics/drawable/ClipDrawable;-><init>(Landroid/graphics/drawable/Drawable;II)V

    goto :goto_2c
.end method

.method public static styleTag(Landroid/content/Context;Landroid/widget/TextView;Z)V
    .registers 9

    .prologue
    const/high16 v3, 0x41000000    # 8.0f

    const/high16 v5, 0x40400000    # 3.0f

    const/4 v4, 0x0

    const/high16 v2, 0x41400000    # 12.0f

    .line 98
    const/16 v0, 0x11

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setGravity(I)V

    .line 99
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 100
    invoke-virtual {p1, v4}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 101
    if-eqz p2, :cond_42

    sget-object v0, Ldev/palettelab/Zen;->MEDIUM:Landroid/graphics/Typeface;

    :goto_16
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 102
    invoke-static {p0, v2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v0

    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v1

    invoke-static {p0, v2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 103
    if-eqz p2, :cond_45

    const v0, -0x40a16

    :goto_31
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 104
    if-eqz p2, :cond_49

    const v0, -0x27bcd6

    const/4 v1, 0x0

    invoke-static {p0, v0, v5, v4, v1}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    :goto_3e
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 105
    return-void

    .line 101
    :cond_42
    sget-object v0, Ldev/palettelab/Zen;->SANS:Landroid/graphics/Typeface;

    goto :goto_16

    .line 103
    :cond_45
    const v0, -0x717682

    goto :goto_31

    .line 104
    :cond_49
    const v0, -0xc4c7cd

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {p0, v4, v5, v0, v1}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    goto :goto_3e
.end method

.method public static tag(Landroid/content/Context;Ljava/lang/String;Z)Landroid/widget/TextView;
    .registers 4

    .prologue
    .line 108
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 109
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 110
    invoke-static {p0, v0, p2}, Ldev/palettelab/Zen;->styleTag(Landroid/content/Context;Landroid/widget/TextView;Z)V

    .line 111
    return-object v0
.end method

.method public static text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;
    .registers 7

    .prologue
    .line 47
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 48
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 49
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 50
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 51
    invoke-virtual {v0, p4}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 52
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 53
    return-object v0
.end method
