.class Ldev/palettelab/PaletteCore$1;
.super Ljava/lang/Object;
.source "PaletteCore.java"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteCore;->gen(Ljava/lang/String;)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator",
        "<",
        "Ldev/palettelab/PaletteCore$Palette;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .registers 1

    .prologue
    .line 244
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public compare(Ldev/palettelab/PaletteCore$Palette;Ldev/palettelab/PaletteCore$Palette;)I
    .registers 7

    .prologue
    .line 245
    iget-wide v0, p1, Ldev/palettelab/PaletteCore$Palette;->d:D

    iget-wide v2, p2, Ldev/palettelab/PaletteCore$Palette;->d:D

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Double;->compare(DD)I

    move-result v0

    return v0
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .registers 4

    .prologue
    .line 244
    check-cast p1, Ldev/palettelab/PaletteCore$Palette;

    check-cast p2, Ldev/palettelab/PaletteCore$Palette;

    invoke-virtual {p0, p1, p2}, Ldev/palettelab/PaletteCore$1;->compare(Ldev/palettelab/PaletteCore$Palette;Ldev/palettelab/PaletteCore$Palette;)I

    move-result v0

    return v0
.end method
