.class public Ldev/palettelab/PaletteLabPanel;
.super Landroid/view/ContextThemeWrapper;
.source "PaletteLabPanel.java"

# interfaces
.implements Ldev/palettelab/PickerActivity$Callback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/palettelab/PaletteLabPanel$RowAdapter;,
        Ldev/palettelab/PaletteLabPanel$Row;
    }
.end annotation


# static fields
.field private static final BG:I = -0xefeeec

.field private static final DIM:I = -0x65635b

.field private static final MAX_SAVED:I = 0xc8

.field private static final REQ_IMPORT:I = 0x3

.field private static final REQ_PHOTO:I = 0x2

.field private static final REQ_SAVE:I = 0x1

.field private static final SURF:I = -0xe4e3e0

.field private static final SURF2:I = -0xd9d8d3

.field private static final TXT:I = -0x121213

.field private static final UTF8:Ljava/nio/charset/Charset;


# instance fields
.field private accent:I

.field private all:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List",
            "<",
            "Ldev/palettelab/PaletteCore$Palette;",
            ">;"
        }
    .end annotation
.end field

.field private base:Ljava/lang/String;

.field private baseSwatch:Landroid/view/View;

.field private busy:Z

.field private final cache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map",
            "<",
            "Ljava/lang/String;",
            "Ljava/util/List",
            "<",
            "Ldev/palettelab/PaletteCore$Palette;",
            ">;>;"
        }
    .end annotation
.end field

.field private content:Landroid/widget/FrameLayout;

.field private countText:Landroid/widget/TextView;

.field private cur:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List",
            "<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private discoverAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

.field private discoverList:Landroid/widget/ListView;

.field private editHex:Landroid/widget/EditText;

.field private genSeq:I

.field private hexField:Landroid/widget/EditText;

.field private final host:Landroid/app/Activity;

.field private mood:Ljava/lang/String;

.field private moodRow:Landroid/widget/LinearLayout;

.field private moreBtn:Landroid/widget/TextView;

.field private onAccent:I

.field private packReady:Z

.field private page:I

.field private pages:[Landroid/view/View;

.field private pendingBytes:[B

.field private photo:Landroid/widget/ImageView;

.field private photoBmp:Landroid/graphics/Bitmap;

.field private prefs:Landroid/content/SharedPreferences;

.field private preview:Ldev/palettelab/PreviewView;

.field private pv:I

.field private pvName:Landroid/widget/TextView;

.field private rootView:Landroid/view/View;

.field private saved:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List",
            "<",
            "Ljava/util/List",
            "<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private savedAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

.field private savedList:Landroid/widget/ListView;

.field private sbC:Landroid/widget/SeekBar;

.field private sbH:Landroid/widget/SeekBar;

.field private sbL:Landroid/widget/SeekBar;

.field private sel:I

.field private setting:Z

.field private shown:I

.field private size:I

.field private sizeRow:Landroid/widget/LinearLayout;

.field private starBtn:Landroid/widget/TextView;

.field private swatchRow:Landroid/widget/LinearLayout;

.field private tabs:[Landroid/widget/TextView;

.field private final ui:Landroid/os/Handler;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .prologue
    .line 59
    const-string v0, "UTF-8"

    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v0

    sput-object v0, Ldev/palettelab/PaletteLabPanel;->UTF8:Ljava/nio/charset/Charset;

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .registers 8

    .prologue
    const/4 v5, 0x3

    const/4 v4, 0x0

    .line 54
    const v0, 0x1030224

    invoke-direct {p0, p1, v0}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 61
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->ui:Landroid/os/Handler;

    .line 65
    const-string v0, "#e53935"

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->base:Ljava/lang/String;

    .line 66
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->all:Ljava/util/List;

    .line 67
    const-string v0, "All"

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->mood:Ljava/lang/String;

    .line 68
    iput v4, p0, Ldev/palettelab/PaletteLabPanel;->size:I

    const/16 v0, 0x28

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->shown:I

    iput v4, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    iput v4, p0, Ldev/palettelab/PaletteLabPanel;->pv:I

    .line 69
    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x5

    new-array v1, v1, [Ljava/lang/String;

    const-string v2, "#e53935"

    aput-object v2, v1, v4

    const/4 v2, 0x1

    const-string v3, "#fb8c00"

    aput-object v3, v1, v2

    const/4 v2, 0x2

    const-string v3, "#fdd835"

    aput-object v3, v1, v2

    const-string v2, "#43a047"

    aput-object v2, v1, v5

    const/4 v2, 0x4

    const-string v3, "#1e88e5"

    aput-object v3, v1, v2

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    .line 70
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    .line 71
    const v0, -0x1ac6cb

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->accent:I

    const/4 v0, -0x1

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->onAccent:I

    .line 72
    iput v4, p0, Ldev/palettelab/PaletteLabPanel;->genSeq:I

    .line 73
    iput-boolean v4, p0, Ldev/palettelab/PaletteLabPanel;->packReady:Z

    iput-boolean v4, p0, Ldev/palettelab/PaletteLabPanel;->busy:Z

    iput-boolean v4, p0, Ldev/palettelab/PaletteLabPanel;->setting:Z

    .line 74
    new-instance v0, Ldev/palettelab/PaletteLabPanel$1;

    invoke-direct {v0, p0}, Ldev/palettelab/PaletteLabPanel$1;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cache:Ljava/util/Map;

    .line 80
    new-array v0, v5, [Landroid/view/View;

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pages:[Landroid/view/View;

    .line 81
    new-array v0, v5, [Landroid/widget/TextView;

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->tabs:[Landroid/widget/TextView;

    .line 94
    iput v4, p0, Ldev/palettelab/PaletteLabPanel;->page:I

    .line 54
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel;->host:Landroid/app/Activity;

    return-void
.end method

.method static synthetic access$000()Ljava/nio/charset/Charset;
    .registers 1

    .prologue
    .line 51
    sget-object v0, Ldev/palettelab/PaletteLabPanel;->UTF8:Ljava/nio/charset/Charset;

    return-object v0
.end method

.method static synthetic access$1000(Ldev/palettelab/PaletteLabPanel;)V
    .registers 1

    .prologue
    .line 51
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->refreshDiscover()V

    return-void
.end method

.method static synthetic access$102(Ldev/palettelab/PaletteLabPanel;Z)Z
    .registers 2

    .prologue
    .line 51
    iput-boolean p1, p0, Ldev/palettelab/PaletteLabPanel;->packReady:Z

    return p1
.end method

.method static synthetic access$1200(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/ListView;
    .registers 2

    .prologue
    .line 51
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    return-object v0
.end method

.method static synthetic access$1300(Ldev/palettelab/PaletteLabPanel;)Ldev/palettelab/PaletteLabPanel$RowAdapter;
    .registers 2

    .prologue
    .line 51
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    return-object v0
.end method

.method static synthetic access$1400(Ldev/palettelab/PaletteLabPanel;Ljava/util/List;)V
    .registers 2

    .prologue
    .line 51
    invoke-direct {p0, p1}, Ldev/palettelab/PaletteLabPanel;->openInEditor(Ljava/util/List;)V

    return-void
.end method

.method static synthetic access$1500(Ldev/palettelab/PaletteLabPanel;)I
    .registers 2

    .prologue
    .line 51
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    return v0
.end method

.method static synthetic access$1502(Ldev/palettelab/PaletteLabPanel;I)I
    .registers 2

    .prologue
    .line 51
    iput p1, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    return p1
.end method

.method static synthetic access$1508(Ldev/palettelab/PaletteLabPanel;)I
    .registers 3

    .prologue
    .line 51
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    return v0
.end method

.method static synthetic access$1510(Ldev/palettelab/PaletteLabPanel;)I
    .registers 3

    .prologue
    .line 51
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    add-int/lit8 v1, v0, -0x1

    iput v1, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    return v0
.end method

.method static synthetic access$1600(Ldev/palettelab/PaletteLabPanel;)Ljava/util/List;
    .registers 2

    .prologue
    .line 51
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    return-object v0
.end method

.method static synthetic access$1700(Ldev/palettelab/PaletteLabPanel;)V
    .registers 1

    .prologue
    .line 51
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawEditor()V

    return-void
.end method

.method static synthetic access$1800(Ldev/palettelab/PaletteLabPanel;)V
    .registers 1

    .prologue
    .line 51
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->toggleSaved()V

    return-void
.end method

.method static synthetic access$1900(Ldev/palettelab/PaletteLabPanel;)V
    .registers 1

    .prologue
    .line 51
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawEditorLight()V

    return-void
.end method

.method static synthetic access$200(Ldev/palettelab/PaletteLabPanel;ZJ)V
    .registers 4

    .prologue
    .line 51
    invoke-direct {p0, p1, p2, p3}, Ldev/palettelab/PaletteLabPanel;->requestGen(ZJ)V

    return-void
.end method

.method static synthetic access$2000(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/SeekBar;
    .registers 2

    .prologue
    .line 51
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sbL:Landroid/widget/SeekBar;

    return-object v0
.end method

.method static synthetic access$2100(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/SeekBar;
    .registers 2

    .prologue
    .line 51
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sbC:Landroid/widget/SeekBar;

    return-object v0
.end method

.method static synthetic access$2200(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/SeekBar;
    .registers 2

    .prologue
    .line 51
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sbH:Landroid/widget/SeekBar;

    return-object v0
.end method

.method static synthetic access$2300(Ldev/palettelab/PaletteLabPanel;)I
    .registers 2

    .prologue
    .line 51
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->pv:I

    return v0
.end method

.method static synthetic access$2302(Ldev/palettelab/PaletteLabPanel;I)I
    .registers 2

    .prologue
    .line 51
    iput p1, p0, Ldev/palettelab/PaletteLabPanel;->pv:I

    return p1
.end method

.method static synthetic access$2400(Ldev/palettelab/PaletteLabPanel;Ljava/lang/String;)V
    .registers 2

    .prologue
    .line 51
    invoke-direct {p0, p1}, Ldev/palettelab/PaletteLabPanel;->copy(Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$2500(Ldev/palettelab/PaletteLabPanel;Ljava/lang/String;Ljava/lang/String;[B)V
    .registers 4

    .prologue
    .line 51
    invoke-direct {p0, p1, p2, p3}, Ldev/palettelab/PaletteLabPanel;->saveFile(Ljava/lang/String;Ljava/lang/String;[B)V

    return-void
.end method

.method static synthetic access$2600(Ldev/palettelab/PaletteLabPanel;)[B
    .registers 2

    .prologue
    .line 51
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->pngBytes()[B

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$2700(Ldev/palettelab/PaletteLabPanel;)Ljava/lang/String;
    .registers 2

    .prologue
    .line 51
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->savedJson()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$2800(Ldev/palettelab/PaletteLabPanel;)V
    .registers 1

    .prologue
    .line 51
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->showAbout()V

    return-void
.end method

.method static synthetic access$2900(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/ListView;
    .registers 2

    .prologue
    .line 51
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    return-object v0
.end method

.method static synthetic access$300(Ldev/palettelab/PaletteLabPanel;)Landroid/os/Handler;
    .registers 2

    .prologue
    .line 51
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->ui:Landroid/os/Handler;

    return-object v0
.end method

.method static synthetic access$3000(Ldev/palettelab/PaletteLabPanel;)Ljava/util/List;
    .registers 2

    .prologue
    .line 51
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    return-object v0
.end method

.method static synthetic access$3100(Ldev/palettelab/PaletteLabPanel;)V
    .registers 1

    .prologue
    .line 51
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->persistSaved()V

    return-void
.end method

.method static synthetic access$3200(Ldev/palettelab/PaletteLabPanel;)V
    .registers 1

    .prologue
    .line 51
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->refreshSaved()V

    return-void
.end method

.method static synthetic access$3300(Ldev/palettelab/PaletteLabPanel;)I
    .registers 2

    .prologue
    .line 51
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->genSeq:I

    return v0
.end method

.method static synthetic access$3400(Ldev/palettelab/PaletteLabPanel;)Ljava/util/Map;
    .registers 2

    .prologue
    .line 51
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cache:Ljava/util/Map;

    return-object v0
.end method

.method static synthetic access$3500(Ldev/palettelab/PaletteLabPanel;Ljava/util/List;Z)V
    .registers 3

    .prologue
    .line 51
    invoke-direct {p0, p1, p2}, Ldev/palettelab/PaletteLabPanel;->applyGen(Ljava/util/List;Z)V

    return-void
.end method

.method static synthetic access$3602(Ldev/palettelab/PaletteLabPanel;Z)Z
    .registers 2

    .prologue
    .line 51
    iput-boolean p1, p0, Ldev/palettelab/PaletteLabPanel;->busy:Z

    return p1
.end method

.method static synthetic access$3702(Ldev/palettelab/PaletteLabPanel;Ljava/lang/String;)Ljava/lang/String;
    .registers 2

    .prologue
    .line 51
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel;->mood:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic access$3800(Ldev/palettelab/PaletteLabPanel;)V
    .registers 1

    .prologue
    .line 51
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawChips()V

    return-void
.end method

.method static synthetic access$3902(Ldev/palettelab/PaletteLabPanel;I)I
    .registers 2

    .prologue
    .line 51
    iput p1, p0, Ldev/palettelab/PaletteLabPanel;->size:I

    return p1
.end method

.method static synthetic access$400(Ldev/palettelab/PaletteLabPanel;I)V
    .registers 2

    .prologue
    .line 51
    invoke-direct {p0, p1}, Ldev/palettelab/PaletteLabPanel;->showPage(I)V

    return-void
.end method

.method static synthetic access$4000(Ldev/palettelab/PaletteLabPanel;F)I
    .registers 3

    .prologue
    .line 51
    invoke-direct {p0, p1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v0

    return v0
.end method

.method static synthetic access$4100(Ldev/palettelab/PaletteLabPanel;IIFIIII)Landroid/widget/LinearLayout$LayoutParams;
    .registers 9

    .prologue
    .line 51
    invoke-direct/range {p0 .. p7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$500(Ldev/palettelab/PaletteLabPanel;)Z
    .registers 2

    .prologue
    .line 51
    iget-boolean v0, p0, Ldev/palettelab/PaletteLabPanel;->setting:Z

    return v0
.end method

.method static synthetic access$600(Ldev/palettelab/PaletteLabPanel;Ljava/lang/String;Z)V
    .registers 3

    .prologue
    .line 51
    invoke-direct {p0, p1, p2}, Ldev/palettelab/PaletteLabPanel;->setBase(Ljava/lang/String;Z)V

    return-void
.end method

.method static synthetic access$700(Ldev/palettelab/PaletteLabPanel;)Landroid/app/Activity;
    .registers 2

    .prologue
    .line 51
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->host:Landroid/app/Activity;

    return-object v0
.end method

.method static synthetic access$800(Ldev/palettelab/PaletteLabPanel;FF)V
    .registers 3

    .prologue
    .line 51
    invoke-direct {p0, p1, p2}, Ldev/palettelab/PaletteLabPanel;->samplePhoto(FF)V

    return-void
.end method

.method static synthetic access$902(Ldev/palettelab/PaletteLabPanel;I)I
    .registers 2

    .prologue
    .line 51
    iput p1, p0, Ldev/palettelab/PaletteLabPanel;->shown:I

    return p1
.end method

.method static synthetic access$912(Ldev/palettelab/PaletteLabPanel;I)I
    .registers 3

    .prologue
    .line 51
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->shown:I

    add-int/2addr v0, p1

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->shown:I

    return v0
.end method

.method private applyBaseVisuals()V
    .registers 5

    .prologue
    const/4 v1, 0x0

    .line 435
    :try_start_1
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->base:Ljava/lang/String;

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->accent:I
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_9} :catch_50

    .line 436
    :goto_9
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->base:Ljava/lang/String;

    invoke-static {v0}, Ldev/palettelab/PaletteCore;->inkIsBlack(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_57

    const/high16 v0, -0x1000000

    :goto_13
    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->onAccent:I

    .line 437
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->baseSwatch:Landroid/view/View;

    if-eqz v0, :cond_26

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->baseSwatch:Landroid/view/View;

    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->accent:I

    const/high16 v3, 0x41400000    # 12.0f

    invoke-direct {p0, v2, v3}, Ldev/palettelab/PaletteLabPanel;->rr(IF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 438
    :cond_26
    const/4 v0, 0x1

    iput-boolean v0, p0, Ldev/palettelab/PaletteLabPanel;->setting:Z

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->hexField:Landroid/widget/EditText;

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->base:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iput-boolean v1, p0, Ldev/palettelab/PaletteLabPanel;->setting:Z

    .line 439
    :goto_36
    const/4 v0, 0x3

    if-ge v1, v0, :cond_5d

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->tabs:[Landroid/widget/TextView;

    aget-object v0, v0, v1

    if-eqz v0, :cond_4c

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->tabs:[Landroid/widget/TextView;

    aget-object v2, v0, v1

    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->page:I

    if-ne v1, v0, :cond_59

    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->accent:I

    :goto_49
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_4c
    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_36

    .line 435
    :catch_50
    move-exception v0

    const v0, -0x1ac6cb

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->accent:I

    goto :goto_9

    .line 436
    :cond_57
    const/4 v0, -0x1

    goto :goto_13

    .line 439
    :cond_59
    const v0, -0x65635b

    goto :goto_49

    .line 440
    :cond_5d
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawChips()V

    .line 441
    return-void
.end method

.method private applyGen(Ljava/util/List;Z)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List",
            "<",
            "Ldev/palettelab/PaletteCore$Palette;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    const/4 v2, 0x0

    .line 479
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel;->all:Ljava/util/List;

    .line 480
    const/16 v0, 0x28

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->shown:I

    .line 481
    if-eqz p2, :cond_24

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_24

    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/palettelab/PaletteCore$Palette;

    iget-object v0, v0, Ldev/palettelab/PaletteCore$Palette;->cols:[Ljava/lang/String;

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    iput v2, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    .line 482
    :cond_24
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->refreshDiscover()V

    .line 483
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->page:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_2f

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawEditor()V

    .line 484
    :cond_2f
    return-void
.end method

.method private buildDiscover()Landroid/view/View;
    .registers 12

    .prologue
    .line 189
    new-instance v8, Landroid/widget/LinearLayout;

    invoke-direct {v8, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 190
    const/4 v0, 0x1

    invoke-virtual {v8, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 191
    const/high16 v0, 0x41800000    # 16.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v0

    const/high16 v1, 0x41800000    # 16.0f

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/high16 v2, 0x41800000    # 16.0f

    invoke-direct {p0, v2}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/high16 v3, 0x40800000    # 4.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    invoke-virtual {v8, v0, v1, v2, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 192
    const-string v0, "Palette Lab"

    const v1, -0x121213

    const/high16 v2, 0x41d00000    # 26.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v0

    invoke-virtual {v8, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 193
    const-string v0, "Pick one color. Get palettes that contain it."

    const v1, -0x65635b

    const/high16 v2, 0x41600000    # 14.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v9

    const/4 v1, -0x2

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x2

    const/4 v6, 0x0

    const/16 v7, 0xc

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v8, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 195
    new-instance v9, Landroid/widget/LinearLayout;

    invoke-direct {v9, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 196
    const/16 v0, 0x10

    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 197
    new-instance v0, Landroid/view/View;

    invoke-direct {v0, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->baseSwatch:Landroid/view/View;

    .line 198
    iget-object v10, p0, Ldev/palettelab/PaletteLabPanel;->baseSwatch:Landroid/view/View;

    const/high16 v0, 0x42400000    # 48.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/high16 v0, 0x42400000    # 48.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0xa

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 199
    new-instance v0, Landroid/widget/EditText;

    invoke-direct {v0, p0}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->hexField:Landroid/widget/EditText;

    .line 200
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->hexField:Landroid/widget/EditText;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setSingleLine(Z)V

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->hexField:Landroid/widget/EditText;

    const v1, -0x121213

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setTextColor(I)V

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->hexField:Landroid/widget/EditText;

    const/high16 v1, 0x41900000    # 18.0f

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setTextSize(F)V

    .line 201
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->hexField:Landroid/widget/EditText;

    const v1, 0x81001

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setInputType(I)V

    .line 202
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->hexField:Landroid/widget/EditText;

    const v1, -0xd9d8d3

    const/high16 v2, 0x41200000    # 10.0f

    invoke-direct {p0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->rr(IF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 203
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->hexField:Landroid/widget/EditText;

    const/high16 v1, 0x41400000    # 12.0f

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/high16 v2, 0x41000000    # 8.0f

    invoke-direct {p0, v2}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/high16 v3, 0x41400000    # 12.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    const/high16 v4, 0x41000000    # 8.0f

    invoke-direct {p0, v4}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v4

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/widget/EditText;->setPadding(IIII)V

    .line 204
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->hexField:Landroid/widget/EditText;

    new-instance v1, Ldev/palettelab/PaletteLabPanel$4;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteLabPanel$4;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 217
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->hexField:Landroid/widget/EditText;

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, 0x0

    const/high16 v3, 0x42400000    # 48.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {v1, v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v9, v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 218
    const-string v0, "Photo"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$5;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$5;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v10

    const/4 v1, -0x2

    const/high16 v0, 0x42400000    # 48.0f

    .line 224
    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/4 v3, 0x0

    const/16 v4, 0x8

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    .line 218
    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 225
    invoke-virtual {v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 227
    const-string v0, "Quick pick"

    const v1, -0x65635b

    const/high16 v2, 0x41400000    # 12.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v9

    const/4 v1, -0x2

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v8, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 228
    const/16 v0, 0x168

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->seek(I)Landroid/widget/SeekBar;

    move-result-object v0

    const/16 v1, 0x64

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->seek(I)Landroid/widget/SeekBar;

    move-result-object v1

    const/16 v2, 0x64

    invoke-direct {p0, v2}, Ldev/palettelab/PaletteLabPanel;->seek(I)Landroid/widget/SeekBar;

    move-result-object v2

    .line 229
    new-instance v3, Ldev/palettelab/PaletteLabPanel$6;

    invoke-direct {v3, p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel$6;-><init>(Ldev/palettelab/PaletteLabPanel;Landroid/widget/SeekBar;Landroid/widget/SeekBar;Landroid/widget/SeekBar;)V

    .line 238
    invoke-virtual {v0, v3}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    invoke-virtual {v1, v3}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    invoke-virtual {v2, v3}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 239
    const/16 v3, 0x4b

    invoke-virtual {v1, v3}, Landroid/widget/SeekBar;->setProgress(I)V

    const/16 v3, 0x5a

    invoke-virtual {v2, v3}, Landroid/widget/SeekBar;->setProgress(I)V

    .line 240
    invoke-virtual {v8, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    invoke-virtual {v8, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    invoke-virtual {v8, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 242
    new-instance v0, Landroid/widget/ImageView;

    invoke-direct {v0, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->photo:Landroid/widget/ImageView;

    .line 243
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->photo:Landroid/widget/ImageView;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setAdjustViewBounds(Z)V

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->photo:Landroid/widget/ImageView;

    const/high16 v1, 0x43820000    # 260.0f

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setMaxHeight(I)V

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->photo:Landroid/widget/ImageView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 244
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->photo:Landroid/widget/ImageView;

    sget-object v1, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 245
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->photo:Landroid/widget/ImageView;

    new-instance v1, Ldev/palettelab/PaletteLabPanel$7;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteLabPanel$7;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 251
    iget-object v9, p0, Ldev/palettelab/PaletteLabPanel;->photo:Landroid/widget/ImageView;

    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xa

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v8, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 253
    new-instance v9, Landroid/widget/HorizontalScrollView;

    invoke-direct {v9, p0}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;)V

    .line 254
    const/4 v0, 0x0

    invoke-virtual {v9, v0}, Landroid/widget/HorizontalScrollView;->setHorizontalScrollBarEnabled(Z)V

    .line 255
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->moodRow:Landroid/widget/LinearLayout;

    .line 256
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->moodRow:Landroid/widget/LinearLayout;

    invoke-virtual {v9, v0}, Landroid/widget/HorizontalScrollView;->addView(Landroid/view/View;)V

    .line 257
    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v8, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 258
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sizeRow:Landroid/widget/LinearLayout;

    .line 259
    iget-object v9, p0, Ldev/palettelab/PaletteLabPanel;->sizeRow:Landroid/widget/LinearLayout;

    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v8, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 260
    const-string v0, ""

    const v1, -0x65635b

    const/high16 v2, 0x41400000    # 12.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->countText:Landroid/widget/TextView;

    .line 261
    iget-object v9, p0, Ldev/palettelab/PaletteLabPanel;->countText:Landroid/widget/TextView;

    const/4 v1, -0x2

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xa

    const/4 v6, 0x0

    const/4 v7, 0x6

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v8, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 263
    new-instance v0, Landroid/widget/ListView;

    invoke-direct {v0, p0}, Landroid/widget/ListView;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    .line 264
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setDivider(Landroid/graphics/drawable/Drawable;)V

    .line 265
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    const v1, -0xefeeec

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setBackgroundColor(I)V

    .line 266
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-virtual {v0, v8, v1, v2}, Landroid/widget/ListView;->addHeaderView(Landroid/view/View;Ljava/lang/Object;Z)V

    .line 267
    const-string v0, "Show more"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$8;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$8;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->moreBtn:Landroid/widget/TextView;

    .line 268
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 269
    const/high16 v1, 0x41800000    # 16.0f

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/high16 v2, 0x41000000    # 8.0f

    invoke-direct {p0, v2}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/high16 v3, 0x41800000    # 16.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    const/high16 v4, 0x41800000    # 16.0f

    invoke-direct {p0, v4}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v4

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/widget/FrameLayout;->setPadding(IIII)V

    .line 270
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->moreBtn:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    .line 271
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-virtual {v1, v0, v2, v3}, Landroid/widget/ListView;->addFooterView(Landroid/view/View;Ljava/lang/Object;Z)V

    .line 272
    new-instance v0, Ldev/palettelab/PaletteLabPanel$RowAdapter;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Ldev/palettelab/PaletteLabPanel$RowAdapter;-><init>(Ldev/palettelab/PaletteLabPanel;Ldev/palettelab/PaletteLabPanel$1;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    .line 273
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->discoverAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 274
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    new-instance v1, Ldev/palettelab/PaletteLabPanel$9;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteLabPanel$9;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 280
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawChips()V

    .line 281
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    return-object v0
.end method

.method private buildEditor()Landroid/view/View;
    .registers 14

    .prologue
    .line 291
    new-instance v8, Landroid/widget/ScrollView;

    invoke-direct {v8, p0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 292
    const v0, -0xefeeec

    invoke-virtual {v8, v0}, Landroid/widget/ScrollView;->setBackgroundColor(I)V

    .line 293
    new-instance v9, Landroid/widget/LinearLayout;

    invoke-direct {v9, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 294
    const/4 v0, 0x1

    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 295
    const/high16 v0, 0x41800000    # 16.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v0

    const/high16 v1, 0x41800000    # 16.0f

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/high16 v2, 0x41800000    # 16.0f

    invoke-direct {p0, v2}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    invoke-virtual {v9, v0, v1, v2, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 296
    invoke-virtual {v8, v9}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 297
    const-string v0, "Editor"

    const v1, -0x121213

    const/high16 v2, 0x41c00000    # 24.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v0

    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 298
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->swatchRow:Landroid/widget/LinearLayout;

    .line 299
    iget-object v10, p0, Ldev/palettelab/PaletteLabPanel;->swatchRow:Landroid/widget/LinearLayout;

    const/4 v1, -0x1

    const/high16 v0, 0x42a80000    # 84.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xa

    const/4 v6, 0x0

    const/16 v7, 0x8

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 301
    new-instance v10, Landroid/widget/LinearLayout;

    invoke-direct {v10, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 302
    const-string v0, "\u25c0"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$10;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$10;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v11

    const/high16 v0, 0x42600000    # 56.0f

    .line 304
    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x8

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    .line 302
    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 305
    const-string v0, "\u25b6"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$11;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$11;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v11

    const/high16 v0, 0x42600000    # 56.0f

    .line 307
    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x8

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    .line 305
    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 308
    const-string v0, "\u2606 Save"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$12;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$12;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->starBtn:Landroid/widget/TextView;

    .line 309
    iget-object v11, p0, Ldev/palettelab/PaletteLabPanel;->starBtn:Landroid/widget/TextView;

    const/4 v1, -0x2

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/16 v4, 0x8

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 310
    invoke-virtual {v9, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 312
    new-instance v0, Landroid/widget/EditText;

    invoke-direct {v0, p0}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    .line 313
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setSingleLine(Z)V

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    const v1, -0x121213

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setTextColor(I)V

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    const/high16 v1, 0x41800000    # 16.0f

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setTextSize(F)V

    .line 314
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    const v1, -0xd9d8d3

    const/high16 v2, 0x41200000    # 10.0f

    invoke-direct {p0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->rr(IF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setBackground(Landroid/graphics/drawable/Drawable;)V

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    const/high16 v1, 0x41400000    # 12.0f

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/high16 v2, 0x41000000    # 8.0f

    invoke-direct {p0, v2}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/high16 v3, 0x41400000    # 12.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    const/high16 v4, 0x41000000    # 8.0f

    invoke-direct {p0, v4}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v4

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/widget/EditText;->setPadding(IIII)V

    .line 315
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    const v1, 0x80001

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setInputType(I)V

    .line 316
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    new-instance v1, Ldev/palettelab/PaletteLabPanel$13;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteLabPanel$13;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 325
    iget-object v10, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    const/4 v1, -0x1

    const/high16 v0, 0x42400000    # 48.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xa

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 326
    const-string v0, "Lightness"

    const v1, -0x65635b

    const/high16 v2, 0x41400000    # 12.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v10

    const/4 v1, -0x2

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xa

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 327
    const/16 v0, 0x3e8

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->seek(I)Landroid/widget/SeekBar;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sbL:Landroid/widget/SeekBar;

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sbL:Landroid/widget/SeekBar;

    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 328
    const-string v0, "Saturation"

    const v1, -0x65635b

    const/high16 v2, 0x41400000    # 12.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v0

    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 329
    const/16 v0, 0x3e8

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->seek(I)Landroid/widget/SeekBar;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sbC:Landroid/widget/SeekBar;

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sbC:Landroid/widget/SeekBar;

    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 330
    const-string v0, "Hue"

    const v1, -0x65635b

    const/high16 v2, 0x41400000    # 12.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v0

    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 331
    const/16 v0, 0x3e8

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->seek(I)Landroid/widget/SeekBar;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sbH:Landroid/widget/SeekBar;

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sbH:Landroid/widget/SeekBar;

    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 332
    new-instance v0, Ldev/palettelab/PaletteLabPanel$14;

    invoke-direct {v0, p0}, Ldev/palettelab/PaletteLabPanel$14;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    .line 342
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->sbL:Landroid/widget/SeekBar;

    invoke-virtual {v1, v0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->sbC:Landroid/widget/SeekBar;

    invoke-virtual {v1, v0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->sbH:Landroid/widget/SeekBar;

    invoke-virtual {v1, v0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 344
    const-string v0, "Preview"

    const v1, -0x65635b

    const/high16 v2, 0x41400000    # 12.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v10

    const/4 v1, -0x2

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x10

    const/4 v6, 0x0

    const/4 v7, 0x4

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 345
    new-instance v0, Ldev/palettelab/PreviewView;

    invoke-direct {v0, p0}, Ldev/palettelab/PreviewView;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->preview:Ldev/palettelab/PreviewView;

    .line 346
    iget-object v10, p0, Ldev/palettelab/PaletteLabPanel;->preview:Ldev/palettelab/PreviewView;

    const/4 v1, -0x1

    const/high16 v0, 0x433e0000    # 190.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 347
    new-instance v10, Landroid/widget/LinearLayout;

    invoke-direct {v10, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 348
    const/16 v0, 0x10

    invoke-virtual {v10, v0}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 349
    const-string v0, "\u25c0"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$15;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$15;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v11

    const/high16 v0, 0x42600000    # 56.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x8

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 350
    const-string v0, ""

    const v1, -0x65635b

    const/high16 v2, 0x41500000    # 13.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pvName:Landroid/widget/TextView;

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pvName:Landroid/widget/TextView;

    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 351
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pvName:Landroid/widget/TextView;

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, 0x0

    const/4 v3, -0x2

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {v1, v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v10, v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 352
    const-string v0, "\u25b6"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$16;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$16;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v11

    const/high16 v0, 0x42600000    # 56.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/16 v4, 0x8

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 353
    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 355
    const-string v0, "Export"

    const v1, -0x65635b

    const/high16 v2, 0x41400000    # 12.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v10

    const/4 v1, -0x2

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x10

    const/4 v6, 0x0

    const/4 v7, 0x4

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 356
    new-instance v10, Landroid/widget/LinearLayout;

    invoke-direct {v10, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    new-instance v11, Landroid/widget/LinearLayout;

    invoke-direct {v11, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 357
    const-string v0, "HEX"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$17;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$17;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v12

    const/4 v1, 0x0

    const/4 v2, -0x2

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x6

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 358
    const-string v0, "CSS"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$18;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$18;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v12

    const/4 v1, 0x0

    const/4 v2, -0x2

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x6

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 359
    const-string v0, "After Effects"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$19;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$19;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v12

    const/4 v1, 0x0

    const/4 v2, -0x2

    const v3, 0x3fcccccd    # 1.6f

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 360
    const-string v0, "Save .ase"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$20;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$20;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v12

    const/4 v1, 0x0

    const/4 v2, -0x2

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x6

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v11, v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 361
    const-string v0, "Save PNG"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$21;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$21;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v12

    const/4 v1, 0x0

    const/4 v2, -0x2

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v11, v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 362
    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x6

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 363
    invoke-virtual {v9, v11}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 364
    return-object v8
.end method

.method private buildSaved()Landroid/view/View;
    .registers 15

    .prologue
    const/4 v13, 0x0

    const/high16 v3, 0x41800000    # 16.0f

    const/high16 v12, 0x3f800000    # 1.0f

    const/4 v1, -0x2

    const/4 v4, 0x0

    .line 368
    new-instance v11, Landroid/widget/LinearLayout;

    invoke-direct {v11, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 369
    const/4 v0, 0x1

    invoke-virtual {v11, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 370
    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v0

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    const/high16 v5, 0x41000000    # 8.0f

    invoke-direct {p0, v5}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v5

    invoke-virtual {v11, v0, v2, v3, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 371
    const-string v0, "Saved"

    const v2, -0x121213

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-direct {p0, v0, v2, v3}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v0

    invoke-virtual {v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 372
    const-string v0, "Tap to open. Long-press to delete. Up to 200."

    const v2, -0x65635b

    const/high16 v3, 0x41500000    # 13.0f

    invoke-direct {p0, v0, v2, v3}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v8

    const/4 v3, 0x0

    const/4 v5, 0x2

    const/16 v7, 0xa

    move-object v0, p0

    move v2, v1

    move v6, v4

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v11, v8, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 373
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 374
    const-string v2, "Export JSON"

    new-instance v3, Ldev/palettelab/PaletteLabPanel$22;

    invoke-direct {v3, p0}, Ldev/palettelab/PaletteLabPanel$22;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v2, v4, v3}, Ldev/palettelab/PaletteLabPanel;->pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v2

    const/4 v9, 0x6

    move-object v3, p0

    move v5, v1

    move v6, v12

    move v7, v4

    move v8, v4

    move v10, v4

    .line 376
    invoke-direct/range {v3 .. v10}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 374
    invoke-virtual {v0, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 377
    const-string v2, "Import JSON"

    new-instance v3, Ldev/palettelab/PaletteLabPanel$23;

    invoke-direct {v3, p0}, Ldev/palettelab/PaletteLabPanel$23;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v2, v4, v3}, Ldev/palettelab/PaletteLabPanel;->pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v2

    const/4 v9, 0x6

    move-object v3, p0

    move v5, v1

    move v6, v12

    move v7, v4

    move v8, v4

    move v10, v4

    .line 383
    invoke-direct/range {v3 .. v10}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 377
    invoke-virtual {v0, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 384
    const-string v2, "About"

    new-instance v3, Ldev/palettelab/PaletteLabPanel$24;

    invoke-direct {v3, p0}, Ldev/palettelab/PaletteLabPanel$24;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v2, v4, v3}, Ldev/palettelab/PaletteLabPanel;->pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v2

    move-object v3, p0

    move v5, v1

    move v6, v12

    move v7, v4

    move v8, v4

    move v9, v4

    move v10, v4

    invoke-direct/range {v3 .. v10}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 385
    invoke-virtual {v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 386
    new-instance v0, Landroid/widget/ListView;

    invoke-direct {v0, p0}, Landroid/widget/ListView;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    .line 387
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    invoke-virtual {v0, v13}, Landroid/widget/ListView;->setDivider(Landroid/graphics/drawable/Drawable;)V

    .line 388
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    const v1, -0xefeeec

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setBackgroundColor(I)V

    .line 389
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    invoke-virtual {v0, v11, v13, v4}, Landroid/widget/ListView;->addHeaderView(Landroid/view/View;Ljava/lang/Object;Z)V

    .line 390
    new-instance v0, Ldev/palettelab/PaletteLabPanel$RowAdapter;

    invoke-direct {v0, p0, v13}, Ldev/palettelab/PaletteLabPanel$RowAdapter;-><init>(Ldev/palettelab/PaletteLabPanel;Ldev/palettelab/PaletteLabPanel$1;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    .line 391
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->savedAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 392
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    new-instance v1, Ldev/palettelab/PaletteLabPanel$25;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteLabPanel$25;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 398
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    new-instance v1, Ldev/palettelab/PaletteLabPanel$26;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteLabPanel$26;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 410
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    return-object v0
.end method

.method private buildUi()V
    .registers 12

    .prologue
    const/4 v10, -0x2

    const/high16 v9, 0x3f800000    # 1.0f

    const/4 v8, 0x1

    const/4 v7, -0x1

    const/4 v0, 0x0

    .line 162
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 163
    invoke-virtual {v2, v8}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 164
    const v1, -0xefeeec

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->setBackgroundColor(I)V

    .line 165
    new-instance v1, Landroid/widget/FrameLayout;

    invoke-direct {v1, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v1, p0, Ldev/palettelab/PaletteLabPanel;->content:Landroid/widget/FrameLayout;

    .line 166
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->content:Landroid/widget/FrameLayout;

    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v3, v7, v0, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v2, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 168
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 169
    const v1, -0xe4e3e0

    invoke-virtual {v3, v1}, Landroid/widget/LinearLayout;->setBackgroundColor(I)V

    .line 170
    const/4 v1, 0x3

    new-array v4, v1, [Ljava/lang/String;

    const-string v1, "Discover"

    aput-object v1, v4, v0

    const-string v1, "Editor"

    aput-object v1, v4, v8

    const/4 v1, 0x2

    const-string v5, "Saved"

    aput-object v5, v4, v1

    move v1, v0

    .line 171
    :goto_41
    const/4 v5, 0x3

    if-ge v1, v5, :cond_78

    .line 173
    new-instance v5, Landroid/widget/TextView;

    invoke-direct {v5, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 174
    aget-object v6, v4, v1

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/16 v6, 0x11

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setGravity(I)V

    const/high16 v6, 0x41600000    # 14.0f

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setTextSize(F)V

    .line 175
    const/high16 v6, 0x42500000    # 52.0f

    invoke-direct {p0, v6}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v6

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setMinHeight(I)V

    .line 176
    new-instance v6, Ldev/palettelab/PaletteLabPanel$3;

    invoke-direct {v6, p0, v1}, Ldev/palettelab/PaletteLabPanel$3;-><init>(Ldev/palettelab/PaletteLabPanel;I)V

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 177
    iget-object v6, p0, Ldev/palettelab/PaletteLabPanel;->tabs:[Landroid/widget/TextView;

    aput-object v5, v6, v1

    .line 178
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v6, v0, v10, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v3, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 171
    add-int/lit8 v1, v1, 0x1

    goto :goto_41

    .line 180
    :cond_78
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v1, v7, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v3, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 181
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->pages:[Landroid/view/View;

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->buildDiscover()Landroid/view/View;

    move-result-object v3

    aput-object v3, v1, v0

    .line 182
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->pages:[Landroid/view/View;

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->buildEditor()Landroid/view/View;

    move-result-object v3

    aput-object v3, v1, v8

    .line 183
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->pages:[Landroid/view/View;

    const/4 v3, 0x2

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->buildSaved()Landroid/view/View;

    move-result-object v4

    aput-object v4, v1, v3

    .line 184
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->pages:[Landroid/view/View;

    array-length v3, v1

    :goto_9c
    if-ge v0, v3, :cond_ad

    aget-object v4, v1, v0

    iget-object v5, p0, Ldev/palettelab/PaletteLabPanel;->content:Landroid/widget/FrameLayout;

    new-instance v6, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v6, v7, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v5, v4, v6}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_9c

    .line 185
    :cond_ad
    iput-object v2, p0, Ldev/palettelab/PaletteLabPanel;->rootView:Landroid/view/View;

    .line 186
    return-void
.end method

.method private copy(Ljava/lang/String;)V
    .registers 4

    .prologue
    .line 627
    const-string v0, "clipboard"

    invoke-virtual {p0, v0}, Ldev/palettelab/PaletteLabPanel;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/ClipboardManager;

    .line 628
    const-string v1, "palette"

    invoke-static {v1, p1}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 629
    const-string v0, "Copied"

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 630
    return-void
.end method

.method private dp(F)F
    .registers 3

    .prologue
    .line 97
    invoke-virtual {p0}, Ldev/palettelab/PaletteLabPanel;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v0, p1

    return v0
.end method

.method private dpi(F)I
    .registers 4

    .prologue
    .line 98
    invoke-direct {p0, p1}, Ldev/palettelab/PaletteLabPanel;->dp(F)F

    move-result v0

    const/high16 v1, 0x3f000000    # 0.5f

    add-float/2addr v0, v1

    float-to-int v0, v0

    return v0
.end method

.method private drawChips()V
    .registers 14

    .prologue
    const/4 v6, 0x6

    const/4 v3, 0x0

    const/4 v1, -0x2

    const/4 v4, 0x0

    .line 506
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->moodRow:Landroid/widget/LinearLayout;

    if-nez v0, :cond_9

    .line 519
    :cond_8
    return-void

    .line 507
    :cond_9
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->moodRow:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sizeRow:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    .line 508
    sget-object v9, Ldev/palettelab/PaletteCore;->MOODS:[Ljava/lang/String;

    array-length v10, v9

    move v8, v4

    :goto_17
    if-ge v8, v10, :cond_3b

    aget-object v0, v9, v8

    .line 509
    iget-object v11, p0, Ldev/palettelab/PaletteLabPanel;->moodRow:Landroid/widget/LinearLayout;

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->mood:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    new-instance v5, Ldev/palettelab/PaletteLabPanel$28;

    invoke-direct {v5, p0, v0}, Ldev/palettelab/PaletteLabPanel$28;-><init>(Ldev/palettelab/PaletteLabPanel;Ljava/lang/String;)V

    invoke-direct {p0, v0, v2, v5}, Ldev/palettelab/PaletteLabPanel;->pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v12

    move-object v0, p0

    move v2, v1

    move v5, v4

    move v7, v4

    .line 511
    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    .line 509
    invoke-virtual {v11, v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 508
    add-int/lit8 v0, v8, 0x1

    move v8, v0

    goto :goto_17

    .line 513
    :cond_3b
    const/4 v0, 0x4

    new-array v9, v0, [I

    fill-array-data v9, :array_80

    .line 514
    array-length v10, v9

    move v8, v4

    :goto_43
    if-ge v8, v10, :cond_8

    aget v5, v9, v8

    .line 515
    iget-object v11, p0, Ldev/palettelab/PaletteLabPanel;->sizeRow:Landroid/widget/LinearLayout;

    if-nez v5, :cond_6a

    const-string v0, "Any size"

    :goto_4d
    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->size:I

    if-ne v5, v2, :cond_7e

    const/4 v2, 0x1

    :goto_52
    new-instance v7, Ldev/palettelab/PaletteLabPanel$29;

    invoke-direct {v7, p0, v5}, Ldev/palettelab/PaletteLabPanel$29;-><init>(Ldev/palettelab/PaletteLabPanel;I)V

    invoke-direct {p0, v0, v2, v7}, Ldev/palettelab/PaletteLabPanel;->pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v12

    move-object v0, p0

    move v2, v1

    move v5, v4

    move v7, v4

    .line 517
    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    .line 515
    invoke-virtual {v11, v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 514
    add-int/lit8 v0, v8, 0x1

    move v8, v0

    goto :goto_43

    .line 515
    :cond_6a
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " colors"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_4d

    :cond_7e
    move v2, v4

    goto :goto_52

    .line 513
    :array_80
    .array-data 4
        0x0
        0x4
        0x5
        0x6
    .end array-data
.end method

.method private drawEditor()V
    .registers 12

    .prologue
    const/4 v4, 0x2

    const/4 v2, -0x1

    const/4 v1, 0x0

    .line 522
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-lt v0, v3, :cond_17

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    .line 523
    :cond_17
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->swatchRow:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    move v8, v1

    .line 524
    :goto_1d
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v8, v0, :cond_8a

    .line 526
    new-instance v9, Landroid/widget/TextView;

    invoke-direct {v9, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 527
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 528
    add-int/lit8 v3, v8, 0x1

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v9, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 529
    const/16 v3, 0x11

    invoke-virtual {v9, v3}, Landroid/widget/TextView;->setGravity(I)V

    .line 530
    const/high16 v3, 0x41800000    # 16.0f

    invoke-virtual {v9, v3}, Landroid/widget/TextView;->setTextSize(F)V

    .line 531
    invoke-static {v0}, Ldev/palettelab/PaletteCore;->inkIsBlack(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_88

    const/high16 v3, -0x1000000

    :goto_4d
    invoke-virtual {v9, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 532
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    const/high16 v3, 0x41200000    # 10.0f

    invoke-direct {p0, v0, v3}, Ldev/palettelab/PaletteLabPanel;->rr(IF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    .line 533
    iget v3, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    if-ne v8, v3, :cond_6a

    const/high16 v3, 0x40400000    # 3.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    const v5, -0x121213

    invoke-virtual {v0, v3, v5}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 534
    :cond_6a
    invoke-virtual {v9, v0}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 535
    new-instance v0, Ldev/palettelab/PaletteLabPanel$30;

    invoke-direct {v0, p0, v8}, Ldev/palettelab/PaletteLabPanel$30;-><init>(Ldev/palettelab/PaletteLabPanel;I)V

    invoke-virtual {v9, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 536
    iget-object v10, p0, Ldev/palettelab/PaletteLabPanel;->swatchRow:Landroid/widget/LinearLayout;

    const/high16 v3, 0x3f800000    # 1.0f

    move-object v0, p0

    move v5, v1

    move v6, v4

    move v7, v1

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 524
    add-int/lit8 v0, v8, 0x1

    move v8, v0

    goto :goto_1d

    :cond_88
    move v3, v2

    .line 531
    goto :goto_4d

    .line 538
    :cond_8a
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->syncControls()V

    .line 539
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawEditorLight()V

    .line 540
    return-void
.end method

.method private drawEditorLight()V
    .registers 5

    .prologue
    .line 554
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->swatchRow:Landroid/widget/LinearLayout;

    if-nez v0, :cond_5

    .line 566
    :goto_4
    return-void

    .line 555
    :cond_5
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->swatchRow:Landroid/widget/LinearLayout;

    invoke-virtual {v1}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_51

    .line 556
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->swatchRow:Landroid/widget/LinearLayout;

    iget v1, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    .line 557
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    const/high16 v2, 0x41200000    # 10.0f

    invoke-direct {p0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->rr(IF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    .line 558
    const/high16 v2, 0x40400000    # 3.0f

    invoke-direct {p0, v2}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const v3, -0x121213

    invoke-virtual {v1, v2, v3}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 559
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 560
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Ldev/palettelab/PaletteCore;->inkIsBlack(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_95

    const/high16 v1, -0x1000000

    :goto_4e
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 562
    :cond_51
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->hasFocus()Z

    move-result v0

    if-nez v0, :cond_72

    const/4 v0, 0x1

    iput-boolean v0, p0, Ldev/palettelab/PaletteLabPanel;->setting:Z

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Ldev/palettelab/PaletteLabPanel;->setting:Z

    .line 563
    :cond_72
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->preview:Ldev/palettelab/PreviewView;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->pv:I

    invoke-virtual {v0, v1, v2}, Ldev/palettelab/PreviewView;->set(Ljava/util/List;I)V

    .line 564
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pvName:Landroid/widget/TextView;

    sget-object v1, Ldev/palettelab/PreviewView;->NAMES:[Ljava/lang/String;

    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->pv:I

    aget-object v1, v1, v2

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 565
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->starBtn:Landroid/widget/TextView;

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->isSaved()Z

    move-result v0

    if-eqz v0, :cond_97

    const-string v0, "\u2605 Saved"

    :goto_90
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto/16 :goto_4

    .line 560
    :cond_95
    const/4 v1, -0x1

    goto :goto_4e

    .line 565
    :cond_97
    const-string v0, "\u2606 Save"

    goto :goto_90
.end method

.method private filtered()Ljava/util/List;
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List",
            "<",
            "Ldev/palettelab/PaletteCore$Palette;",
            ">;"
        }
    .end annotation

    .prologue
    .line 487
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 488
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->all:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_b
    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_48

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/palettelab/PaletteCore$Palette;

    .line 489
    iget v3, p0, Ldev/palettelab/PaletteLabPanel;->size:I

    if-eqz v3, :cond_21

    iget v3, v0, Ldev/palettelab/PaletteCore$Palette;->n:I

    iget v4, p0, Ldev/palettelab/PaletteLabPanel;->size:I

    if-ne v3, v4, :cond_b

    .line 490
    :cond_21
    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel;->mood:Ljava/lang/String;

    const-string v4, "All"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_39

    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel;->mood:Ljava/lang/String;

    const-string v4, "Easy to read"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3d

    iget-boolean v3, v0, Ldev/palettelab/PaletteCore$Palette;->readable:Z

    if-eqz v3, :cond_b

    :cond_39
    :goto_39
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_b

    :cond_3d
    iget-object v3, v0, Ldev/palettelab/PaletteCore$Palette;->mood:Ljava/lang/String;

    iget-object v4, p0, Ldev/palettelab/PaletteLabPanel;->mood:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    goto :goto_39

    .line 492
    :cond_48
    return-object v1
.end method

.method private isSaved()Z
    .registers 4

    .prologue
    .line 569
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1c

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    const/4 v0, 0x1

    .line 570
    :goto_1b
    return v0

    :cond_1c
    const/4 v0, 0x0

    goto :goto_1b
.end method

.method private label(Ljava/lang/String;IF)Landroid/widget/TextView;
    .registers 5

    .prologue
    .line 156
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 157
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextColor(I)V

    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextSize(F)V

    .line 158
    return-object v0
.end method

.method private loadPhoto(Landroid/net/Uri;)V
    .registers 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    const/4 v5, 0x0

    const/16 v4, 0x4b0

    const/4 v0, 0x1

    const/4 v3, 0x0

    .line 695
    new-instance v1, Landroid/graphics/BitmapFactory$Options;

    invoke-direct {v1}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 696
    iput-boolean v0, v1, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 697
    invoke-virtual {p0}, Ldev/palettelab/PaletteLabPanel;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v2

    invoke-virtual {v2, p1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object v2

    .line 698
    invoke-static {v2, v5, v1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    invoke-virtual {v2}, Ljava/io/InputStream;->close()V

    .line 700
    :goto_1a
    iget v2, v1, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    div-int/2addr v2, v0

    if-gt v2, v4, :cond_24

    iget v2, v1, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    div-int/2addr v2, v0

    if-le v2, v4, :cond_27

    :cond_24
    mul-int/lit8 v0, v0, 0x2

    goto :goto_1a

    .line 701
    :cond_27
    new-instance v1, Landroid/graphics/BitmapFactory$Options;

    invoke-direct {v1}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    iput v0, v1, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 702
    invoke-virtual {p0}, Ldev/palettelab/PaletteLabPanel;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object v0

    .line 703
    invoke-static {v0, v5, v1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object v1

    iput-object v1, p0, Ldev/palettelab/PaletteLabPanel;->photoBmp:Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 704
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->photoBmp:Landroid/graphics/Bitmap;

    if-nez v0, :cond_4b

    new-instance v0, Ljava/lang/Exception;

    const-string v1, "decode"

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    .line 705
    :cond_4b
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->photo:Landroid/widget/ImageView;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->photoBmp:Landroid/graphics/Bitmap;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 706
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->photo:Landroid/widget/ImageView;

    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 707
    const-string v0, "Tap the photo to pick a color"

    invoke-static {p0, v0, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 708
    return-void
.end method

.method private loadSaved()V
    .registers 4

    .prologue
    .line 598
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 599
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->prefs:Landroid/content/SharedPreferences;

    const-string v1, "saved"

    const-string v2, "[]"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->mergeSaved(Ljava/lang/String;Z)Z

    .line 600
    return-void
.end method

.method private lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;
    .registers 13

    .prologue
    .line 150
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v0, p1, p2, p3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 151
    int-to-float v1, p4

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    int-to-float v2, p5

    invoke-direct {p0, v2}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    int-to-float v3, p6

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    int-to-float v4, p7

    invoke-direct {p0, v4}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v4

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;->setMargins(IIII)V

    .line 152
    return-object v0
.end method

.method private mergeSaved(Ljava/lang/String;Z)Z
    .registers 13

    .prologue
    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 605
    :try_start_2
    new-instance v4, Lorg/json/JSONArray;

    invoke-direct {v4, p1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 606
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    move v3, v1

    .line 607
    :goto_d
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    move-result v2

    if-ge v3, v2, :cond_4f

    .line 608
    invoke-virtual {v4, v3}, Lorg/json/JSONArray;->optJSONArray(I)Lorg/json/JSONArray;

    move-result-object v6

    .line 609
    if-eqz v6, :cond_1f

    invoke-virtual {v6}, Lorg/json/JSONArray;->length()I

    move-result v2

    if-nez v2, :cond_23

    .line 607
    :cond_1f
    :goto_1f
    add-int/lit8 v2, v3, 0x1

    move v3, v2

    goto :goto_d

    .line 610
    :cond_23
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    move v2, v1

    .line 612
    :goto_29
    invoke-virtual {v6}, Lorg/json/JSONArray;->length()I

    move-result v8

    if-ge v2, v8, :cond_76

    .line 613
    const-string v8, ""

    invoke-virtual {v6, v2, v8}, Lorg/json/JSONArray;->optString(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 614
    invoke-static {v8}, Ldev/palettelab/PaletteCore;->validHex(Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_45

    move v2, v1

    .line 617
    :goto_3c
    if-eqz v2, :cond_1f

    invoke-interface {v5, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1f

    .line 622
    :catch_42
    move-exception v0

    move v0, v1

    :cond_44
    return v0

    .line 615
    :cond_45
    invoke-virtual {v8}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v8

    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 612
    add-int/lit8 v2, v2, 0x1

    goto :goto_29

    .line 619
    :cond_4f
    if-eqz p2, :cond_70

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v5, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    iput-object v5, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    .line 620
    :goto_58
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    const/16 v3, 0xc8

    if-le v2, v3, :cond_44

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-interface {v2, v3}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    goto :goto_58

    .line 619
    :cond_70
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v2, v5}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z
    :try_end_75
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_75} :catch_42

    goto :goto_58

    :cond_76
    move v2, v0

    goto :goto_3c
.end method

.method private openInEditor(Ljava/util/List;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List",
            "<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 429
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    .line 430
    const/4 v0, 0x0

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    .line 431
    const/4 v0, 0x1

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->showPage(I)V

    .line 432
    return-void
.end method

.method private persistSaved()V
    .registers 4

    .prologue
    .line 595
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->prefs:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "saved"

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->savedJson()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method private pill(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;
    .registers 9

    .prologue
    const/high16 v4, 0x41200000    # 10.0f

    const/high16 v3, 0x41600000    # 14.0f

    .line 133
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 134
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 135
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextSize(F)V

    .line 136
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 137
    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    invoke-direct {p0, v4}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    invoke-direct {p0, v4}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v4

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 138
    const/high16 v1, 0x42300000    # 44.0f

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setMinHeight(I)V

    .line 139
    invoke-direct {p0, v0, p2}, Ldev/palettelab/PaletteLabPanel;->stylePill(Landroid/widget/TextView;Z)V

    .line 140
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 141
    return-object v0
.end method

.method private pngBytes()[B
    .registers 11

    .prologue
    .line 640
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v8

    .line 641
    mul-int/lit16 v0, v8, 0xf0

    const/16 v1, 0xf0

    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v9

    .line 642
    new-instance v0, Landroid/graphics/Canvas;

    invoke-direct {v0, v9}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 643
    new-instance v5, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v5, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 644
    const/high16 v1, 0x41b00000    # 22.0f

    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    sget-object v1, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 645
    const/4 v1, 0x0

    move v7, v1

    :goto_27
    if-ge v7, v8, :cond_66

    .line 646
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object v6, v1

    check-cast v6, Ljava/lang/String;

    .line 647
    invoke-static {v6}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 648
    mul-int/lit16 v1, v7, 0xf0

    int-to-float v1, v1

    const/4 v2, 0x0

    mul-int/lit16 v3, v7, 0xf0

    add-int/lit16 v3, v3, 0xf0

    int-to-float v3, v3

    const/high16 v4, 0x43700000    # 240.0f

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 649
    invoke-static {v6}, Ldev/palettelab/PaletteCore;->inkIsBlack(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_64

    const/high16 v1, -0x1000000

    :goto_4f
    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 650
    invoke-virtual {v6}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v1

    mul-int/lit16 v2, v7, 0xf0

    add-int/lit8 v2, v2, 0x10

    int-to-float v2, v2

    const/high16 v3, 0x435e0000    # 222.0f

    invoke-virtual {v0, v1, v2, v3, v5}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 645
    add-int/lit8 v1, v7, 0x1

    move v7, v1

    goto :goto_27

    .line 649
    :cond_64
    const/4 v1, -0x1

    goto :goto_4f

    .line 652
    :cond_66
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 653
    sget-object v1, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    const/16 v2, 0x64

    invoke-virtual {v9, v1, v2, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 654
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v0

    return-object v0
.end method

.method private refreshDiscover()V
    .registers 8

    .prologue
    const/4 v2, 0x0

    .line 496
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->filtered()Ljava/util/List;

    move-result-object v3

    .line 497
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->countText:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v4, " palettes, closest to your color first (every one includes your exact color)"

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 498
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    move v1, v2

    .line 499
    :goto_27
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->shown:I

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    invoke-static {v0, v5}, Ljava/lang/Math;->min(II)I

    move-result v0

    if-ge v1, v0, :cond_4f

    new-instance v5, Ldev/palettelab/PaletteLabPanel$Row;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/palettelab/PaletteCore$Palette;

    iget-object v6, v0, Ldev/palettelab/PaletteCore$Palette;->name:Ljava/lang/String;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/palettelab/PaletteCore$Palette;

    iget-object v0, v0, Ldev/palettelab/PaletteCore$Palette;->cols:[Ljava/lang/String;

    invoke-direct {v5, v6, v0}, Ldev/palettelab/PaletteLabPanel$Row;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_27

    .line 500
    :cond_4f
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    iput-object v4, v0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->rows:Ljava/util/List;

    .line 501
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    invoke-virtual {v0}, Ldev/palettelab/PaletteLabPanel$RowAdapter;->notifyDataSetChanged()V

    .line 502
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->moreBtn:Landroid/widget/TextView;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v1

    iget v3, p0, Ldev/palettelab/PaletteLabPanel;->shown:I

    if-le v1, v3, :cond_66

    :goto_62
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setVisibility(I)V

    .line 503
    return-void

    .line 502
    :cond_66
    const/16 v2, 0x8

    goto :goto_62
.end method

.method private refreshSaved()V
    .registers 7

    .prologue
    .line 582
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 583
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_40

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    new-instance v3, Ldev/palettelab/PaletteLabPanel$Row;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, " colors"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    new-array v5, v5, [Ljava/lang/String;

    invoke-interface {v0, v5}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    invoke-direct {v3, v4, v0}, Ldev/palettelab/PaletteLabPanel$Row;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_b

    .line 584
    :cond_40
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    iput-object v1, v0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->rows:Ljava/util/List;

    .line 585
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    invoke-virtual {v0}, Ldev/palettelab/PaletteLabPanel$RowAdapter;->notifyDataSetChanged()V

    .line 586
    return-void
.end method

.method private requestGen(ZJ)V
    .registers 8

    .prologue
    .line 453
    iget-boolean v0, p0, Ldev/palettelab/PaletteLabPanel;->packReady:Z

    if-nez v0, :cond_5

    .line 476
    :goto_4
    return-void

    .line 454
    :cond_5
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->genSeq:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->genSeq:I

    .line 455
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->base:Ljava/lang/String;

    .line 456
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->ui:Landroid/os/Handler;

    new-instance v3, Ldev/palettelab/PaletteLabPanel$27;

    invoke-direct {v3, p0, v0, v1, p1}, Ldev/palettelab/PaletteLabPanel$27;-><init>(Ldev/palettelab/PaletteLabPanel;ILjava/lang/String;Z)V

    invoke-virtual {v2, v3, p2, p3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_4
.end method

.method private rr(IF)Landroid/graphics/drawable/GradientDrawable;
    .registers 5

    .prologue
    .line 126
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 127
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 128
    invoke-direct {p0, p2}, Ldev/palettelab/PaletteLabPanel;->dp(F)F

    move-result v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 129
    return-object v0
.end method

.method private samplePhoto(FF)V
    .registers 15

    .prologue
    const/4 v11, 0x2

    const/4 v3, 0x5

    const/4 v10, 0x1

    const/high16 v9, 0x41c80000    # 25.0f

    const/4 v2, 0x0

    .line 712
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->photoBmp:Landroid/graphics/Bitmap;

    if-nez v0, :cond_b

    .line 725
    :cond_a
    :goto_a
    return-void

    .line 713
    :cond_b
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 714
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->photo:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getImageMatrix()Landroid/graphics/Matrix;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    move-result v1

    if-eqz v1, :cond_a

    .line 715
    new-array v1, v11, [F

    iget-object v4, p0, Ldev/palettelab/PaletteLabPanel;->photo:Landroid/widget/ImageView;

    invoke-virtual {v4}, Landroid/widget/ImageView;->getPaddingLeft()I

    move-result v4

    int-to-float v4, v4

    sub-float v4, p1, v4

    aput v4, v1, v2

    iget-object v4, p0, Ldev/palettelab/PaletteLabPanel;->photo:Landroid/widget/ImageView;

    invoke-virtual {v4}, Landroid/widget/ImageView;->getPaddingTop()I

    move-result v4

    int-to-float v4, v4

    sub-float v4, p2, v4

    aput v4, v1, v10

    .line 716
    invoke-virtual {v0, v1}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 717
    aget v0, v1, v2

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    aget v1, v1, v10

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    .line 718
    if-ltz v0, :cond_a

    if-ltz v1, :cond_a

    iget-object v4, p0, Ldev/palettelab/PaletteLabPanel;->photoBmp:Landroid/graphics/Bitmap;

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v4

    if-ge v0, v4, :cond_a

    iget-object v4, p0, Ldev/palettelab/PaletteLabPanel;->photoBmp:Landroid/graphics/Bitmap;

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    if-ge v1, v4, :cond_a

    .line 719
    iget-object v4, p0, Ldev/palettelab/PaletteLabPanel;->photoBmp:Landroid/graphics/Bitmap;

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v4

    add-int/lit8 v4, v4, -0x5

    add-int/lit8 v0, v0, -0x2

    invoke-static {v4, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v4

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->photoBmp:Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v0

    add-int/lit8 v0, v0, -0x5

    add-int/lit8 v1, v1, -0x2

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v5

    .line 720
    const/16 v0, 0x19

    new-array v1, v0, [I

    .line 721
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->photoBmp:Landroid/graphics/Bitmap;

    move v6, v3

    move v7, v3

    invoke-virtual/range {v0 .. v7}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    .line 723
    array-length v6, v1

    move v0, v2

    move v3, v2

    move v4, v2

    move v5, v2

    :goto_8b
    if-ge v0, v6, :cond_a1

    aget v7, v1, v0

    invoke-static {v7}, Landroid/graphics/Color;->red(I)I

    move-result v8

    add-int/2addr v5, v8

    invoke-static {v7}, Landroid/graphics/Color;->green(I)I

    move-result v8

    add-int/2addr v4, v8

    invoke-static {v7}, Landroid/graphics/Color;->blue(I)I

    move-result v7

    add-int/2addr v3, v7

    add-int/lit8 v0, v0, 0x1

    goto :goto_8b

    .line 724
    :cond_a1
    const/4 v0, 0x3

    new-array v0, v0, [I

    int-to-float v1, v5

    div-float/2addr v1, v9

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    aput v1, v0, v2

    int-to-float v1, v4

    div-float/2addr v1, v9

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    aput v1, v0, v10

    int-to-float v1, v3

    div-float/2addr v1, v9

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    aput v1, v0, v11

    invoke-static {v0}, Ldev/palettelab/PaletteCore;->r2h([I)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, v2}, Ldev/palettelab/PaletteLabPanel;->setBase(Ljava/lang/String;Z)V

    goto/16 :goto_a
.end method

.method private saveFile(Ljava/lang/String;Ljava/lang/String;[B)V
    .registers 7

    .prologue
    .line 633
    iput-object p3, p0, Ldev/palettelab/PaletteLabPanel;->pendingBytes:[B

    .line 634
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.CREATE_DOCUMENT"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 635
    const-string v1, "android.intent.category.OPENABLE"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {v0, p1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "android.intent.extra.TITLE"

    invoke-virtual {v0, v1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 636
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->host:Landroid/app/Activity;

    const/4 v2, 0x1

    invoke-static {v1, v0, v2, p0}, Ldev/palettelab/PickerActivity;->launch(Landroid/app/Activity;Landroid/content/Intent;ILdev/palettelab/PickerActivity$Callback;)V

    .line 637
    return-void
.end method

.method private savedJson()Ljava/lang/String;
    .registers 6

    .prologue
    .line 590
    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    .line 591
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_34

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    new-instance v3, Lorg/json/JSONArray;

    invoke-direct {v3}, Lorg/json/JSONArray;-><init>()V

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_20
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_30

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v3, v0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_20

    :cond_30
    invoke-virtual {v1, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_b

    .line 592
    :cond_34
    invoke-virtual {v1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private seek(I)Landroid/widget/SeekBar;
    .registers 3

    .prologue
    .line 285
    new-instance v0, Landroid/widget/SeekBar;

    invoke-direct {v0, p0}, Landroid/widget/SeekBar;-><init>(Landroid/content/Context;)V

    .line 286
    invoke-virtual {v0, p1}, Landroid/widget/SeekBar;->setMax(I)V

    .line 287
    return-object v0
.end method

.method private setBase(Ljava/lang/String;Z)V
    .registers 7

    .prologue
    .line 445
    invoke-static {p1}, Ldev/palettelab/PaletteCore;->validHex(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_7

    .line 450
    :goto_6
    return-void

    .line 446
    :cond_7
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->base:Ljava/lang/String;

    .line 447
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->prefs:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "base"

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->base:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 448
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->applyBaseVisuals()V

    .line 449
    const/4 v0, 0x1

    const-wide/16 v2, 0x78

    invoke-direct {p0, v0, v2, v3}, Ldev/palettelab/PaletteLabPanel;->requestGen(ZJ)V

    goto :goto_6
.end method

.method private showAbout()V
    .registers 4

    .prologue
    .line 728
    const-string v0, "Palette Lab generates palettes from one color using OKLCH color math.\n\nPublished palettes included:\n\u2022 Wada Sanzo colour combinations, via mattdesl/dictionary-of-colour-combinations (MIT)\n\u2022 MetBrewer (CC0)\n\u2022 ColorBrewer (Apache-2.0)\n\u2022 brand-colors (MIT)\n\u2022 Tinted Theming schemes (MIT)\n\nBrand colors belong to their owners; no company is affiliated."

    .line 736
    new-instance v1, Landroid/app/AlertDialog$Builder;

    invoke-direct {v1, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string v2, "About & credits"

    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const-string v1, "OK"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 737
    return-void
.end method

.method private showPage(I)V
    .registers 8

    .prologue
    const/4 v2, 0x1

    const/4 v1, 0x0

    .line 415
    iput p1, p0, Ldev/palettelab/PaletteLabPanel;->page:I

    move v3, v1

    .line 416
    :goto_5
    const/4 v0, 0x3

    if-ge v3, v0, :cond_35

    .line 417
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pages:[Landroid/view/View;

    aget-object v4, v0, v3

    if-ne v3, p1, :cond_2c

    move v0, v1

    :goto_f
    invoke-virtual {v4, v0}, Landroid/view/View;->setVisibility(I)V

    .line 418
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->tabs:[Landroid/widget/TextView;

    aget-object v4, v0, v3

    if-ne v3, p1, :cond_2f

    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->accent:I

    :goto_1a
    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 419
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->tabs:[Landroid/widget/TextView;

    aget-object v4, v0, v3

    const/4 v5, 0x0

    if-ne v3, p1, :cond_33

    move v0, v2

    :goto_25
    invoke-virtual {v4, v5, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 416
    add-int/lit8 v0, v3, 0x1

    move v3, v0

    goto :goto_5

    .line 417
    :cond_2c
    const/16 v0, 0x8

    goto :goto_f

    .line 418
    :cond_2f
    const v0, -0x65635b

    goto :goto_1a

    :cond_33
    move v0, v1

    .line 419
    goto :goto_25

    .line 421
    :cond_35
    if-ne p1, v2, :cond_3a

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawEditor()V

    .line 422
    :cond_3a
    const/4 v0, 0x2

    if-ne p1, v0, :cond_40

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->refreshSaved()V

    .line 423
    :cond_40
    return-void
.end method

.method private stylePill(Landroid/widget/TextView;Z)V
    .registers 5

    .prologue
    .line 145
    if-eqz p2, :cond_15

    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->accent:I

    :goto_4
    const/high16 v1, 0x41b00000    # 22.0f

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->rr(IF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 146
    if-eqz p2, :cond_19

    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->onAccent:I

    :goto_11
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 147
    return-void

    .line 145
    :cond_15
    const v0, -0xd9d8d3

    goto :goto_4

    .line 146
    :cond_19
    const v0, -0x121213

    goto :goto_11
.end method

.method private syncControls()V
    .registers 15

    .prologue
    const/4 v13, 0x1

    const/4 v12, 0x0

    const-wide/high16 v10, 0x3ff0000000000000L    # 1.0

    const-wide/16 v8, 0x0

    const-wide v6, 0x408f400000000000L    # 1000.0

    .line 543
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    iget v1, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ldev/palettelab/PaletteCore;->h2r(Ljava/lang/String;)[I

    move-result-object v0

    invoke-static {v0}, Ldev/palettelab/PaletteCore;->r2l([I)[D

    move-result-object v0

    .line 544
    iput-boolean v13, p0, Ldev/palettelab/PaletteLabPanel;->setting:Z

    .line 545
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->sbL:Landroid/widget/SeekBar;

    aget-wide v2, v0, v12

    const-wide v4, 0x3fa999999999999aL    # 0.05

    sub-double/2addr v2, v4

    const-wide v4, 0x3fedc28f5c28f5c3L    # 0.93

    div-double/2addr v2, v4

    invoke-static {v10, v11, v2, v3}, Ljava/lang/Math;->min(DD)D

    move-result-wide v2

    invoke-static {v8, v9, v2, v3}, Ljava/lang/Math;->max(DD)D

    move-result-wide v2

    mul-double/2addr v2, v6

    invoke-static {v2, v3}, Ljava/lang/Math;->round(D)J

    move-result-wide v2

    long-to-int v2, v2

    invoke-virtual {v1, v2}, Landroid/widget/SeekBar;->setProgress(I)V

    .line 546
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->sbC:Landroid/widget/SeekBar;

    aget-wide v2, v0, v13

    const-wide v4, 0x3fd7ae147ae147aeL    # 0.37

    div-double/2addr v2, v4

    invoke-static {v10, v11, v2, v3}, Ljava/lang/Math;->min(DD)D

    move-result-wide v2

    invoke-static {v8, v9, v2, v3}, Ljava/lang/Math;->max(DD)D

    move-result-wide v2

    mul-double/2addr v2, v6

    invoke-static {v2, v3}, Ljava/lang/Math;->round(D)J

    move-result-wide v2

    long-to-int v2, v2

    invoke-virtual {v1, v2}, Landroid/widget/SeekBar;->setProgress(I)V

    .line 547
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->sbH:Landroid/widget/SeekBar;

    const/4 v2, 0x2

    aget-wide v2, v0, v2

    const-wide v4, 0x4076800000000000L    # 360.0

    div-double/2addr v2, v4

    mul-double/2addr v2, v6

    invoke-static {v2, v3}, Ljava/lang/Math;->round(D)J

    move-result-wide v2

    long-to-int v0, v2

    invoke-virtual {v1, v0}, Landroid/widget/SeekBar;->setProgress(I)V

    .line 548
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    .line 549
    iput-boolean v12, p0, Ldev/palettelab/PaletteLabPanel;->setting:Z

    .line 550
    return-void
.end method

.method private toggleSaved()V
    .registers 5

    .prologue
    const/4 v2, 0x0

    .line 574
    move v1, v2

    :goto_2
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v1, v0, :cond_2a

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-interface {v0, v3}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_26

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->persistSaved()V

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawEditorLight()V

    .line 579
    :goto_25
    return-void

    .line 574
    :cond_26
    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_2

    .line 575
    :cond_2a
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-interface {v0, v2, v1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 576
    :goto_36
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/16 v1, 0xc8

    if-le v0, v1, :cond_4e

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-interface {v0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    goto :goto_36

    .line 577
    :cond_4e
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->persistSaved()V

    .line 578
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawEditorLight()V

    goto :goto_25
.end method


# virtual methods
.method public create()Landroid/view/View;
    .registers 5

    .prologue
    const/4 v3, 0x0

    .line 101
    const-string v0, "palettelab"

    invoke-virtual {p0, v0, v3}, Ldev/palettelab/PaletteLabPanel;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->prefs:Landroid/content/SharedPreferences;

    .line 102
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->loadSaved()V

    .line 103
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->prefs:Landroid/content/SharedPreferences;

    const-string v1, "base"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 104
    if-eqz v0, :cond_1f

    invoke-static {v0}, Ldev/palettelab/PaletteCore;->validHex(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1f

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->base:Ljava/lang/String;

    .line 105
    :cond_1f
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->buildUi()V

    .line 106
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->applyBaseVisuals()V

    .line 107
    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->showPage(I)V

    .line 108
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Ldev/palettelab/PaletteLabPanel$2;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteLabPanel$2;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 120
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 121
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->rootView:Landroid/view/View;

    return-object v0
.end method

.method public handleBack()Z
    .registers 3

    .prologue
    const/4 v0, 0x0

    .line 426
    iget v1, p0, Ldev/palettelab/PaletteLabPanel;->page:I

    if-eqz v1, :cond_9

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->showPage(I)V

    const/4 v0, 0x1

    :cond_9
    return v0
.end method

.method public host()Landroid/app/Activity;
    .registers 2

    .prologue
    .line 55
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->host:Landroid/app/Activity;

    return-object v0
.end method

.method public onResult(IILandroid/content/Intent;)V
    .registers 10

    .prologue
    const/4 v5, 0x1

    .line 658
    const/4 v0, -0x1

    if-ne p2, v0, :cond_c

    if-eqz p3, :cond_c

    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    if-nez v0, :cond_d

    .line 680
    :cond_c
    :goto_c
    return-void

    .line 659
    :cond_d
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    .line 661
    if-ne p1, v5, :cond_59

    :try_start_13
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->pendingBytes:[B

    if-eqz v1, :cond_59

    .line 662
    invoke-virtual {p0}, Ldev/palettelab/PaletteLabPanel;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/ContentResolver;->openOutputStream(Landroid/net/Uri;)Ljava/io/OutputStream;

    move-result-object v0

    .line 663
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->pendingBytes:[B

    invoke-virtual {v0, v1}, Ljava/io/OutputStream;->write([B)V

    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    const/4 v0, 0x0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pendingBytes:[B

    .line 664
    const-string v0, "Saved"

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V
    :try_end_34
    .catch Ljava/lang/Throwable; {:try_start_13 .. :try_end_34} :catch_35

    goto :goto_c

    .line 677
    :catch_35
    move-exception v0

    .line 678
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "That didn\'t work: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto :goto_c

    .line 665
    :cond_59
    const/4 v1, 0x2

    if-ne p1, v1, :cond_60

    .line 666
    :try_start_5c
    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->loadPhoto(Landroid/net/Uri;)V

    goto :goto_c

    .line 667
    :cond_60
    const/4 v1, 0x3

    if-ne p1, v1, :cond_c

    .line 668
    invoke-virtual {p0}, Ldev/palettelab/PaletteLabPanel;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object v0

    .line 669
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 670
    const/16 v2, 0x2000

    new-array v2, v2, [B

    .line 671
    :goto_74
    invoke-virtual {v0, v2}, Ljava/io/InputStream;->read([B)I

    move-result v3

    if-lez v3, :cond_7f

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v4, v3}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    goto :goto_74

    .line 672
    :cond_7f
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 673
    new-instance v0, Ljava/lang/String;

    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v1

    sget-object v2, Ldev/palettelab/PaletteLabPanel;->UTF8:Ljava/nio/charset/Charset;

    invoke-direct {v0, v1, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->mergeSaved(Ljava/lang/String;Z)Z

    move-result v0

    .line 674
    if-eqz v0, :cond_9a

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->persistSaved()V

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->refreshSaved()V

    .line 675
    :cond_9a
    if-eqz v0, :cond_a8

    const-string v0, "Imported"

    :goto_9e
    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto/16 :goto_c

    :cond_a8
    const-string v0, "Not a valid file"
    :try_end_aa
    .catch Ljava/lang/Throwable; {:try_start_5c .. :try_end_aa} :catch_35

    goto :goto_9e
.end method

.method public useBitmap(Landroid/graphics/Bitmap;)V
    .registers 4

    .prologue
    const/4 v1, 0x0

    .line 686
    if-nez p1, :cond_4

    .line 692
    :goto_3
    return-void

    .line 687
    :cond_4
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel;->photoBmp:Landroid/graphics/Bitmap;

    .line 688
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->photo:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 689
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->photo:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 690
    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->showPage(I)V

    .line 691
    const-string v0, "Tap the editor snapshot to pick a color"

    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto :goto_3
.end method
