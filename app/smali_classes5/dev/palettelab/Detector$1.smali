.class Ldev/palettelab/Detector$1;
.super Ljava/lang/Object;
.source "Detector.java"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/Detector;->run([III)Ldev/palettelab/Detector$Result;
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
        "Ldev/palettelab/Detector$Swatch;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .registers 1

    .prologue
    .line 186
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public compare(Ldev/palettelab/Detector$Swatch;Ldev/palettelab/Detector$Swatch;)I
    .registers 5

    .prologue
    .line 187
    iget v0, p2, Ldev/palettelab/Detector$Swatch;->share:F

    iget v1, p1, Ldev/palettelab/Detector$Swatch;->share:F

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    return v0
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .registers 4

    .prologue
    .line 186
    check-cast p1, Ldev/palettelab/Detector$Swatch;

    check-cast p2, Ldev/palettelab/Detector$Swatch;

    invoke-virtual {p0, p1, p2}, Ldev/palettelab/Detector$1;->compare(Ldev/palettelab/Detector$Swatch;Ldev/palettelab/Detector$Swatch;)I

    move-result v0

    return v0
.end method
