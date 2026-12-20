.class public final Ldev/palettelab/PaletteDock;
.super Ljava/lang/Object;
.source "PaletteDock.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/palettelab/PaletteDock$Result;,
        Ldev/palettelab/PaletteDock$BmCb;
    }
.end annotation


# static fields
.field private static current:Landroid/app/Dialog;


# direct methods
.method private constructor <init>()V
    .registers 1

    .prologue
    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(Landroid/app/Activity;[FZLdev/palettelab/PaletteDock$Result;)V
    .registers 4

    .prologue
    .line 32
    invoke-static {p0, p1, p2, p3}, Ldev/palettelab/PaletteDock;->snapshot(Landroid/app/Activity;[FZLdev/palettelab/PaletteDock$Result;)V

    return-void
.end method

.method static synthetic access$100()Landroid/app/Dialog;
    .registers 1

    .prologue
    .line 32
    sget-object v0, Ldev/palettelab/PaletteDock;->current:Landroid/app/Dialog;

    return-object v0
.end method

.method static synthetic access$102(Landroid/app/Dialog;)Landroid/app/Dialog;
    .registers 1

    .prologue
    .line 32
    sput-object p0, Ldev/palettelab/PaletteDock;->current:Landroid/app/Dialog;

    return-object p0
.end method

.method static synthetic access$200(Landroid/graphics/Bitmap;)Z
    .registers 2

    .prologue
    .line 32
    invoke-static {p0}, Ldev/palettelab/PaletteDock;->blank(Landroid/graphics/Bitmap;)Z

    move-result v0

    return v0
.end method

.method static synthetic access$300(Landroid/app/Activity;Landroid/view/View;Landroid/view/View;[FZLdev/palettelab/PaletteDock$Result;)V
    .registers 6

    .prologue
    .line 32
    invoke-static/range {p0 .. p5}, Ldev/palettelab/PaletteDock;->windowCopy(Landroid/app/Activity;Landroid/view/View;Landroid/view/View;[FZLdev/palettelab/PaletteDock$Result;)V

    return-void
.end method

.method static synthetic access$400(Landroid/view/View;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;
    .registers 4

    .prologue
    .line 32
    invoke-static {p0, p1, p2}, Ldev/palettelab/PaletteDock;->drawFallback(Landroid/view/View;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;

    move-result-object v0

    return-object v0
.end method

.method private static blank(Landroid/graphics/Bitmap;)Z
    .registers 12

    .prologue
    const/16 v10, 0xc

    const/16 v9, 0xe

    const/4 v0, 0x0

    .line 265
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    move v2, v0

    .line 266
    :goto_e
    if-ge v2, v10, :cond_53

    move v1, v0

    :goto_11
    if-ge v1, v10, :cond_4f

    .line 267
    add-int/lit8 v5, v3, -0x1

    mul-int v6, v1, v3

    div-int/lit8 v6, v6, 0xc

    div-int/lit8 v7, v3, 0x18

    add-int/2addr v6, v7

    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    move-result v5

    add-int/lit8 v6, v4, -0x1

    mul-int v7, v2, v4

    div-int/lit8 v7, v7, 0xc

    div-int/lit8 v8, v4, 0x18

    add-int/2addr v7, v8

    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    move-result v6

    invoke-virtual {p0, v5, v6}, Landroid/graphics/Bitmap;->getPixel(II)I

    move-result v5

    .line 268
    invoke-static {v5}, Landroid/graphics/Color;->alpha(I)I

    move-result v6

    const/16 v7, 0x8

    if-le v6, v7, :cond_4c

    invoke-static {v5}, Landroid/graphics/Color;->red(I)I

    move-result v6

    if-gt v6, v9, :cond_4b

    invoke-static {v5}, Landroid/graphics/Color;->green(I)I

    move-result v6

    if-gt v6, v9, :cond_4b

    invoke-static {v5}, Landroid/graphics/Color;->blue(I)I

    move-result v5

    if-le v5, v9, :cond_4c

    .line 270
    :cond_4b
    :goto_4b
    return v0

    .line 266
    :cond_4c
    add-int/lit8 v1, v1, 0x1

    goto :goto_11

    :cond_4f
    add-int/lit8 v1, v2, 0x1

    move v2, v1

    goto :goto_e

    .line 270
    :cond_53
    const/4 v0, 0x1

    goto :goto_4b
.end method

.method private static chip(Landroid/app/Activity;Ljava/lang/String;Z)Landroid/widget/TextView;
    .registers 10

    .prologue
    const/high16 v6, 0x42000000    # 32.0f

    const/high16 v5, 0x40400000    # 3.0f

    const/4 v4, 0x0

    .line 304
    invoke-static {p0}, Ldev/palettelab/Zen;->d(Landroid/content/Context;)F

    move-result v2

    .line 305
    if-eqz p2, :cond_4e

    const/high16 v0, 0x41400000    # 12.0f

    move v1, v0

    :goto_e
    if-eqz p2, :cond_52

    const v0, -0x40a16

    :goto_13
    sget-object v3, Ldev/palettelab/Zen;->MEDIUM:Landroid/graphics/Typeface;

    invoke-static {p0, p1, v1, v0, v3}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v1

    .line 306
    const/16 v0, 0x11

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setGravity(I)V

    .line 307
    if-eqz p2, :cond_56

    const/16 v0, 0xc

    :goto_22
    int-to-float v0, v0

    mul-float/2addr v0, v2

    float-to-int v0, v0

    .line 308
    invoke-virtual {v1, v0, v4, v0, v4}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 309
    if-eqz p2, :cond_59

    const v0, -0x27bcd6

    const/4 v3, 0x0

    invoke-static {p0, v0, v5, v4, v3}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    :goto_32
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 310
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    mul-float v4, v6, v2

    float-to-int v4, v4

    invoke-direct {v0, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 311
    const/high16 v3, 0x40c00000    # 6.0f

    mul-float/2addr v3, v2

    float-to-int v3, v3

    iput v3, v0, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 312
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 313
    mul-float v0, v6, v2

    float-to-int v0, v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setMinWidth(I)V

    .line 314
    return-object v1

    .line 305
    :cond_4e
    const/high16 v0, 0x41700000    # 15.0f

    move v1, v0

    goto :goto_e

    :cond_52
    const v0, -0x101624

    goto :goto_13

    .line 307
    :cond_56
    const/16 v0, 0xa

    goto :goto_22

    .line 309
    :cond_59
    const v0, -0xc4c7cd

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {p0, v4, v5, v0, v3}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    goto :goto_32
.end method

.method private static copySurface(Landroid/view/SurfaceView;Ldev/palettelab/PaletteDock$BmCb;)V
    .registers 10

    .prologue
    const/4 v5, 0x1

    .line 237
    invoke-virtual {p0}, Landroid/view/SurfaceView;->getWidth()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/SurfaceView;->getHeight()I

    move-result v1

    .line 238
    const/high16 v2, 0x3f800000    # 1.0f

    const/high16 v3, 0x44a00000    # 1280.0f

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v4

    int-to-float v4, v4

    div-float/2addr v3, v4

    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    move-result v2

    .line 239
    int-to-float v0, v0

    mul-float/2addr v0, v2

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    invoke-static {v5, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    int-to-float v1, v1

    mul-float/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    invoke-static {v5, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    .line 241
    :try_start_31
    const-string v1, "android.view.PixelCopy"

    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 242
    const-string v2, "android.view.PixelCopy$OnPixelCopyFinishedListener"

    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 243
    const-class v3, Ldev/palettelab/PaletteDock;

    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v3

    const/4 v4, 0x1

    new-array v4, v4, [Ljava/lang/Class;

    const/4 v5, 0x0

    aput-object v2, v4, v5

    new-instance v5, Ldev/palettelab/PaletteDock$11;

    invoke-direct {v5, p1, v0}, Ldev/palettelab/PaletteDock$11;-><init>(Ldev/palettelab/PaletteDock$BmCb;Landroid/graphics/Bitmap;)V

    invoke-static {v3, v4, v5}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v3

    .line 249
    const-string v4, "request"

    const/4 v5, 0x4

    new-array v5, v5, [Ljava/lang/Class;

    const/4 v6, 0x0

    const-class v7, Landroid/view/SurfaceView;

    aput-object v7, v5, v6

    const/4 v6, 0x1

    const-class v7, Landroid/graphics/Bitmap;

    aput-object v7, v5, v6

    const/4 v6, 0x2

    aput-object v2, v5, v6

    const/4 v2, 0x3

    const-class v6, Landroid/os/Handler;

    aput-object v6, v5, v2

    invoke-virtual {v1, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v4, 0x4

    new-array v4, v4, [Ljava/lang/Object;

    const/4 v5, 0x0

    aput-object p0, v4, v5

    const/4 v5, 0x1

    aput-object v0, v4, v5

    const/4 v0, 0x2

    aput-object v3, v4, v0

    const/4 v0, 0x3

    new-instance v3, Landroid/os/Handler;

    .line 250
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v5

    invoke-direct {v3, v5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    aput-object v3, v4, v0

    invoke-virtual {v1, v2, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_89
    .catch Ljava/lang/Throwable; {:try_start_31 .. :try_end_89} :catch_8a

    .line 254
    :goto_89
    return-void

    .line 251
    :catch_8a
    move-exception v0

    .line 252
    const/4 v0, 0x0

    invoke-interface {p1, v0}, Ldev/palettelab/PaletteDock$BmCb;->done(Landroid/graphics/Bitmap;)V

    goto :goto_89
.end method

.method private static drawFallback(Landroid/view/View;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;
    .registers 5

    .prologue
    .line 275
    :try_start_0
    new-instance v0, Landroid/graphics/Canvas;

    invoke-direct {v0, p1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 276
    const/high16 v1, -0x1000000

    invoke-virtual {v0, v1}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 277
    invoke-virtual {v0, p2, p2}, Landroid/graphics/Canvas;->scale(FF)V

    .line 278
    invoke-virtual {p0, v0}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V
    :try_end_10
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_10} :catch_11

    .line 280
    :goto_10
    return-object p1

    :catch_11
    move-exception v0

    const/4 p1, 0x0

    goto :goto_10
.end method

.method private static findPreviewView(Landroid/view/View;II)Landroid/view/View;
    .registers 5

    .prologue
    .line 285
    const/4 v0, 0x1

    new-array v0, v0, [Landroid/view/View;

    .line 286
    invoke-static {p0, p1, p2, v0}, Ldev/palettelab/PaletteDock;->walk(Landroid/view/View;II[Landroid/view/View;)V

    .line 287
    const/4 v1, 0x0

    aget-object v0, v0, v1

    return-object v0
.end method

.method public static show(Landroid/app/Activity;)V
    .registers 15

    .prologue
    .line 37
    if-eqz p0, :cond_8

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_9

    .line 149
    :cond_8
    :goto_8
    return-void

    .line 38
    :cond_9
    sget-object v0, Ldev/palettelab/PaletteDock;->current:Landroid/app/Dialog;

    if-eqz v0, :cond_1a

    sget-object v0, Ldev/palettelab/PaletteDock;->current:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_1a

    sget-object v0, Ldev/palettelab/PaletteDock;->current:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 40
    :cond_1a
    new-instance v0, Ldev/palettelab/PaletteLabPanel;

    invoke-direct {v0, p0}, Ldev/palettelab/PaletteLabPanel;-><init>(Landroid/app/Activity;)V

    .line 41
    new-instance v1, Ldev/palettelab/PaletteDock$1;

    invoke-direct {v1, p0, v0}, Ldev/palettelab/PaletteDock$1;-><init>(Landroid/content/Context;Ldev/palettelab/PaletteLabPanel;)V

    .line 44
    sput-object v1, Ldev/palettelab/PaletteDock;->current:Landroid/app/Dialog;

    .line 45
    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    .line 46
    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 48
    invoke-static {p0}, Ldev/palettelab/Zen;->d(Landroid/content/Context;)F

    move-result v2

    .line 49
    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v3

    iget v3, v3, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 50
    const/4 v4, 0x1

    new-array v4, v4, [Z

    const/4 v5, 0x0

    const/4 v6, 0x0

    aput-boolean v6, v4, v5

    .line 52
    new-instance v5, Landroid/widget/LinearLayout;

    invoke-direct {v5, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 53
    const/4 v6, 0x1

    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 54
    const/4 v6, 0x1

    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->setFitsSystemWindows(Z)V

    .line 55
    new-instance v6, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v6}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 56
    const v7, -0xebebed

    invoke-virtual {v6, v7}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 57
    const/16 v7, 0x8

    new-array v7, v7, [F

    const/4 v8, 0x0

    const/high16 v9, 0x41400000    # 12.0f

    mul-float/2addr v9, v2

    aput v9, v7, v8

    const/4 v8, 0x1

    const/high16 v9, 0x41400000    # 12.0f

    mul-float/2addr v9, v2

    aput v9, v7, v8

    const/4 v8, 0x2

    const/high16 v9, 0x41400000    # 12.0f

    mul-float/2addr v9, v2

    aput v9, v7, v8

    const/4 v8, 0x3

    const/high16 v9, 0x41400000    # 12.0f

    mul-float/2addr v9, v2

    aput v9, v7, v8

    const/4 v8, 0x4

    const/4 v9, 0x0

    aput v9, v7, v8

    const/4 v8, 0x5

    const/4 v9, 0x0

    aput v9, v7, v8

    const/4 v8, 0x6

    const/4 v9, 0x0

    aput v9, v7, v8

    const/4 v8, 0x7

    const/4 v9, 0x0

    aput v9, v7, v8

    invoke-virtual {v6, v7}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadii([F)V

    .line 58
    const/4 v7, 0x1

    float-to-int v8, v2

    invoke-static {v7, v8}, Ljava/lang/Math;->max(II)I

    move-result v7

    const v8, -0xc4c7cd

    invoke-virtual {v6, v7, v8}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 59
    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 62
    new-instance v6, Landroid/widget/LinearLayout;

    invoke-direct {v6, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 63
    const/16 v7, 0x11

    invoke-virtual {v6, v7}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 64
    new-instance v7, Landroid/view/View;

    invoke-direct {v7, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 65
    const v8, -0xc4c7cd

    const/high16 v9, 0x40000000    # 2.0f

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-static {p0, v8, v9, v10, v11}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v8

    invoke-virtual {v7, v8}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 66
    new-instance v8, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v9, 0x42100000    # 36.0f

    mul-float/2addr v9, v2

    float-to-int v9, v9

    const/high16 v10, 0x40400000    # 3.0f

    mul-float/2addr v10, v2

    float-to-int v10, v10

    invoke-direct {v8, v9, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v6, v7, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 67
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v8, -0x1

    const/high16 v9, 0x41600000    # 14.0f

    mul-float/2addr v9, v2

    float-to-int v9, v9

    invoke-direct {v7, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v5, v6, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 70
    new-instance v7, Landroid/widget/LinearLayout;

    invoke-direct {v7, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 71
    const/16 v8, 0x10

    invoke-virtual {v7, v8}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 72
    const/high16 v8, 0x41600000    # 14.0f

    mul-float/2addr v8, v2

    float-to-int v8, v8

    const/4 v9, 0x0

    const/high16 v10, 0x41000000    # 8.0f

    mul-float/2addr v10, v2

    float-to-int v10, v10

    const/high16 v11, 0x40c00000    # 6.0f

    mul-float/2addr v11, v2

    float-to-int v11, v11

    invoke-virtual {v7, v8, v9, v10, v11}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 73
    const-string v8, "\u8272"

    const/high16 v9, 0x41c00000    # 24.0f

    invoke-static {p0, v8, v9}, Ldev/palettelab/Zen;->hanko(Landroid/content/Context;Ljava/lang/String;F)Landroid/widget/TextView;

    move-result-object v8

    .line 74
    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v10, 0x41c00000    # 24.0f

    mul-float/2addr v10, v2

    float-to-int v10, v10

    const/high16 v11, 0x41c00000    # 24.0f

    mul-float/2addr v11, v2

    float-to-int v11, v11

    invoke-direct {v9, v10, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v7, v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 75
    new-instance v8, Landroid/widget/LinearLayout;

    invoke-direct {v8, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 76
    const/4 v9, 0x1

    invoke-virtual {v8, v9}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 77
    const/high16 v9, 0x41200000    # 10.0f

    mul-float/2addr v9, v2

    float-to-int v9, v9

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-virtual {v8, v9, v10, v11, v12}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 78
    const-string v9, "Palette Lab"

    const/high16 v10, 0x41700000    # 15.0f

    const v11, -0x101624

    sget-object v12, Ldev/palettelab/Zen;->SERIF_BOLD:Landroid/graphics/Typeface;

    invoke-static {p0, v9, v10, v11, v12}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v9

    invoke-virtual {v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 79
    const-string v9, "PLUGIN  \u00b7  \u8272\u5f69"

    const v10, -0x717682

    invoke-static {p0, v9, v10}, Ldev/palettelab/Zen;->kicker(Landroid/content/Context;Ljava/lang/String;I)Landroid/widget/TextView;

    move-result-object v9

    .line 80
    const/4 v10, 0x0

    const/high16 v11, 0x40000000    # 2.0f

    mul-float/2addr v11, v2

    float-to-int v11, v11

    const/4 v12, 0x0

    const/4 v13, 0x0

    invoke-virtual {v9, v10, v11, v12, v13}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 81
    invoke-virtual {v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 82
    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v10, 0x0

    const/4 v11, -0x2

    const/high16 v12, 0x3f800000    # 1.0f

    invoke-direct {v9, v10, v11, v12}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v7, v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 83
    const-string v8, "\u30b9\u30ad\u30e3\u30f3  Scan"

    const/4 v9, 0x1

    invoke-static {p0, v8, v9}, Ldev/palettelab/PaletteDock;->chip(Landroid/app/Activity;Ljava/lang/String;Z)Landroid/widget/TextView;

    move-result-object v8

    .line 84
    const-string v9, "\u25b2"

    const/4 v10, 0x0

    invoke-static {p0, v9, v10}, Ldev/palettelab/PaletteDock;->chip(Landroid/app/Activity;Ljava/lang/String;Z)Landroid/widget/TextView;

    move-result-object v9

    .line 85
    const-string v10, "\u00d7"

    const/4 v11, 0x0

    invoke-static {p0, v10, v11}, Ldev/palettelab/PaletteDock;->chip(Landroid/app/Activity;Ljava/lang/String;Z)Landroid/widget/TextView;

    move-result-object v10

    .line 86
    invoke-virtual {v7, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 87
    invoke-virtual {v7, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 88
    invoke-virtual {v7, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 89
    new-instance v11, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v12, -0x1

    const/high16 v13, 0x42280000    # 42.0f

    mul-float/2addr v13, v2

    float-to-int v13, v13

    invoke-direct {v11, v12, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v5, v7, v11}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 91
    new-instance v7, Landroid/view/View;

    invoke-direct {v7, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 92
    const v11, -0xc4c7cd

    invoke-virtual {v7, v11}, Landroid/view/View;->setBackgroundColor(I)V

    .line 93
    new-instance v11, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v12, -0x1

    const/4 v13, 0x1

    float-to-int v2, v2

    invoke-static {v13, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    invoke-direct {v11, v12, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v5, v7, v11}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 94
    invoke-virtual {v0}, Ldev/palettelab/PaletteLabPanel;->create()Landroid/view/View;

    move-result-object v2

    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v11, -0x1

    const/4 v12, 0x0

    const/high16 v13, 0x3f800000    # 1.0f

    invoke-direct {v7, v11, v12, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v5, v2, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 95
    invoke-virtual {v1, v5}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 97
    new-instance v2, Ldev/palettelab/PaletteDock$2;

    invoke-direct {v2, v0, p0}, Ldev/palettelab/PaletteDock$2;-><init>(Ldev/palettelab/PaletteLabPanel;Landroid/app/Activity;)V

    .line 107
    invoke-virtual {v0, v2}, Ldev/palettelab/PaletteLabPanel;->setScanner(Ljava/lang/Runnable;)V

    .line 108
    new-instance v7, Ldev/palettelab/PaletteDock$3;

    invoke-direct {v7, p0, v0}, Ldev/palettelab/PaletteDock$3;-><init>(Landroid/app/Activity;Ldev/palettelab/PaletteLabPanel;)V

    invoke-virtual {v0, v7}, Ldev/palettelab/PaletteLabPanel;->setAreaRequester(Ljava/lang/Runnable;)V

    .line 116
    new-instance v0, Ldev/palettelab/PaletteDock$4;

    invoke-direct {v0, v1}, Ldev/palettelab/PaletteDock$4;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v10, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 119
    new-instance v0, Ldev/palettelab/PaletteDock$5;

    invoke-direct {v0, v2}, Ldev/palettelab/PaletteDock$5;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v8, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 122
    new-instance v0, Ldev/palettelab/PaletteDock$6;

    invoke-direct {v0, v4, v9, v1, v3}, Ldev/palettelab/PaletteDock$6;-><init>([ZLandroid/widget/TextView;Landroid/app/Dialog;I)V

    .line 130
    invoke-virtual {v9, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 131
    invoke-virtual {v6, v0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 132
    new-instance v0, Ldev/palettelab/PaletteDock$7;

    invoke-direct {v0, v1}, Ldev/palettelab/PaletteDock$7;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v1, v0}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 136
    invoke-virtual {v1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    .line 137
    if-eqz v0, :cond_207

    .line 138
    new-instance v4, Landroid/graphics/drawable/ColorDrawable;

    const/4 v6, 0x0

    invoke-direct {v4, v6}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v4}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 139
    const/16 v4, 0x50

    invoke-virtual {v0, v4}, Landroid/view/Window;->setGravity(I)V

    .line 140
    const/4 v4, -0x1

    int-to-float v3, v3

    const v6, 0x3f051eb8    # 0.52f

    mul-float/2addr v3, v6

    float-to-int v3, v3

    invoke-virtual {v0, v4, v3}, Landroid/view/Window;->setLayout(II)V

    .line 141
    const/4 v3, 0x2

    invoke-virtual {v0, v3}, Landroid/view/Window;->clearFlags(I)V

    .line 142
    const/16 v3, 0x20

    invoke-virtual {v0, v3}, Landroid/view/Window;->addFlags(I)V

    .line 143
    const/16 v3, 0x10

    invoke-virtual {v0, v3}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 144
    const v3, 0x1030056

    invoke-virtual {v0, v3}, Landroid/view/Window;->setWindowAnimations(I)V

    .line 146
    :cond_207
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V

    .line 148
    const-wide/16 v0, 0x15e

    invoke-virtual {v5, v2, v0, v1}, Landroid/widget/LinearLayout;->postDelayed(Ljava/lang/Runnable;J)Z

    goto/16 :goto_8
.end method

.method private static shrink(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .registers 5

    .prologue
    const/high16 v3, 0x3f800000    # 1.0f

    .line 257
    const/high16 v0, 0x44a00000    # 1280.0f

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v2

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v0, v1

    invoke-static {v3, v0}, Ljava/lang/Math;->min(FF)F

    move-result v0

    .line 258
    cmpl-float v1, v0, v3

    if-ltz v1, :cond_1b

    .line 260
    :goto_1a
    return-object p0

    .line 259
    :cond_1b
    const/4 v1, 0x1

    :try_start_1c
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v2

    int-to-float v2, v2

    mul-float/2addr v2, v0

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v1

    const/4 v2, 0x1

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    int-to-float v3, v3

    mul-float/2addr v0, v3

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    const/4 v2, 0x1

    invoke-static {p0, v1, v0, v2}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;
    :try_end_3d
    .catch Ljava/lang/Throwable; {:try_start_1c .. :try_end_3d} :catch_3f

    move-result-object p0

    goto :goto_1a

    .line 260
    :catch_3f
    move-exception v0

    goto :goto_1a
.end method

.method private static snapshot(Landroid/app/Activity;[FZLdev/palettelab/PaletteDock$Result;)V
    .registers 13

    .prologue
    const/4 v6, 0x0

    const/4 v2, 0x0

    .line 164
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v4

    .line 165
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    move-result v1

    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    move-result v3

    .line 166
    if-lez v1, :cond_16

    if-gtz v3, :cond_1a

    :cond_16
    invoke-interface {p3, v2, v2, v6}, Ldev/palettelab/PaletteDock$Result;->done(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    .line 184
    :goto_19
    return-void

    .line 167
    :cond_1a
    if-eqz p2, :cond_3b

    move-object v5, v2

    .line 169
    :goto_1d
    instance-of v1, v5, Landroid/view/TextureView;

    if-eqz v1, :cond_40

    .line 171
    :try_start_21
    move-object v0, v5

    check-cast v0, Landroid/view/TextureView;

    move-object v1, v0

    invoke-virtual {v1}, Landroid/view/TextureView;->getBitmap()Landroid/graphics/Bitmap;
    :try_end_28
    .catch Ljava/lang/Throwable; {:try_start_21 .. :try_end_28} :catch_68

    move-result-object v2

    .line 172
    :goto_29
    if-eqz v2, :cond_40

    invoke-static {v2}, Ldev/palettelab/PaletteDock;->blank(Landroid/graphics/Bitmap;)Z

    move-result v1

    if-nez v1, :cond_40

    invoke-static {v2}, Ldev/palettelab/PaletteDock;->shrink(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v1

    const-string v2, "Editor preview"

    invoke-interface {p3, v1, v2, v6}, Ldev/palettelab/PaletteDock$Result;->done(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    goto :goto_19

    .line 167
    :cond_3b
    invoke-static {v4, v1, v3}, Ldev/palettelab/PaletteDock;->findPreviewView(Landroid/view/View;II)Landroid/view/View;

    move-result-object v5

    goto :goto_1d

    .line 174
    :cond_40
    instance-of v1, v5, Landroid/view/SurfaceView;

    if-eqz v1, :cond_60

    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    move-result v1

    if-lez v1, :cond_60

    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    move-result v1

    if-lez v1, :cond_60

    move-object v8, v5

    .line 175
    check-cast v8, Landroid/view/SurfaceView;

    new-instance v1, Ldev/palettelab/PaletteDock$8;

    move-object v2, p3

    move-object v3, p0

    move-object v6, p1

    move v7, p2

    invoke-direct/range {v1 .. v7}, Ldev/palettelab/PaletteDock$8;-><init>(Ldev/palettelab/PaletteDock$Result;Landroid/app/Activity;Landroid/view/View;Landroid/view/View;[FZ)V

    invoke-static {v8, v1}, Ldev/palettelab/PaletteDock;->copySurface(Landroid/view/SurfaceView;Ldev/palettelab/PaletteDock$BmCb;)V

    goto :goto_19

    :cond_60
    move-object v3, p0

    move-object v6, p1

    move v7, p2

    move-object v8, p3

    .line 183
    invoke-static/range {v3 .. v8}, Ldev/palettelab/PaletteDock;->windowCopy(Landroid/app/Activity;Landroid/view/View;Landroid/view/View;[FZLdev/palettelab/PaletteDock$Result;)V

    goto :goto_19

    .line 171
    :catch_68
    move-exception v1

    goto :goto_29
.end method

.method private static walk(Landroid/view/View;II[Landroid/view/View;)V
    .registers 12

    .prologue
    const/4 v0, 0x0

    .line 291
    instance-of v1, p0, Landroid/view/SurfaceView;

    if-nez v1, :cond_9

    instance-of v1, p0, Landroid/view/TextureView;

    if-eqz v1, :cond_4f

    :cond_9
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    move-result v1

    if-eqz v1, :cond_4f

    .line 292
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    int-to-float v1, v1

    int-to-float v2, p1

    const v3, 0x3e99999a    # 0.3f

    mul-float/2addr v2, v3

    cmpl-float v1, v1, v2

    if-ltz v1, :cond_4f

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v1

    int-to-float v1, v1

    int-to-float v2, p2

    const v3, 0x3dcccccd    # 0.1f

    mul-float/2addr v2, v3

    cmpl-float v1, v1, v2

    if-ltz v1, :cond_4f

    .line 293
    aget-object v1, p3, v0

    if-eqz v1, :cond_4d

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    int-to-long v2, v1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v1

    int-to-long v4, v1

    mul-long/2addr v2, v4

    aget-object v1, p3, v0

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v1

    int-to-long v4, v1

    aget-object v1, p3, v0

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v1

    int-to-long v6, v1

    mul-long/2addr v4, v6

    cmp-long v1, v2, v4

    if-lez v1, :cond_4f

    :cond_4d
    aput-object p0, p3, v0

    .line 295
    :cond_4f
    instance-of v1, p0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_65

    .line 296
    check-cast p0, Landroid/view/ViewGroup;

    .line 297
    :goto_55
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_65

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-static {v1, p1, p2, p3}, Ldev/palettelab/PaletteDock;->walk(Landroid/view/View;II[Landroid/view/View;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_55

    .line 299
    :cond_65
    return-void
.end method

.method private static windowCopy(Landroid/app/Activity;Landroid/view/View;Landroid/view/View;[FZLdev/palettelab/PaletteDock$Result;)V
    .registers 18

    .prologue
    .line 188
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v6

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v7

    .line 189
    const/high16 v0, 0x3f800000    # 1.0f

    const/high16 v1, 0x44a00000    # 1280.0f

    invoke-static {v6, v7}, Ljava/lang/Math;->max(II)I

    move-result v2

    int-to-float v2, v2

    div-float/2addr v1, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    move-result v8

    .line 190
    const/4 v0, 0x1

    int-to-float v1, v6

    mul-float/2addr v1, v8

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v9

    const/4 v0, 0x1

    int-to-float v1, v7

    mul-float/2addr v1, v8

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v10

    .line 191
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v9, v10, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v11

    .line 192
    new-instance v4, Landroid/graphics/Rect;

    invoke-direct {v4}, Landroid/graphics/Rect;-><init>()V

    .line 193
    if-eqz p2, :cond_a7

    invoke-virtual {p2, v4}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    move-result v0

    if-eqz v0, :cond_a7

    const/4 v3, 0x1

    .line 195
    :goto_40
    new-instance v0, Ldev/palettelab/PaletteDock$9;

    move-object/from16 v1, p5

    move/from16 v2, p4

    move-object v5, p3

    invoke-direct/range {v0 .. v10}, Ldev/palettelab/PaletteDock$9;-><init>(Ldev/palettelab/PaletteDock$Result;ZZLandroid/graphics/Rect;[FIIFII)V

    .line 217
    :try_start_4a
    const-string v1, "android.view.PixelCopy"

    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 218
    const-string v2, "android.view.PixelCopy$OnPixelCopyFinishedListener"

    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 219
    const-class v3, Ldev/palettelab/PaletteDock;

    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v3

    const/4 v4, 0x1

    new-array v4, v4, [Ljava/lang/Class;

    const/4 v5, 0x0

    aput-object v2, v4, v5

    new-instance v5, Ldev/palettelab/PaletteDock$10;

    invoke-direct {v5, v0, v11, p1, v8}, Ldev/palettelab/PaletteDock$10;-><init>(Ldev/palettelab/PaletteDock$BmCb;Landroid/graphics/Bitmap;Landroid/view/View;F)V

    invoke-static {v3, v4, v5}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v3

    .line 228
    const-string v4, "request"

    const/4 v5, 0x4

    new-array v5, v5, [Ljava/lang/Class;

    const/4 v6, 0x0

    const-class v7, Landroid/view/Window;

    aput-object v7, v5, v6

    const/4 v6, 0x1

    const-class v7, Landroid/graphics/Bitmap;

    aput-object v7, v5, v6

    const/4 v6, 0x2

    aput-object v2, v5, v6

    const/4 v2, 0x3

    const-class v6, Landroid/os/Handler;

    aput-object v6, v5, v2

    invoke-virtual {v1, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v4, 0x4

    new-array v4, v4, [Ljava/lang/Object;

    const/4 v5, 0x0

    .line 229
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v6

    aput-object v6, v4, v5

    const/4 v5, 0x1

    aput-object v11, v4, v5

    const/4 v5, 0x2

    aput-object v3, v4, v5

    const/4 v3, 0x3

    new-instance v5, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v6

    invoke-direct {v5, v6}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    aput-object v5, v4, v3

    invoke-virtual {v1, v2, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_a6
    .catch Ljava/lang/Throwable; {:try_start_4a .. :try_end_a6} :catch_a9

    .line 233
    :goto_a6
    return-void

    .line 193
    :cond_a7
    const/4 v3, 0x0

    goto :goto_40

    .line 230
    :catch_a9
    move-exception v1

    .line 231
    invoke-static {p1, v11, v8}, Ldev/palettelab/PaletteDock;->drawFallback(Landroid/view/View;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;

    move-result-object v1

    invoke-interface {v0, v1}, Ldev/palettelab/PaletteDock$BmCb;->done(Landroid/graphics/Bitmap;)V

    goto :goto_a6
.end method
