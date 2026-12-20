.class Ldev/palettelab/PaletteLabPanel$1;
.super Ljava/util/LinkedHashMap;
.source "PaletteLabPanel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/palettelab/PaletteLabPanel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/LinkedHashMap",
        "<",
        "Ljava/lang/String;",
        "Ljava/util/List",
        "<",
        "Ldev/palettelab/PaletteCore$Palette;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Ldev/palettelab/PaletteLabPanel;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel;)V
    .registers 2

    .prologue
    .line 74
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$1;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/util/LinkedHashMap;-><init>()V

    return-void
.end method


# virtual methods
.method protected removeEldestEntry(Ljava/util/Map$Entry;)Z
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry",
            "<",
            "Ljava/lang/String;",
            "Ljava/util/List",
            "<",
            "Ldev/palettelab/PaletteCore$Palette;",
            ">;>;)Z"
        }
    .end annotation

    .prologue
    .line 75
    invoke-virtual {p0}, Ldev/palettelab/PaletteLabPanel$1;->size()I

    move-result v0

    const/4 v1, 0x6

    if-le v0, v1, :cond_9

    const/4 v0, 0x1

    :goto_8
    return v0

    :cond_9
    const/4 v0, 0x0

    goto :goto_8
.end method
